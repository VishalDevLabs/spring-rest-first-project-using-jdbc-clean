package com.spring.DAO;

import java.util.List;

public interface EmployeeDAO {
	List<Employee> getEmployeeList();
	Employee getEmployeeById(int id);
	Employee addEmployee(Employee employee);
	void deleteEmployeeByID(int id);
	EmployeeWithoutID updateEmployee(int id,EmployeeWithoutID toBeUpdatedEmp);
	int getEmployeeSize();


}
