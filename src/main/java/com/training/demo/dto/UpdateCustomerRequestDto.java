package com.training.demo.dto;

import com.training.demo.entity.CustomerStatus;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UpdateCustomerRequestDto {
	
		@Size(min = 2, max = 50, message = "First name must be 2-50 characters")
	    private String firstName;

	    @Size(min = 1, max = 50, message = "Last name must be 1-50 characters")
	    private String lastName;

	    @Pattern(
	        regexp = "^[6-9]\\d{9}$",
	        message = "Phone number must be a valid 10-digit Indian mobile number"
	    )
	    private String phoneNumber;

	    private CustomerStatus status;

}
