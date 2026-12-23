package com.example.customer_service.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.example.customer_service.dto.PanApiRequest;
import com.example.customer_service.dto.PanApiResponse;
import com.example.customer_service.dto.PanInput;
import com.fasterxml.jackson.databind.ObjectMapper;

public class PanVerificationService {

    private final RestClient restClient;
    private final ObjectMapper objectMapper;
    private final PanDigitalSignatureService signatureService;

    @Value("${pan.api.url}")
    private String apiUrl;

    @Value("${pan.api.user-id}")
    private String userId;

    @Value("${pan.api.version}")
    private String version;

    public PanVerificationService(
            RestClient panRestClient,
            ObjectMapper objectMapper,
            PanDigitalSignatureService signatureService) {

        this.restClient = panRestClient;
        this.objectMapper = objectMapper;
        this.signatureService = signatureService;
    }

    public PanApiResponse verifyPan(
            String pan, String name, String fatherName, String dob) {

        try {
            PanInput input = new PanInput();
            input.setPan(pan);
            input.setName(name);
            input.setFathername(
                    fatherName == null ? "" : fatherName);
            input.setDob(dob);

            List<PanInput> inputData = List.of(input);

            // Serialize inputData for the signature.
            String inputDataJson =
                    objectMapper.writeValueAsString(inputData);

            String signature =
                    signatureService.sign(inputDataJson);

            PanApiRequest request = new PanApiRequest();
            request.setInputData(inputData);
            request.setSignature(signature);

            String requestTime = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));

            String transactionId = userId + ":"
                    + UUID.randomUUID().toString().replace("-", "");

            return restClient.post()
                    .uri(apiUrl)
                    .contentType(MediaType.APPLICATION_JSON)
                    .header("User_ID", userId)
                    .header("Records_count", "1")
                    .header("Request_time", requestTime)
                    .header("Transaction_ID", transactionId)
                    .header("Version", version)
                    .body(request)
                    .retrieve()
                    .body(PanApiResponse.class);

        } catch (Exception ex) {
            throw new IllegalStateException(
                    "PAN verification API call failed", ex);
        }
    }
}