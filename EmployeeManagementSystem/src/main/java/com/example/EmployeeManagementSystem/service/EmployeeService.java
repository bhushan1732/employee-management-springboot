package com.example.EmployeeManagementSystem.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.EmployeeManagementSystem.entity.Employee;
import com.example.EmployeeManagementSystem.repository.EmployeeRepository;

import lombok.Data;

@Service
@Data
public class EmployeeService {
	
	private final EmployeeRepository repository;
	
	public EmployeeService(EmployeeRepository repository)
	{
		this.repository=repository;
	}
	
	public Employee saveEmployee(Employee employee)
	{
		return repository.save(employee);
	}
	
	public List<Employee> getAllEmployees()
	{
		return repository.findAll();
	}
	
	public Employee getEmployeeById(Long id)
	{
		return repository.findById(id).orElse(null);
	}
	
	public Employee updateEmployee(Long id,Employee updatedEmployee)
	{
		Employee emp=repository.findById(id).orElse(null);
		if(emp!=null)
		{
			emp.setName(updatedEmployee.getName());
			emp.setDepartment(updatedEmployee.getDepartment());
			emp.setSalary(updatedEmployee.getSalary());
			return repository.save(emp);
		}
		return null;
	}
	public void deleteEmployee(Long id)
	{
		repository.deleteById(id);
	}
	

}
