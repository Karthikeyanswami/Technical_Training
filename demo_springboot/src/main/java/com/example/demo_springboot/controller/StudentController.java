package com.example.demo_springboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo_springboot.entity.Student;
import com.example.demo_springboot.service.StudentService;

@RestController
@RequestMapping("/student")
public class StudentController {
	@Autowired
	StudentService service;
	
	@GetMapping
	public List<Student> getStudents() {
		List<Student> lst = service.getStudents();
		return lst;
	}
	
	@PostMapping
	public String addStudent(@RequestBody Student student) {
		String str = service.addStudent(student);
		return str;
		
	}
	
	@GetMapping("/byregno/{regno}")
	public Student getStudentByRegno(@PathVariable int regno) {
		Student s = service.getStudentByRegno(regno);
		return s;
	}
	
	@DeleteMapping("/delbyregno/{regno}")
	public String deleteStudent(@PathVariable int regno) {
		String s = service.deleteStudent(regno);
		return s;
	}
	

}
