package com.training.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.training.demo.entity.WalletTransaction;
import com.training.demo.entity.WalletTransactionType;

public interface WalletTransactionRepository extends JpaRepository<WalletTransaction, Long>{
	

    Optional<WalletTransaction> findByReferenceIdAndTransactionType(String referenceId,WalletTransactionType transactionType);
	
	//Optional<WalletTransaction> findByOrderIdAndType(Long orderId, WalletTransactionType type);
    
    Optional<WalletTransaction> findByOrderIdAndTransactionType(
            Long orderId,
            WalletTransactionType transactionType
    );
	
	List<WalletTransaction> findByCustomer_IdOrderByCreatedAtDesc(Long customerId);
	
	

}
