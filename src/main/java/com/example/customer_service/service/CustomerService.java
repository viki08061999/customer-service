package com.example.customer_service.service;

import java.util.List;

import com.example.customer_service.entity.CustomerEntity;


public interface CustomerService {
	
	CustomerEntity createCustomer(CustomerEntity customer);
	
	CustomerEntity getCustomerById(Long customerId);
	
	List<CustomerEntity> getAllCustomers();
	
	CustomerEntity usingputupdateCustomer(Long customerId, CustomerEntity custome);
	CustomerEntity usingpostupdateCustomer(Long customerId, CustomerEntity custome);
	
	void deleteCustomer(Long customerId);
}
