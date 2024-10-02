package com.application.example.demo.exception;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ApplicationExceptionHandler {

	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<ExceptionFormat> noEmployeeFoundException(String message) {
		ExceptionFormat ex = new ExceptionFormat();
		ex.setMessage(message);
		ex.setDate(new Date());
		return new ResponseEntity<>(ex, HttpStatus.NOT_FOUND);
	}
	

}
