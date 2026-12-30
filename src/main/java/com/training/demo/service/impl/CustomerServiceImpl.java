package com.training.demo.service.impl;

import org.springframework.stereotype.Service;


import com.training.demo.dto.CustomerRequestDto;
import com.training.demo.dto.CustomerResponseDto;
import com.training.demo.dto.UpdateCustomerRequestDto;
import com.training.demo.entity.Customer;
import com.training.demo.entity.CustomerStatus;
import com.training.demo.mapper.CustomerMapper;
import com.training.demo.repository.CustomerRepository;
import com.training.demo.service.CustomerService;

import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;


@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class CustomerServiceImpl implements CustomerService {
	
	  private final CustomerRepository customerRepository;
	    private final CustomerMapper customerMapper;

	    @Override
	    public CustomerResponseDto createCustomer(CustomerRequestDto requestDto) {

	        Customer customer = customerMapper.toEntity(requestDto);

	        if (customerRepository.existsByEmail(customer.getEmail())) {
	            throw new IllegalArgumentException("Email is already registered");
	        }

	        if (customerRepository.existsByPhoneNumber(customer.getPhoneNumber())) {
	            throw new IllegalArgumentException("Phone number is already registered");
	        }

	        Customer savedCustomer = customerRepository.save(customer);

	        log.info("Customer created successfully with ID: {}", savedCustomer.getId());

	        return customerMapper.toResponseDto(savedCustomer);
	    }

		    @Override
		    @Transactional(readOnly = true)
		    public CustomerResponseDto getCustomerById(Long customerId) {
	
		        Customer customer = findCustomerById(customerId);
	
		        return customerMapper.toResponseDto(customer);
		    }

		    @Override
		    public CustomerResponseDto updateCustomer(
		            Long customerId,
		            UpdateCustomerRequestDto requestDto) {
		        Customer customer = findCustomerById(customerId);
	
		        
	
		        if (requestDto.getPhoneNumber() != null
		                && !requestDto.getPhoneNumber().equals(customer.getPhoneNumber())
		                && customerRepository.existsByPhoneNumberAndIdNot(
		                        requestDto.getPhoneNumber(), customerId)) {
	
		            throw new IllegalArgumentException("Phone number is already registered");
		        }
	
		        customerMapper.updateEntity(requestDto, customer);
	
		        Customer updatedCustomer = customerRepository.save(customer);
	
		        log.info("Customer updated successfully with ID: {}", customerId);
	
		        return customerMapper.toResponseDto(updatedCustomer);
		    }

		    @Override
		    public CustomerResponseDto updateCustomerStatus(
		            Long customerId,
		            CustomerStatus status) {
	
		        Customer customer = findCustomerById(customerId);
	
		        if (status == null) {
		            throw new IllegalArgumentException("Customer status cannot be null");
		        }
	
		        customer.setStatus(status);
	
		        Customer updatedCustomer = customerRepository.save(customer);
	
		        log.info("Customer status updated to {} for ID: {}", status, customerId);
	
		        return customerMapper.toResponseDto(updatedCustomer);
		    }

		    private Customer findCustomerById(Long customerId) {
	
		        return customerRepository.findById(customerId)
		                .orElseThrow(() ->
		                        new IllegalArgumentException(
		                                "Customer not found with ID: " + customerId));
		    }
		    
		    @Override
		    @Transactional
		    public void deleteCustomer(Long customerId) {

		        Customer customer = customerRepository.findById(customerId)
		                .orElseThrow(() ->
		                        new IllegalArgumentException(
		                                "Customer not found with ID: " + customerId));

		        customer.setStatus(CustomerStatus.INACTIVE);

		        customerRepository.save(customer);

		        log.info("Customer deactivated successfully with ID: {}", customerId);
		    }
}
