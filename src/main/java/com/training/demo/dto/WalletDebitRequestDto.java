package com.training.demo.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WalletDebitRequestDto {
	  	@NotNull(message = "Amount is required")
	    @DecimalMin(value = "1.00",message = "Minimum debit amount is 1.00")
	    @DecimalMax(value = "100000.00", message = "Maximum debit amount is 100000.00")
	    @Digits(integer = 10, fraction = 2,message = "Amount must have at most 2 decimal places")
	    private BigDecimal amount;
	  	
	  	
	  	@NotBlank(message = "Reference ID is required")
	    @Size(max = 100, message = "Reference ID cannot exceed 100 characters")
	    private String referenceId;

}
