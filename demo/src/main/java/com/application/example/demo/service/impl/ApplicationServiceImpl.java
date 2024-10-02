package com.application.example.demo.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.application.example.demo.entity.Employee;
import com.application.example.demo.service.ApplicationService;

@Service
public class ApplicationServiceImpl implements ApplicationService{
	
	@Autowired
	RestTemplate restTemplate;
	
	@Value("${com.domain.url}")
	String url;

	@Override
	public ResponseEntity<Employee> getEmployee(Integer empId) {
		ResponseEntity<Employee> emp = null;
		try {
			emp = restTemplate.getForEntity(url + "/getEmployee/" + empId, Employee.class);
		} catch(Exception ex) {
			System.out.println("Exception while fetching the employee details");
		}
 		return emp;
 		
 		//If I want to accept the completable future object then following code should be used.
		/*
		 * emp = restTemplate.exchange(url + "/getEmployee/" + empId, HttpMethod.GET,
		 * null, new ParameterizedTypeReference<CompletableFuture<Employee>>(){});
		 * 
		 * Employee e= null; try { e = emp.getBody().get(); } catch
		 * (InterruptedException | ExecutionException ex) { ex.printStackTrace(); }
		 * 
		 * return new ResponseEntity<>(e, HttpStatus.OK);
		 */
	}

	@Override
	public List<Employee> getAllEmployee() {
		ResponseEntity<List<Employee>> empList = restTemplate.exchange(url + "/getAllEmployees", HttpMethod.GET,
				null, new ParameterizedTypeReference<List<Employee>>(){});
		return empList.getBody();
	}

	@Override
	public Map<String, Long> getMaleAndFemaleCount() {
		ResponseEntity<Map<String, Long>> maleAndFemaleCount = restTemplate.exchange(url + "/getMaleAndFemaleCount", HttpMethod.GET, null, 
				new ParameterizedTypeReference<Map<String, Long>>() {});
		return maleAndFemaleCount.getBody();
	}

	@Override
	public String saveEmployee(Employee employee) {
		ResponseEntity<String> msg = restTemplate.postForEntity(url + "/saveEmployee", employee, String.class);
		return msg.getBody();
	}

}
