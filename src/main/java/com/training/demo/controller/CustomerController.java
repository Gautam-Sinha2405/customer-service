package com.training.demo.controller;


import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.training.demo.dto.CustomerRequestDto;
import com.training.demo.dto.CustomerResponseDto;
import com.training.demo.dto.UpdateCustomerRequestDto;
import com.training.demo.entity.CustomerStatus;
import com.training.demo.service.CustomerService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {
	
	 private final CustomerService customerService;

	    // Create a new customer
	    @PostMapping
	    public ResponseEntity<CustomerResponseDto> createCustomer(@Valid @RequestBody CustomerRequestDto requestDto) {

	        CustomerResponseDto response =
	                customerService.createCustomer(requestDto);

	        return ResponseEntity
	                .created(URI.create("/api/customers/" + response.getCustomerId()))
	                .body(response);
	    }

	    // Get customer by ID
	    @GetMapping("/{customerId}")
	    public ResponseEntity<CustomerResponseDto> getCustomerById( @PathVariable @Positive Long customerId) {

	        CustomerResponseDto response =
	                customerService.getCustomerById(customerId);

	        return ResponseEntity.ok(response);
	    }

	    // Update customer details
	    @PutMapping("/{customerId}")
	    public ResponseEntity<CustomerResponseDto> updateCustomer(
	            @PathVariable @Positive Long customerId,
	            @Valid @RequestBody UpdateCustomerRequestDto requestDto) {

	        CustomerResponseDto response =
	                customerService.updateCustomer(customerId, requestDto);

	        return ResponseEntity.ok(response);
	    }
	    // Update customer status
	    @PatchMapping("/{customerId}/status")
	    public ResponseEntity<CustomerResponseDto> updateCustomerStatus( @PathVariable @Positive Long customerId,  @RequestParam CustomerStatus status) {

	        CustomerResponseDto response =customerService.updateCustomerStatus(customerId, status);

	        return ResponseEntity.ok(response);
	    }
	    
	    // Delete customer by ID
	    @DeleteMapping("/{customerId}")
	    public ResponseEntity<Void> deleteCustomer(
	            @PathVariable @Positive Long customerId) {

	        customerService.deleteCustomer(customerId);

	        return ResponseEntity.noContent().build();
	    }

}
