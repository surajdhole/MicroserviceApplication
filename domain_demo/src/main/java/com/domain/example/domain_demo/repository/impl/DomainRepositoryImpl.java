package com.domain.example.domain_demo.repository.impl;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.domain.example.domain_demo.model.Employee;
import com.domain.example.domain_demo.repository.DomainRepository;

@Component
public class DomainRepositoryImpl implements DomainRepository{
	
	static List<Employee> employeeList = new ArrayList<Employee>();
	static {
        
		employeeList.add(new Employee(111, "Jiya Brein", 32, "Female", "HR", 2011, 25000.0));
		employeeList.add(new Employee(122, "Paul Niksui", 25, "Male", "Sales And Marketing", 2015, 13500.0));
		employeeList.add(new Employee(133, "Martin Theron", 29, "Male", "Infrastructure", 2012, 18000.0));
		employeeList.add(new Employee(144, "Murali Gowda", 28, "Male", "Product Development", 2014, 32500.0));
		employeeList.add(new Employee(155, "Nima Roy", 27, "Female", "HR", 2013, 22700.0));
		employeeList.add(new Employee(166, "Iqbal Hussain", 43, "Male", "Security And Transport", 2016, 10500.0));
		employeeList.add(new Employee(177, "Manu Sharma", 35, "Male", "Account And Finance", 2010, 27000.0));
		employeeList.add(new Employee(188, "Wang Liu", 31, "Male", "Product Development", 2015, 34500.0));
		employeeList.add(new Employee(199, "Amelia Zoe", 24, "Female", "Sales And Marketing", 2016, 11500.0));
		employeeList.add(new Employee(200, "Jaden Dough", 38, "Male", "Security And Transport", 2015, 11000.5));
		employeeList.add(new Employee(211, "Jasna Kaur", 27, "Female", "Infrastructure", 2014, 15700.0));
		employeeList.add(new Employee(222, "Nitin Joshi", 25, "Male", "Product Development", 2016, 28200.0));
		employeeList.add(new Employee(233, "Jyothi Reddy", 27, "Female", "Account And Finance", 2013, 21300.0));
		employeeList.add(new Employee(244, "Nicolus Den", 24, "Male", "Sales And Marketing", 2017, 10700.5));
		employeeList.add(new Employee(255, "Ali Baig", 23, "Male", "Infrastructure", 2018, 12700.0));
		employeeList.add(new Employee(266, "Sanvi Pandey", 26, "Female", "Product Development", 2015, 28900.0));
		employeeList.add(new Employee(277, "Anuj Chettiar", 31, "Male", "Product Development", 2012, 35700.0));

	}

	@Override
	public Employee getEmployee(Integer empId) {
		Optional<Employee> emp = employeeList.stream().filter(e -> e.getId()==empId).findFirst();
		//sortListWithAge();
		if(emp.isPresent())
			return emp.get();
		return null;
	}

	@Override
	public List<Employee> getAllEmployees() {
		// TODO Auto-generated method stub
		return employeeList;
	}

	@Override
	public void saveAllEmployees(List<Employee> list) {
		employeeList.addAll(list);
	}

	@Override
	public Map<String, Long> getMaleAndFemaleCount() {
		Map<String, Long> maleAndFemaleCount = employeeList.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
		return maleAndFemaleCount;
	}

	@Override
	public void saveEmployee(Employee employee) {
		employeeList.add(employee);
	}
	
	
	public void getEmployeeNames() {
		employeeList.stream().filter(e -> e.getYearOfJoining() > 2015).forEach(e -> System.out.println(e.getName()));		
	}
 
	public void getYoungestMale() {
		String name = employeeList.stream().filter(e -> "Product Development".equalsIgnoreCase(e.getDepartment()))
		.min(Comparator.comparing(Employee::getAge)).map(Employee::getName).get();
		System.out.println(name);
	}
	
	public void sortListWithAge() {
		employeeList.stream().sorted(Comparator.comparing(Employee::getAge)).map(Employee::getAge).forEach(System.out::println);;
	}
}