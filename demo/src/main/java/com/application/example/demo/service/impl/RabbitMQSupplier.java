package com.application.example.demo.service.impl;

import java.util.List;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.application.example.demo.configuration.RabbitMQConfiguration;
import com.application.example.demo.entity.Employee;
import com.application.example.demo.service.RabbitMQueueService;

@Service
public class RabbitMQSupplier implements RabbitMQueueService {
	
	@Autowired
	RabbitTemplate rabbitTemplate;
	
	public void sendMessage(String message) {
		rabbitTemplate.convertAndSend(RabbitMQConfiguration.EXCHANGE_NAME, RabbitMQConfiguration.ROUTING_KEY, message);
	}

	@Override
	public void saveAllEmployees(List<Employee> empList) {
		rabbitTemplate.convertAndSend(RabbitMQConfiguration.EXCHANGE_NAME, RabbitMQConfiguration.ROUTING_KEY, empList);
	}

}
