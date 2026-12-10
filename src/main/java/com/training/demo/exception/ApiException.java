package com.training.demo.exception;

import org.springframework.http.HttpStatus;

import lombok.Getter;

@Getter
public class ApiException extends RuntimeException{
	
	private final HttpStatus status;
    private final String errorCode;

    public ApiException(ErrorCode code, String message) {
        this(code.getStatus(), code.name(), message);
    }

    public ApiException(
            HttpStatus status,
            String errorCode,
            String message) {

        super(message);
        this.status = status;
        this.errorCode = errorCode;
    }

    public static ApiException notFound(
            ErrorCode code,
            String resource,
            Object id) {

        return new ApiException(
                code,
                resource + " not found with id: " + id
        );
    }

}
