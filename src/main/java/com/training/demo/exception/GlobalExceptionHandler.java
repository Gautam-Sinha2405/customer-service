package com.training.demo.exception;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.dao.PessimisticLockingFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;



@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
	 @ExceptionHandler(ApiException.class)
	    public ResponseEntity<ApiError> handleApiException(ApiException ex, HttpServletRequest request) {

	        if (ex.getStatus().is5xxServerError()) {
	            log.error("{} {} failed: {}",
	                    request.getMethod(),
	                    request.getRequestURI(),
	                    ex.getMessage(),
	                    ex);
	        } else {
	            log.warn("{} {} rejected: [{}] {}",
	                    request.getMethod(),
	                    request.getRequestURI(),
	                    ex.getErrorCode(),
	                    ex.getMessage());
	        }

	        return build(
	                ex.getStatus(),
	                ex.getErrorCode(),
	                ex.getMessage(),
	                request,
	                null
	        );
	    }
		@ExceptionHandler(CustomerInactiveException.class)
		public ResponseEntity<ApiError> handleCustomerInactive(
		         CustomerInactiveException ex,
		         HttpServletRequest request) {
	
		     log.warn("Inactive customer operation rejected: {}",
		             ex.getMessage());
	
		     return build(
		             HttpStatus.FORBIDDEN,
		             "CUSTOMER_INACTIVE",
		             ex.getMessage(),
		             request,
		             null
		     );
		 }

	    @ExceptionHandler(MethodArgumentNotValidException.class)
	    public ResponseEntity<ApiError> handleBodyValidation(
	            MethodArgumentNotValidException ex,
	            HttpServletRequest request) {

	        Map<String, String> fieldErrors = new LinkedHashMap<>();

	        ex.getBindingResult().getFieldErrors()
	                .forEach(error -> fieldErrors.putIfAbsent(
	                        error.getField(),
	                        Objects.toString(
	                                error.getDefaultMessage(),
	                                "Invalid value"
	                        )
	                ));

	        ex.getBindingResult().getGlobalErrors()
	                .forEach(error -> fieldErrors.putIfAbsent(
	                        error.getObjectName(),
	                        Objects.toString(
	                                error.getDefaultMessage(),
	                                "Invalid value"
	                        )
	                ));

	        return build(
	                ErrorCode.VALIDATION_FAILED,
	                "Validation failed",
	                request,
	                fieldErrors
	        );
	    }

	    @ExceptionHandler(HandlerMethodValidationException.class)
	    public ResponseEntity<ApiError> handleParameterValidation(
	            HandlerMethodValidationException ex,
	            HttpServletRequest request) {

	        Map<String, String> fieldErrors = new LinkedHashMap<>();

	        ex.getParameterValidationResults().forEach(result ->
	                result.getResolvableErrors().forEach(error ->
	                        fieldErrors.putIfAbsent(
	                                Objects.toString(
	                                        result.getMethodParameter()
	                                                .getParameterName(),
	                                        "parameter"
	                                ),
	                                Objects.toString(
	                                        error.getDefaultMessage(),
	                                        "Invalid value"
	                                )
	                        )
	                )
	        );

	        return build(
	                ErrorCode.VALIDATION_FAILED,
	                "Validation failed",
	                request,
	                fieldErrors
	        );
	    }

	    @ExceptionHandler(HttpMessageNotReadableException.class)
	    public ResponseEntity<ApiError> handleUnreadable(
	            HttpMessageNotReadableException ex,
	            HttpServletRequest request) {

	        return build(
	                ErrorCode.MALFORMED_REQUEST,
	                "Request body is missing or is not valid JSON",
	                request,
	                null
	        );
	    }

	    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
	    public ResponseEntity<ApiError> handleTypeMismatch(
	            MethodArgumentTypeMismatchException ex,
	            HttpServletRequest request) {

	        String message = "Invalid value '%s' for parameter '%s'"
	                .formatted(ex.getValue(), ex.getName());

	        return build(
	                ErrorCode.MALFORMED_REQUEST,
	                message,
	                request,
	                null
	        );
	    }

	    @ExceptionHandler(MissingServletRequestParameterException.class)
	    public ResponseEntity<ApiError> handleMissingParam(
	            MissingServletRequestParameterException ex,
	            HttpServletRequest request) {

	        return build(
	                ErrorCode.MALFORMED_REQUEST,
	                "Required parameter '" + ex.getParameterName()
	                        + "' is missing",
	                request,
	                null
	        );
	    }

	    @ExceptionHandler(NoResourceFoundException.class)
	    public ResponseEntity<ApiError> handleNoResource(
	            NoResourceFoundException ex,
	            HttpServletRequest request) {

	        return build(
	                ErrorCode.ENDPOINT_NOT_FOUND,
	                "No endpoint " + request.getMethod()
	                        + " " + request.getRequestURI(),
	                request,
	                null
	        );
	    }

	    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
	    public ResponseEntity<ApiError> handleMethodNotAllowed(
	            HttpRequestMethodNotSupportedException ex,
	            HttpServletRequest request) {

	        return build(
	                ErrorCode.METHOD_NOT_ALLOWED,
	                ex.getMessage(),
	                request,
	                null
	        );
	    }

	    @ExceptionHandler(DataIntegrityViolationException.class)
	    public ResponseEntity<ApiError> handleDataIntegrity( DataIntegrityViolationException ex, HttpServletRequest request) {

	        log.warn("Data integrity violation on {} {}: {}",
	                request.getMethod(),
	                request.getRequestURI(),
	                ex.getMostSpecificCause().getMessage());

	        return build(
	                ErrorCode.DATA_CONFLICT,
	                "The request conflicts with existing data",
	                request,
	                null
	        );
	    }
	    @ExceptionHandler(InsufficientWalletBalanceException.class)
	    public ResponseEntity<ApiError> handleInsufficientWalletBalance(
	            InsufficientWalletBalanceException ex,
	            HttpServletRequest request) {

	        log.warn("Wallet debit rejected: {}", ex.getMessage());

	        return build(
	                HttpStatus.CONFLICT,
	                "INSUFFICIENT_WALLET_BALANCE",
	                ex.getMessage(),
	                request,
	                null
	        );
	    }

	    @ExceptionHandler({
	            OptimisticLockingFailureException.class,
	            PessimisticLockingFailureException.class
	    })
	    public ResponseEntity<ApiError> handleLocking(
	            RuntimeException ex,
	            HttpServletRequest request) {

	        return build(
	                ErrorCode.CONCURRENT_MODIFICATION,
	                "The resource was modified concurrently, please retry",
	                request,
	                null
	        );
	    }

	    @ExceptionHandler(Exception.class)
	    public ResponseEntity<ApiError> handleUnexpected(
	            Exception ex,
	            HttpServletRequest request) {

	        log.error("Unexpected error on {} {}",
	                request.getMethod(),
	                request.getRequestURI(),
	                ex);

	        return build(
	                ErrorCode.INTERNAL_ERROR,
	                "An unexpected error occurred",
	                request,
	                null
	        );
	        
	    }
		@ExceptionHandler(OriginalDebitNotFoundException.class)
		public ResponseEntity<ApiError> handleOriginalDebitNotFound(
		        OriginalDebitNotFoundException ex,
		        HttpServletRequest request) {
		
		    log.warn("Original debit not found: {}", ex.getMessage());
		
		    return build(
		            HttpStatus.NOT_FOUND,
		            "ORIGINAL_DEBIT_NOT_FOUND",
		            ex.getMessage(),
		            request,
		            null
		    );
		}
		
		@ExceptionHandler(DuplicateRefundException.class)
		public ResponseEntity<ApiError> handleDuplicateRefund(
		        DuplicateRefundException ex,
		        HttpServletRequest request) {
		
		    log.warn("Duplicate refund rejected: {}", ex.getMessage());
		
		    return build(
		            HttpStatus.CONFLICT,
		            "DUPLICATE_REFUND",
		            ex.getMessage(),
		            request,
		            null
		    );
		}
		
		@ExceptionHandler(RefundAmountMismatchException.class)
		public ResponseEntity<ApiError> handleRefundAmountMismatch(
		        RefundAmountMismatchException ex,
		        HttpServletRequest request) {
		
		    log.warn("Refund amount mismatch: {}", ex.getMessage());
		
		    return build(
		            HttpStatus.BAD_REQUEST,
		            "REFUND_AMOUNT_MISMATCH",
		            ex.getMessage(),
		            request,
		            null
		    );
}

	        
	        
	        
	        
	        
	        
	    

	    private ResponseEntity<ApiError> build(
	            ErrorCode code,
	            String message,
	            HttpServletRequest request,
	            Map<String, String> fieldErrors) {

	        return build(
	                code.getStatus(),
	                code.name(),
	                message,
	                request,
	                fieldErrors
	        );
	    }

	    private ResponseEntity<ApiError> build(
	            HttpStatus status,
	            String errorCode,
	            String message,
	            HttpServletRequest request,
	            Map<String, String> fieldErrors) {

	        ApiError body = new ApiError(
	                Instant.now(),
	                status.value(),
	                status.getReasonPhrase(),
	                errorCode,
	                message,
	                request.getRequestURI(),
	                fieldErrors
	        );

	        return ResponseEntity.status(status).body(body);
	    }
	
	
	

}
