package com.application.example.demo.exception;

public class EmployeeNotFoundException extends RuntimeException {

	private static final long serialVersionUID = -5381703964693922104L;

	public EmployeeNotFoundException(String message) {
		super(message);
	}
}
