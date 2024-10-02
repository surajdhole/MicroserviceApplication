package com.gateway.example.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableDiscoveryClient
public class ApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiApplication.class, args);
	}
	
	@Bean
	public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
	    return builder.routes()
	        // Route for employee service using Eureka
	        .route("employee-service-route", r -> r.path("/application/**")
	        		.uri("lb://application")) 
	        		//.uri("http://localhost:8081")) // Eureka service name as URI
	        // Route for order service using Eureka
	        .route("domain-demo-route", r -> r.path("/employee/**")
	            .uri("lb://domain"))
	        .build();
	}


}
