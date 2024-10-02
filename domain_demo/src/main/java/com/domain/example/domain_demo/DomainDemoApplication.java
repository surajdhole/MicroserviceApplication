package com.domain.example.domain_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class DomainDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DomainDemoApplication.class, args);
	}

}
