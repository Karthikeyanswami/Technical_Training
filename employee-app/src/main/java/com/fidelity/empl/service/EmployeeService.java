package com.fidelity.empl.service;

import java.util.List;

import com.fidelity.empl.entity.Employee;

public interface EmployeeService {
	int addEmployee(Employee e);
	List<Employee> getEmployees();
	Employee getEmployeeById(int empid);
	int editEmployee(Employee e);
	int deleteEmployeeById(int empid);
	List<Employee> getEmployeeByJob(String job);
}
