package com.ems.service;
import java.util.List;

import org.springframework.stereotype.Service;
import com.ems.controller.EmployeeController;
import com.ems.model.Employee;
import com.ems.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeController employeeController;
	private EmployeeRepository repository;

	public EmployeeService(EmployeeRepository repository, EmployeeController employeeController) {
		super();
		this.repository = repository;
		this.employeeController = employeeController;
	}

	public Employee saveEmployee(Employee employee) {
		return repository.save(employee);
		
	}

	public Employee checkEmployee(String email, String password) {
		return repository.findByEmailAndPassword(email, password).orElse(new Employee());
	}

	public List<Employee> getAllEmployees() {
		return repository.findAll();
	}

	public Employee searchEmployee(String email) {
		return repository.findByEmail(email).orElse(new Employee());
	}
}
