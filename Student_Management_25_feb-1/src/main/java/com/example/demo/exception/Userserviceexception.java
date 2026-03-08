package com.example.demo.exception;

import org.springframework.http.HttpStatus;

public class Userserviceexception extends RuntimeException{
	private String msg;
	private HttpStatus httpStatus;

	public Userserviceexception(String msg, HttpStatus httpStatus) {
		this.msg=msg;
		this.httpStatus=httpStatus;
		
	}

	@Override
	public String getMessage() {
		// TODO Auto-generated method stub
		return msg;
	}
	public HttpStatus getstatuscode() {
		return httpStatus;
	}
	
	

}
