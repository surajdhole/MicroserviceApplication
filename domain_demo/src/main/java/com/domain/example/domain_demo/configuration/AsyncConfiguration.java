package com.domain.example.domain_demo.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

@EnableAsync
@Configuration
public class AsyncConfiguration {
	
	/* Using executor service we will be needing submit method : ex.submit(() -> {//in this we'll write a code});
	 * @Bean public ExecutorService createExecutor() { ExecutorService ex =
	 * Executors.newFixedThreadPool(5); return ex; }
	 */
	
	@Bean(name = "taskExecutor")
	public ThreadPoolTaskExecutor createThreadPool() {
		ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
		executor.setCorePoolSize(5);
		executor.setMaxPoolSize(7);
		executor.setThreadNamePrefix("Suraj-");
		executor.initialize();
		return executor;
	}
}
