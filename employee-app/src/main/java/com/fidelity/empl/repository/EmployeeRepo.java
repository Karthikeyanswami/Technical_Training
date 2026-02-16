package com.fidelity.empl.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fidelity.empl.entity.Employee;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee,Integer>{
	
	List<Employee> findByJob(String job);

}
