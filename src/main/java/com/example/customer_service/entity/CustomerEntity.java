package com.example.customer_service.entity;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="CUSTOMER")
public class CustomerEntity implements Serializable {
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="CUSTOMER_ID")	private Long customerId;
	@NotBlank(message = "Customer name is required")
	@Size(max = 100, message = "Customer name cannot exceed 100 characters")
	@Column(name = "CUSTOMER_NAME", nullable = false, length = 100) private String customerName;

	@NotBlank(message = "Email is required")
	@Email(message = "Please enter a valid email")
    @Column(name = "EMAIL", nullable = false, unique = true, length = 100)  private String email;

	@NotBlank(message = "Mobile number is required")
	@Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must contain exactly 10 digits")
    @Column(name = "MOBILE_NUMBER", nullable = false, unique = true, length = 10) private String mobileNumber;

	@Size(max = 250, message = "Address cannot exceed 250 characters")
    @Column(name = "ADDRESS", length = 250)  private String address;
	
	@Size(max = 24, message = "ID value cannot exceed 24 characters")
    @Column(name = "IDVALUE", length = 24)  private String idValue;

    @Column(name = "CREATED_DATE")  private LocalDate createdDate;
    
    @NotBlank(message = "Customer Type is required")
    @Pattern(regexp = "^[0-9]{2}$", message = "Customer Typer must contain exactly 2 digits")
    @Column(name = "CUSTOMER_TYPE", length = 30) private String customerType;
    
    @NotBlank(message = "ID Type is required")
    @Size(max = 50, message = "ID Type cannot exceed 50 characters")
    @Column(name = "ID_TYPE", length = 50) private String idType;
    
    @NotNull(message = "DOB is required")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
    private LocalDate dob;
	public Long getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getIdValue() {
		return idValue;
	}

	public void setIdValue(String idValue) {
		this.idValue = idValue;
	}

	public LocalDate getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDate createdDate) {
		this.createdDate = createdDate;
	}

	public String getCustomerType() {
		return customerType;
	}

	public void setCustomerType(String customerType) {
		this.customerType = customerType;
	}

	public String getIdType() {
		return idType;
	}

	public void setIdType(String idType) {
		this.idType = idType;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public LocalDate getDob() {
		return dob;
	}

	public void setDob(LocalDate dob) {
		this.dob = dob;
	}
}
