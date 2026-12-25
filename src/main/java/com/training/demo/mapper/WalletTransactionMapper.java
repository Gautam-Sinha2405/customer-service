package com.training.demo.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.training.demo.dto.WalletTransactionResponseDto;
import com.training.demo.entity.WalletTransaction;

@Mapper(componentModel = "spring")
public interface WalletTransactionMapper {

    @Mapping(source = "id", target = "transactionId")
    @Mapping(source = "customer.id", target = "customerId")
    @Mapping(source = "transactionType", target = "type")
    @Mapping(target = "orderId", ignore = true)
    WalletTransactionResponseDto toResponseDto(
            WalletTransaction walletTransaction);
}