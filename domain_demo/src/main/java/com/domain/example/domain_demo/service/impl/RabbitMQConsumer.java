package com.domain.example.domain_demo.service.impl;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.domain.example.domain_demo.configuration.RabbitMqConfiguration;
import com.domain.example.domain_demo.model.Employee;
import com.domain.example.domain_demo.service.DomainService;
import com.rabbitmq.client.Channel;

@Service
public class RabbitMQConsumer {
	
	@Autowired
	private DomainService domainService;
	
	@RabbitListener(queues = RabbitMqConfiguration.QUEUE_NAME)
	public void consumeMessage(Object message, Channel channel, Long tag) {
		try {
			System.out.println("Message is" + message);
			if(message instanceof List) {
				List<?> list = Arrays.asList((Object[])message);
				System.out.println("I got a list!!!!");
			}
		} catch(Exception ex) {
			try {
				channel.basicNack(tag, false, true); //For re-processing/ requeue message
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
