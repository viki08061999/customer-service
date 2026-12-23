package com.example.customer_service.service;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.Key;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.Signature;
import java.util.Base64;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;


public class PanDigitalSignatureService {

    @Value("${pan.api.keystore-path}")
    private String keystorePath;

    @Value("${pan.api.keystore-password}")
    private String keystorePassword;

    @Value("${pan.api.key-alias}")
    private String keyAlias;

    public String sign(String inputDataJson) {

        try {
            KeyStore keyStore = KeyStore.getInstance("PKCS12");

            try (var inputStream = Files.newInputStream(
                    Path.of(keystorePath))) {
                keyStore.load(inputStream,
                        keystorePassword.toCharArray());
            }

            Key key = keyStore.getKey(
                    keyAlias, keystorePassword.toCharArray());

            if (!(key instanceof PrivateKey privateKey)) {
                throw new IllegalStateException(
                        "Private key not found in certificate");
            }

            // Confirm the exact signing algorithm with Protean.
            Signature signature = Signature.getInstance("SHA256withRSA");

            signature.initSign(privateKey);
            signature.update(inputDataJson.getBytes(
                    StandardCharsets.UTF_8));

            byte[] signedBytes = signature.sign();

            return Base64.getEncoder().encodeToString(signedBytes);

        } catch (Exception ex) {
            throw new IllegalStateException(
                    "Unable to sign PAN verification request", ex);
        }
    }
}