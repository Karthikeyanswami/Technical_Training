package com.fidelity.empl.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fidelity.empl.entity.Employee;
import com.fidelity.empl.exceptions.EmployeeNotFoundException;
import com.fidelity.empl.repository.EmployeeRepo;

@Service
public class EmployeeServiceImpl implements EmployeeService{
	
	@Autowired 
	EmployeeRepo repo;
	public int addEmployee(Employee e) {
		repo.save(e);
		return e.getEmpid();
	}
	@Override
	public List<Employee> getEmployees() {
		return repo.findAll();
	}
	@Override
	public Employee getEmployeeById(int empid) {
		Optional<Employee> opt = repo.findById(empid);
		if (!opt.isPresent())
			throw new EmployeeNotFoundException();
		return opt.get();
	}
	@Override
	public int editEmployee(Employee e) {
		repo.save(e);
		return e.getEmpid();
	}
	@Override
	public int deleteEmployeeById(int empid) {
		repo.deleteById(empid);
		return empid;
	}
	@Override
	public List<Employee> getEmployeeByJob(String job) {
		List<Employee> lst = repo.findByJob(job);
		return lst;
	}
	
}
