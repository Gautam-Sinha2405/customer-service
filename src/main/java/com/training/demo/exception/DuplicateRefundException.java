package com.training.demo.exception;

public class DuplicateRefundException extends RuntimeException{
	
    private static final long serialVersionUID = 1L;
	
	public DuplicateRefundException(String message) {
		super(message);
	}
	
	

}
