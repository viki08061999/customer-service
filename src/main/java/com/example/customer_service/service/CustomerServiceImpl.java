package com.example.customer_service.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.customer_service.dto.PanApiResponse;
import com.example.customer_service.entity.CustomerEntity;
import com.example.customer_service.repository.CustomerRepository;
import java.util.Locale;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import com.example.customer_service.exception.CustomerServiceException;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Caching;
@Service
public class CustomerServiceImpl implements CustomerService {

	private final CustomerRepository customerRepository;
//	private final PanVerificationService panVerificationService;
	@Value("${app.customer.allowed-email-domains}")
	private String allowedEmailDomains;
	
	public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
        
    }
	
	//Create customer	
	 @Override
	 @CacheEvict(value = "allCustomers", allEntries = true)
	    public CustomerEntity createCustomer(CustomerEntity customer) {
		 	System.out.println("Save to Cache");
		 	if (customerRepository.existsByCustomerId(customer.getCustomerId())) {
		        throw new CustomerServiceException(
		                "Customer ID already exists");
		    }
		 	
		 	if (customerRepository.existsByEmail(customer.getEmail())) {
		        throw new CustomerServiceException(
		                "Email already exists");
		    }
		 	
		    if (customerRepository.existsByMobileNumber(customer.getMobileNumber())) {
		        throw new CustomerServiceException(
		                "Mobile number already exists");
		    }
		    
		    if (customerRepository.existsByidValue(customer.getIdValue())) {
		        throw new CustomerServiceException(
		                "Proof of Identity number already exists");
		    }
		    
		    validateEmailDomain(customer.getEmail());
		   // validatePan(customer);
		    customer.setCreatedDate(LocalDate.now());
		    
	        return customerRepository.save(customer);
	    }
	
	 
	 // find customer by id
	 @Override
	 @Cacheable(value = "customerById", key = "#customerId")
	    public CustomerEntity getCustomerById(Long customerId) {
		 	System.out.println("Call to BD");
	        return customerRepository.findById(customerId)
	                .orElseThrow(() -> new CustomerServiceException(
	                        "Customer not found"));
	    }

	 
	 // find all customer
	    @Override
	    @Cacheable(value = "allCustomers")
	    public List<CustomerEntity> getAllCustomers() {
	    	System.out.println("Call to BD");
	        return customerRepository.findAll();
	    }

	    
	    // Update exsistng customer using POST Method 
	    @Override
	    @Caching(
	    	    put = @CachePut(value = "customerById", key = "#customerId"),
	    	    evict = @CacheEvict(value = "allCustomers", allEntries = true)
	    	)
	    public CustomerEntity usingpostupdateCustomer(Long customerId,CustomerEntity customer) {

	    	
	    	  CustomerEntity existingCustomer = getCustomerById(customerId);

	    	    // Check email against other customers only
	    	    if (customerRepository.existsByEmailAndCustomerIdNot(
	    	            customer.getEmail(), customerId)) {
	    	        throw new CustomerServiceException("Email already exists");
	    	    }

	    	    // Check mobile number against other customers only
	    	    if (customerRepository.existsByMobileNumberAndCustomerIdNot(
	    	            customer.getMobileNumber(), customerId)) {
	    	        throw new CustomerServiceException("Mobile number already exists");
	    	    }

	    	    // Check ID value against other customers only
	    	    if (customer.getIdValue() != null && !customer.getIdValue().isBlank()
	    	            && customerRepository.existsByIdValueAndCustomerIdNot(
	    	                    customer.getIdValue(), customerId)) {
	    	        throw new CustomerServiceException("Proof of Identity number already exists");
	    	    }

	    	    validateEmailDomain(customer.getEmail());
	    	    existingCustomer.setCreatedDate(LocalDate.now());
	    	    existingCustomer.setCustomerName(customer.getCustomerName());
	    	    existingCustomer.setEmail(customer.getEmail());
	    	    existingCustomer.setMobileNumber(customer.getMobileNumber());
	    	    existingCustomer.setAddress(customer.getAddress());
	    	    existingCustomer.setIdValue(customer.getIdValue());
	    	    existingCustomer.setCustomerType(customer.getCustomerType());
	    	    existingCustomer.setIdType(customer.getIdType());

	    	    return customerRepository.save(existingCustomer);
	    }
	    
	    // Update exsistng customer using PUT Method 
	    
	    @Override
	    public CustomerEntity usingputupdateCustomer(Long customerId,CustomerEntity customer) {

	    	CustomerEntity existingCustomer = getCustomerById(customerId);
	    	
	    	

    	    // Check email against other customers only
    	    if (customerRepository.existsByEmailAndCustomerIdNot(
    	            customer.getEmail(), customerId)) {
    	        throw new CustomerServiceException("Email already exists");
    	    }

    	    // Check mobile number against other customers only
    	    if (customerRepository.existsByMobileNumberAndCustomerIdNot(
    	            customer.getMobileNumber(), customerId)) {
    	        throw new CustomerServiceException("Mobile number already exists");
    	    }

    	    // Check ID value against other customers only
    	    if (customer.getIdValue() != null && !customer.getIdValue().isBlank()
    	            && customerRepository.existsByIdValueAndCustomerIdNot(
    	                    customer.getIdValue(), customerId)) {
    	        throw new CustomerServiceException("Proof of Identity number already exists");
    	    }
		    
		    validateEmailDomain(customer.getEmail());
	        existingCustomer.setCustomerName(customer.getCustomerName());
	        existingCustomer.setEmail(customer.getEmail());
	        existingCustomer.setMobileNumber(customer.getMobileNumber());
	        existingCustomer.setAddress(customer.getAddress());
	        existingCustomer.setIdValue(customer.getIdValue());
	        existingCustomer.setCustomerType(customer.getCustomerType());
	        existingCustomer.setIdType(customer.getIdType());
	        existingCustomer.setCreatedDate(LocalDate.now());
	        return customerRepository.save(existingCustomer);
	    }

	    @Override
	    @Caching(evict = {
	        @CacheEvict(value = "customerById", key = "#customerId"),
	        @CacheEvict(value = "allCustomers", allEntries = true)
	    })
	    public void deleteCustomer(Long customerId) {

	        CustomerEntity customer = getCustomerById(customerId);

	        customerRepository.delete(customer);
	    }
	    private void validateEmailDomain(String email) {

//	        if (email == null || email.trim().isEmpty()) {
//	            throw new CustomerServiceException("Email is required");
//	        }
//
//	        String actualDomain = email.trim()
//	                .substring(email.trim().lastIndexOf("@") + 1);
//
//	        if (!actualDomain.equalsIgnoreCase(allowedEmailDomain.trim())) {
//	            throw new CustomerServiceException(
//	                    "Invalid email domain. Only @"
//	                    + allowedEmailDomain + " is allowed");
//	        }
	    	
	    	if (email == null || email.isBlank() || !email.contains("@")) {
	            throw new CustomerServiceException("Invalid email address");
	        }

	        String domain = email.substring(email.lastIndexOf("@") + 1)
	                             .trim()
	                             .toLowerCase();

			List<String> allowedDomains = Arrays.stream(allowedEmailDomains.split(","))
	                .map(String::trim)
	                .map(String::toLowerCase)
	                .collect(Collectors.toList());

	        if (!allowedDomains.contains(domain)) {
	            throw new CustomerServiceException(
	                    "Invalid email domain. Allowed domains are: " + allowedEmailDomains);
	        }
	    }
	    
	    public void validateidnumberformat(String idvalue) {
	    	
	    }
	  /*  private void validatePan(CustomerEntity customer) {

	        if (!"PAN".equalsIgnoreCase(customer.getIdType())) {
	            return;
	        }

	        PanApiResponse response = panVerificationService.verifyPan(
	                customer.getIdValue(),
	                customer.getCustomerName(),
	                "",
	                customer.getDob().format(
	                        java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"))
	        );

	        if (response == null
	                || !"1".equals(response.getResponseCode())
	                || response.getOutputData() == null
	                || response.getOutputData().isEmpty()) {

	            throw new CustomerServiceException(
	                    "Unable to verify PAN with the external service");
	        }

	        PanApiResponse.PanOutput result =
	                response.getOutputData().get(0);

	        boolean validStatus = result.getPanStatus() != null
	                && result.getPanStatus().startsWith("E");

	        boolean nameMatched = "Y".equalsIgnoreCase(result.getName());

	        boolean dobMatched = "Y".equalsIgnoreCase(result.getDob());

	        if (!validStatus || !nameMatched || !dobMatched) {
	            throw new CustomerServiceException(
	                    "PAN verification failed. Please check PAN, name and date of birth.");
	        }
	    }*/
}
