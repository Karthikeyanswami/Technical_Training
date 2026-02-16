package com.fidelity.empl.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fidelity.empl.entity.Employee;
import com.fidelity.empl.service.EmployeeService;

@RestController
@RequestMapping("/api/v/employee")
@CrossOrigin(origins = "*")
public class EmployeeController {
	@Autowired EmployeeService service;
	
	@PostMapping
	public ResponseEntity<Object> addEmployee(@RequestBody Employee e) {
		int id = service.addEmployee(e);
		return ResponseEntity.status(HttpStatus.OK).build();//body("Employee with id "+ id +" has been created");
		//return "Employee with id "+ id +" has been created";
		
	}
	
	@GetMapping
	public ResponseEntity<List<Employee>> getEmployees(){
		List<Employee> lst = service.getEmployees();
		return ResponseEntity.status(HttpStatus.OK).body(lst);
	}
	
	@GetMapping("/{empid}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable int empid) {
		Employee e = service.getEmployeeById(empid);
		return ResponseEntity.status(HttpStatus.OK).body(e);
	}
	
	@PutMapping
	public ResponseEntity<Object> editEmployee(@RequestBody Employee e) {
		int r = service.editEmployee(e);
		return ResponseEntity.status(HttpStatus.OK).build();//.body("Employee with id "+r+" has been edited");
		
	}
	
	@DeleteMapping("/{empid}")
	public ResponseEntity<Object> deleteEmployeeById(@PathVariable int empid) {
		int r = service.deleteEmployeeById(empid);
		return ResponseEntity.status(HttpStatus.OK).build();//.body("Deleted Employee id "+r);
		
	}
	
	@GetMapping("/getbyjob/{job}")
	public ResponseEntity<List<Employee>> getEmployeesByJob(@PathVariable String job){
		List<Employee> lst = service.getEmployeeByJob(job);
		return ResponseEntity.status(HttpStatus.OK).body(lst);
	}
	
	
}