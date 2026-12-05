package com.training.demo.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.training.demo.dto.WalletDebitRequestDto;
import com.training.demo.dto.WalletRefundRequestDto;
import com.training.demo.dto.WalletTopUpRequestDto;
import com.training.demo.dto.WalletTransactionResponseDto;
import com.training.demo.mapper.WalletTransactionMapper;
import com.training.demo.repository.CustomerRepository;
import com.training.demo.repository.WalletTransactionRepository;
import com.training.demo.service.WalletTransactionService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WalletTransactionServiceImpl  implements WalletTransactionService  {
	
	 private final CustomerRepository customerRepository;

	 private final WalletTransactionRepository walletTransactionRepository;

	 private final WalletTransactionMapper walletTransactionMapper;

	 @Override
	 public WalletTransactionResponseDto topUp(Long customerId, WalletTopUpRequestDto requestDto) {
		// TODO Auto-generated method stub
		return null;
	 }

	 @Override
	 public WalletTransactionResponseDto debit(Long customerId, WalletDebitRequestDto requestDto) {
		// TODO Auto-generated method stub
		return null;
	 }

	 @Override
	 public WalletTransactionResponseDto refund(Long customerId, WalletRefundRequestDto requestDto) {
		// TODO Auto-generated method stub
		return null;
	 }

	 @Override
	 public List<WalletTransactionResponseDto> getTransactions(Long customerId) {
		// TODO Auto-generated method stub
		return null;
	 }


}
