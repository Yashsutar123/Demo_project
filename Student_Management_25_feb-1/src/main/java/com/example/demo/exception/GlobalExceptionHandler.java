    package com.example.demo.exception;

	import org.springframework.http.HttpStatus;
	import org.springframework.http.ResponseEntity;
	import org.springframework.web.bind.annotation.ControllerAdvice;
	import org.springframework.web.bind.annotation.ExceptionHandler;

	@ControllerAdvice
	public class GlobalExceptionHandler {

	    @ExceptionHandler(Userserviceexception.class)
	    public ResponseEntity<String> handleAllExceptions(Userserviceexception ex) {

	        return new ResponseEntity<>(ex.getMessage(), ex.getstatuscode());
	    }
	    
	    
	    @ExceptionHandler(Exception.class)
	    public ResponseEntity<String> handleAllExceptions(Exception ex) {

	        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
	    }
	}

