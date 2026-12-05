package com.training.demo.service;

import java.util.List;

import com.training.demo.dto.WalletDebitRequestDto;
import com.training.demo.dto.WalletRefundRequestDto;
import com.training.demo.dto.WalletTopUpRequestDto;
import com.training.demo.dto.WalletTransactionResponseDto;

public interface WalletTransactionService {
	
	  	WalletTransactionResponseDto topUp( Long customerId, WalletTopUpRequestDto requestDto );

	    WalletTransactionResponseDto debit(Long customerId,WalletDebitRequestDto requestDto );

	    WalletTransactionResponseDto refund( Long customerId,WalletRefundRequestDto requestDto);

	    List<WalletTransactionResponseDto> getTransactions( Long customerId );

}
