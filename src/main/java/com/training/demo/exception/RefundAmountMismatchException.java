package com.training.demo.exception;

public class RefundAmountMismatchException extends RuntimeException {
	
    private static final long serialVersionUID = 1L;
	public RefundAmountMismatchException(String message) {
		super(message);
	}

}
