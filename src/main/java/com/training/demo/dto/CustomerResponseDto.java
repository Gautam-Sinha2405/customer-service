package com.training.demo.dto;

import java.math.BigDecimal;
import java.time.Instant;
import com.training.demo.entity.CustomerStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CustomerResponseDto {
	
	private Long customerId;

    private String firstName;

    private String lastName;

    private String email;

    private String phoneNumber;

    private CustomerStatus status;

    private BigDecimal walletBalance;

    private Instant createdAt;
    private Instant updatedAt;

}
