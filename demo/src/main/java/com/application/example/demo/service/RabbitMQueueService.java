package com.application.example.demo.service;

import java.util.List;

import com.application.example.demo.entity.Employee;

public interface RabbitMQueueService {
	
	public void sendMessage(String message);
	
	public void saveAllEmployees(List<Employee> empList);

}
