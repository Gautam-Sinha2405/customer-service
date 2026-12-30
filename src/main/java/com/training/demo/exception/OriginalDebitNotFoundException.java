package com.training.demo.exception;

public class OriginalDebitNotFoundException extends RuntimeException{
	
    private static final long serialVersionUID = 1L;
	public OriginalDebitNotFoundException(String message) {
        super(message);
    }

}
