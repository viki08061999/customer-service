package com.example.customer_service.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.customer_service.entity.CustomerEntity;
import com.example.customer_service.service.CustomerService;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/customers")

public class CustomerController {

	private final CustomerService customerService;

	public CustomerController(CustomerService customerService) {
		this.customerService = customerService;
	}

	
	// Method used for post data in DB
	// Create new customer
	@PostMapping
	public CustomerEntity createCustomer(
	        @Valid @RequestBody CustomerEntity customer) {

	    return customerService.createCustomer(customer);
	}

	// Update existing customer using POST
	@PostMapping("/{customerId}")
	public CustomerEntity usingpostupdateCustomer(
	        @PathVariable Long customerId,
	        @Valid @RequestBody CustomerEntity customer) {

	    return customerService.usingpostupdateCustomer(customerId, customer);
	}
	
	// Method used for get all data from DB
	
	@GetMapping
	public List<CustomerEntity> getAllCustomer(){
		return customerService.getAllCustomers();
	}
	
	
	// Method used for get specific data from DB
	
	@GetMapping("/{customerId}")
	public CustomerEntity getCustomerById( @PathVariable Long customerId){
		return customerService.getCustomerById(customerId);
	}
	
	// Method used for update using put data from DB
	
	@PutMapping("/{customerId}")
	public CustomerEntity usingputupdateCustomer(
	        @PathVariable Long customerId,
	        @Valid @RequestBody CustomerEntity customer) {

	    return customerService.usingputupdateCustomer(customerId, customer);
	}
	
	@DeleteMapping("/{customerId}")
	public ResponseEntity<String> deleteCustomer(
	        @PathVariable Long customerId) {

	    customerService.deleteCustomer(customerId);

	    return ResponseEntity.ok("Customer deleted successfully");
	}
	
}