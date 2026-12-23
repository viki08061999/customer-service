package com.example.customer_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.customer_service.entity.CustomerEntity;


@Repository
public interface CustomerRepository extends JpaRepository<CustomerEntity, Long> {

	boolean existsByCustomerId(Long customerId);
	boolean existsByCustomerName(String customerName);
	boolean existsByEmail(String email);
	boolean existsByMobileNumber(String mobileNumber); 
    boolean existsByAddress(String address);
    boolean existsByidValue(String idValue);
    boolean existsByEmailAndCustomerIdNot(String email, Long customerId);
    boolean existsByMobileNumberAndCustomerIdNot(String mobileNumber, Long customerId);
    boolean existsByIdValueAndCustomerIdNot(String idValue, Long customerId);
    
    boolean existsByCustomerType(String customerType);
    boolean existsByIdType(String idType);
    
}
