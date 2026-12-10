package com.training.demo.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.training.demo.dto.CustomerRequestDto;
import com.training.demo.dto.CustomerResponseDto;
import com.training.demo.dto.UpdateCustomerRequestDto;
import com.training.demo.entity.Customer;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
	
	
		// Entity to Response DTO
	    @Mapping(source = "id", target = "customerId")
	    CustomerResponseDto toResponseDto(Customer customer);
	
	
	
	   // Request DTO to Entity
		@Mapping(target = "id", ignore = true)
	    @Mapping(source = "openingBalance", target = "walletBalance")
	    @Mapping(target = "createdAt", ignore = true)
	    @Mapping(target = "updatedAt", ignore = true)
	    @Mapping(target = "version", ignore = true)
	    @Mapping(target = "status", ignore = true)
	    Customer toEntity(CustomerRequestDto requestDto);


	    // Update existing Customer Entity
	    @Mapping(target = "id", ignore = true)
	    @Mapping(target = "email", ignore = true)
	    @Mapping(target = "walletBalance", ignore = true)
	    @Mapping(target = "createdAt", ignore = true)
	    @Mapping(target = "updatedAt", ignore = true)
	    @Mapping(target = "version", ignore = true)
	    @Mapping(target = "status", ignore = true)
	    void updateEntity(
	            UpdateCustomerRequestDto requestDto,
	            @MappingTarget Customer customer
	    );
}
