package com.training.demo.dto;

import java.math.BigDecimal;
import java.time.Instant;

import com.training.demo.entity.WalletTransactionType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WalletTransactionResponseDto {
	private Long transactionId;

    private Long customerId;

    private Long orderId;
    
    private String referenceId;

    private WalletTransactionType type;

    private BigDecimal amount;

    private BigDecimal balanceAfter;

    private Instant createdAt;

}
