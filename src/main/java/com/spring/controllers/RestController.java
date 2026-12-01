package com.spring.controllers;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.spring.DAO.Employee;
import com.spring.DAO.EmployeeDAO;
import com.spring.DAO.EmployeeNotFound;
import com.spring.DAO.EmployeeWithoutID;
import com.spring.config.Test;

@org.springframework.web.bind.annotation.RestController
public class RestController {

	@Autowired
	private Test test;
	@Autowired
	EmployeeDAO employeeDAO;
	@GetMapping(value="/employee")
	public ResponseEntity<List<Employee>>getEmployeeList() throws Exception {
		List<Employee> employeeList=employeeDAO.getEmployeeList();
		return ResponseEntity.status(HttpStatus.OK).body(employeeList);	
	}
	@GetMapping("/test")
	public String getName() {
		return test.getName();
	}
	
	@PostMapping("/add-emp")
	public ResponseEntity<Employee>addEmployee(@RequestBody Employee employee){
		
		Employee addedEmp=employeeDAO.addEmployee(employee);
		return ResponseEntity.status(HttpStatus.CREATED).body(addedEmp);	
	}
	@GetMapping("/employee/{id}")
	public ResponseEntity<Employee>getEmployeeByID(@PathVariable int id) throws Exception{
		
		if(employeeDAO.getEmployeeSize()<id)
		{
			throw new EmployeeNotFound("Employee with"+" "+ id +" "+ "not found");
		}
		Employee emp=employeeDAO.getEmployeeById(id);
		return ResponseEntity.status(HttpStatus.OK).body(emp);	
	}
	@DeleteMapping("/deleteemp/{id}")
	public String deleteEmployeeByID(@PathVariable int id) {
		employeeDAO.deleteEmployeeByID(id);
		return "Employee with id"+" "+id+" "+"has been deleted";
	}
	
	
	@PutMapping("/updateemp/{id}")
	public ResponseEntity<EmployeeWithoutID>updateEmployee(@PathVariable int id,@RequestBody EmployeeWithoutID toBeUpdatedEmp){
		EmployeeWithoutID updatedEmp=employeeDAO.updateEmployee(id,toBeUpdatedEmp);
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(updatedEmp);
		
		
		
	}
	
	
	
	
}
