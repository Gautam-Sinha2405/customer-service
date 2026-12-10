package com.training.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.training.demo.entity.WalletTransaction;
import com.training.demo.entity.WalletTransactionType;

public interface WalletTransactionRepository extends JpaRepository<WalletTransaction, Long>{
	// Find a transaction using customer ID, reference ID and transaction type
    Optional<WalletTransaction> findByCustomer_IdAndReferenceIdAndTransactionType(
            Long customerId,
            String referenceId,
            WalletTransactionType transactionType);

    // Fetch all customer transactions, newest first
    List<WalletTransaction> findByCustomer_IdOrderByCreatedAtDesc( Long customerId);
	
	

}
