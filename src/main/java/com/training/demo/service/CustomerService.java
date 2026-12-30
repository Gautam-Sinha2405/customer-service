package com.training.demo.service;

import com.training.demo.dto.CustomerRequestDto;
import com.training.demo.dto.CustomerResponseDto;
import com.training.demo.dto.UpdateCustomerRequestDto;
import com.training.demo.entity.CustomerStatus;

public interface CustomerService {
	
	CustomerResponseDto createCustomer(CustomerRequestDto requestDto);

    CustomerResponseDto getCustomerById(Long customerId);

    CustomerResponseDto updateCustomer(Long customerId,UpdateCustomerRequestDto requestDto);

    CustomerResponseDto updateCustomerStatus( Long customerId, CustomerStatus status);
    
    void deleteCustomer(Long customerId);
    
}
