package com.ExceptionHandling;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(AttendanceAlreadyExistsException.class)
	public ResponseEntity<Object> except(AttendanceAlreadyExistsException ar){
		return new ResponseEntity<Object>(ar.getMessage(), HttpStatus.ALREADY_REPORTED);
	}
}
