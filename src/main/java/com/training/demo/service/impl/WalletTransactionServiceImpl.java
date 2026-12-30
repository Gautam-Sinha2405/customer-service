package com.training.demo.service.impl;

import java.util.List;
import com.training.demo.exception.CustomerInactiveException;
import com.training.demo.exception.InsufficientWalletBalanceException;

import org.springframework.stereotype.Service;

import com.training.demo.dto.WalletDebitRequestDto;
import com.training.demo.dto.WalletRefundRequestDto;
import com.training.demo.dto.WalletTopUpRequestDto;
import com.training.demo.dto.WalletTransactionResponseDto;
import com.training.demo.mapper.WalletTransactionMapper;
import com.training.demo.repository.CustomerRepository;
import com.training.demo.repository.WalletTransactionRepository;
import com.training.demo.service.WalletTransactionService;

import java.math.BigDecimal;

import org.springframework.transaction.annotation.Transactional;

import com.training.demo.entity.Customer;
import com.training.demo.entity.WalletTransaction;
import com.training.demo.entity.WalletTransactionType;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WalletTransactionServiceImpl  implements WalletTransactionService  {
	
	 private final CustomerRepository customerRepository;

	 private final WalletTransactionRepository walletTransactionRepository;

	 private final WalletTransactionMapper walletTransactionMapper;

	 @Override
	 @Transactional
	 public WalletTransactionResponseDto topUp(Long customerId,WalletTopUpRequestDto requestDto) {

	     Customer customer = customerRepository.findById(customerId)
	             .orElseThrow(() ->
	                     new RuntimeException("Customer not found: " + customerId));

	     // Check customer status
	     if (!customer.isActive()) {
	    	    throw new CustomerInactiveException(
	    	        "Inactive customer cannot perform wallet top-up"
	    	    );
	    	}

	     BigDecimal amount = requestDto.getAmount();

	     customer.setWalletBalance(
	             customer.getWalletBalance().add(amount));

	     Customer updatedCustomer = customerRepository.save(customer);

	     WalletTransaction transaction = WalletTransaction.builder()
	             .customer(updatedCustomer)
	             .transactionType(WalletTransactionType.TOP_UP)
	             .amount(amount)
	             .balanceAfter(updatedCustomer.getWalletBalance())
	             .description("Wallet top-up")
	             .build();

	     WalletTransaction savedTransaction =
	             walletTransactionRepository.save(transaction);

	     return walletTransactionMapper.toResponseDto(savedTransaction);
	 }


		@Override
		@Transactional
		public WalletTransactionResponseDto debit(
		        Long customerId,
		        WalletDebitRequestDto requestDto) {
		
		    // Step 1: Find customer
		    Customer customer = customerRepository.findById(customerId)
		            .orElseThrow(() ->
		                    new RuntimeException("Customer not found: " + customerId));
		
		    
		    // Step 2: Check customer status
		    if (!customer.isActive()) {
		        throw new CustomerInactiveException(
		            "Inactive customer cannot perform wallet debit"
		        );
		    }
		
		    // Step 3: Get amount and reference ID
		    BigDecimal amount = requestDto.getAmount();
		    String referenceId = requestDto.getReferenceId();
		
		    // Step 4: Check for duplicate debit
		    boolean alreadyDebited = walletTransactionRepository
		            .findByCustomer_IdAndReferenceIdAndTransactionType(
		                    customerId, referenceId, WalletTransactionType.DEBIT)
		            .isPresent();
		
		    if (alreadyDebited) {
		        throw new RuntimeException(
		                "Wallet debit already processed for reference: " + referenceId);
		    }
		
		 // Step 5: Check sufficient wallet balance
		    if (customer.getWalletBalance().compareTo(amount) < 0) {
		        throw new InsufficientWalletBalanceException(
		                "Insufficient wallet balance. Available balance: "
		                + customer.getWalletBalance()
		                + ", required amount: "
		                + amount
		        );
		    }
		
		    // Step 6: Deduct amount from wallet
		    customer.setWalletBalance(
		            customer.getWalletBalance().subtract(amount));
		
		    Customer updatedCustomer = customerRepository.save(customer);
		
		    // Step 7: Create debit transaction
		    WalletTransaction transaction = WalletTransaction.builder()
		            .customer(updatedCustomer)
		            .transactionType(WalletTransactionType.DEBIT)
		            .amount(amount)
		            .referenceId(referenceId)
		            .balanceAfter(updatedCustomer.getWalletBalance())
		            .description("Wallet debit")
		            .build();
		
		    // Step 8: Save transaction
		    WalletTransaction savedTransaction =
		            walletTransactionRepository.save(transaction);
		
		    // Step 9: Return response DTO
		    return walletTransactionMapper.toResponseDto(savedTransaction);
		}


		@Override
		@Transactional
		public WalletTransactionResponseDto refund(
		        Long customerId,
		        WalletRefundRequestDto requestDto) {
		
		    // Step 1: Find customer
		    Customer customer = customerRepository.findById(customerId)
		            .orElseThrow(() ->
		                    new RuntimeException("Customer not found: " + customerId));
		
//		    // Step 2: Check customer status
//		    if (!customer.isActive()) {
//		        throw new RuntimeException("Customer is not active");
//		    }
		
		    // Step 3: Get refund amount and reference ID
		    BigDecimal amount = requestDto.getAmount();
		    String referenceId = requestDto.getReferenceId();
		
		    // Step 4: Find original debit transaction
		    WalletTransaction originalDebit =
		            walletTransactionRepository
		                    .findByCustomer_IdAndReferenceIdAndTransactionType(
		                            customerId,
		                            referenceId,
		                            WalletTransactionType.DEBIT)
		                    .orElseThrow(() ->
		                            new RuntimeException("Original debit not found"));
		
		    // Step 5: Check whether refund was already processed
		    boolean alreadyRefunded = walletTransactionRepository
		            .findByCustomer_IdAndReferenceIdAndTransactionType(
		                    customerId,
		                    referenceId,
		                    WalletTransactionType.REFUND)
		            .isPresent();
		
		    if (alreadyRefunded) {
		        throw new RuntimeException("Refund already processed");
		    }
		
		    // Step 6: Verify refund amount
		    if (originalDebit.getAmount().compareTo(amount) != 0) {
		        throw new RuntimeException(
		                "Refund amount must match the original debit amount");
		    }
		
		    // Step 7: Add refund amount to wallet
		    customer.setWalletBalance(
		            customer.getWalletBalance().add(amount));
		
		    Customer updatedCustomer = customerRepository.save(customer);
		
		    // Step 8: Create refund transaction
		    WalletTransaction transaction = WalletTransaction.builder()
		            .customer(updatedCustomer)
		            .transactionType(WalletTransactionType.REFUND)
		            .amount(amount)
		            .referenceId(referenceId)
		            .balanceAfter(updatedCustomer.getWalletBalance())
		            .description("Wallet refund")
		            .build();
		
		    // Step 9: Save refund transaction
		    WalletTransaction savedTransaction =
		            walletTransactionRepository.save(transaction);
		
		    // Step 10: Return response
		    return walletTransactionMapper.toResponseDto(savedTransaction);
		}
		

		@Override
		@Transactional(readOnly = true)
		public List<WalletTransactionResponseDto> getTransactions(Long customerId) {

		    // Step 1: Check whether customer exists
		    customerRepository.findById(customerId)
		            .orElseThrow(() ->
		                    new RuntimeException("Customer not found: " + customerId));

		    // Step 2: Fetch all transactions for this customer
		    List<WalletTransaction> transactions =
		            walletTransactionRepository
		                    .findByCustomer_IdOrderByCreatedAtDesc(customerId);

		    // Step 3: Convert entity list into response DTO list
		    return transactions.stream()
		            .map(walletTransactionMapper::toResponseDto)
		            .toList();
		}


}
