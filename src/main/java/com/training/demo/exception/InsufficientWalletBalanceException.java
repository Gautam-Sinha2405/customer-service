package com.training.demo.exception;

public class InsufficientWalletBalanceException extends RuntimeException {
	

    private static final long serialVersionUID = 1L;

    public InsufficientWalletBalanceException(String message) {
        super(message);
    }
}


