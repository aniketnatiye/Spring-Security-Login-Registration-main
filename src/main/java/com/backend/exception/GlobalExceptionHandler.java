package com.backend.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	 @ExceptionHandler(MethodArgumentNotValidException.class)
	    public ResponseEntity<ApiError> handleValidationException(
	            MethodArgumentNotValidException ex) {

	        FieldError fieldError = ex.getBindingResult()
	                .getFieldErrors()
	                .get(0); // first validation error

	        return ResponseEntity
	                .status(HttpStatus.BAD_REQUEST)
	                .body(new ApiError(
	                        HttpStatus.BAD_REQUEST.value(),
	                        fieldError.getDefaultMessage(), // ⭐ ACTUAL MESSAGE
	                        System.currentTimeMillis()
	                ));
	    }

	 @ExceptionHandler(Exception.class)
	 public ResponseEntity<String> resourceNotFound(Exception ex) {
		 return ResponseEntity
				 .status(HttpStatus.BAD_REQUEST)
				 .body(ex.getMessage());
	 }
	 
	 @ExceptionHandler(RuntimeException.class)
	 public ResponseEntity<String> runtimeException(RuntimeException ex){
		 return ResponseEntity.status(HttpStatus.NOT_FOUND)
				 .body(ex.getMessage());
	 }
}
