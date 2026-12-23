
package com.example.customer_service.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.dao.DataIntegrityViolationException;
import com.example.customer_service.exception.CustomerServiceException;
@RestControllerAdvice
public class GlobalExceptionHandler {

//	 // Handles entity validation errors
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationException(
            MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error -> {
            errors.put(error.getField(), error.getDefaultMessage());
        });

       return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }
    
// // Handles business validation errors
//    @ExceptionHandler(ResponseStatusException.class)
//    public ResponseEntity<Map<String, String>> handleResponseStatusException(
//            ResponseStatusException ex) {
//
//        Map<String, String> error = new HashMap<>();
//
//        error.put("message", ex.getReason());
//
//        return ResponseEntity.status(ex.getStatusCode()).body(error);
//    }
    
    // To throw globally any type of error message exsisting customer
    @ExceptionHandler(CustomerServiceException.class)
    public ResponseEntity<Map<String, String>> handleCustomerServiceException(
            CustomerServiceException ex) {

        Map<String, String> error = new HashMap<>();

        error.put("message", ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(error);
    }
}
