package com.training.demo.controller;

import java.util.List;

import jakarta.validation.constraints.Positive;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.training.demo.dto.WalletDebitRequestDto;
import com.training.demo.dto.WalletRefundRequestDto;
import com.training.demo.dto.WalletTopUpRequestDto;
import com.training.demo.dto.WalletTransactionResponseDto;
import com.training.demo.service.WalletTransactionService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/customers/{customerId}/wallet")
@RequiredArgsConstructor
public class WalletTransactionController {
	
	private final WalletTransactionService walletTransactionService;

    // 1. Wallet top-up API
    @PostMapping("/top-up")
    public ResponseEntity<WalletTransactionResponseDto> topUp( @PathVariable @Positive Long customerId,@Valid @RequestBody WalletTopUpRequestDto requestDto) {

        return ResponseEntity.ok( walletTransactionService.topUp(customerId, requestDto));
    }

    // 2. Wallet debit API
    @PostMapping("/debit")
    public ResponseEntity<WalletTransactionResponseDto> debit( @PathVariable @Positive Long customerId,@Valid @RequestBody WalletDebitRequestDto requestDto) {

        return ResponseEntity.ok(
                walletTransactionService.debit(customerId, requestDto));
    }

    // 3. Wallet refund API
    @PostMapping("/refund")
    public ResponseEntity<WalletTransactionResponseDto> refund(
            @PathVariable @Positive  Long customerId,
            @Valid @RequestBody WalletRefundRequestDto requestDto) {

        return ResponseEntity.ok(
                walletTransactionService.refund(customerId, requestDto));
    }

    // 4. Get wallet transaction history
    @GetMapping("/transactions")
    public ResponseEntity<List<WalletTransactionResponseDto>> getTransactions(
            @PathVariable @Positive Long customerId) {

        return ResponseEntity.ok(
                walletTransactionService.getTransactions(customerId));
    }
	

}
