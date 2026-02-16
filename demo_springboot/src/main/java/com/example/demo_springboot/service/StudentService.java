package com.example.demo_springboot.service;

import java.util.ArrayList;
import java.util.List;

import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.demo_springboot.entity.Student;

@Service
public class StudentService {
	List<Student> stdList = new ArrayList<>();
	
	public String addStudent(@RequestBody Student student) {
		stdList.add(student);
		return "Student added!";
	}
	
	public List<Student> getStudents(){
		return stdList;
	}
	
	public Student getStudentByRegno(int regno) {
		Optional<Student> s = stdList.stream().filter(e -> e.getRegno()==regno).findFirst();
		Student std = s.get();
		return std;
	}
	
	
	public String deleteStudent(int regno) {
		Optional<Student> s = stdList.stream().filter(e -> e.getRegno()==regno).findFirst();
		Student std = s.get();
		stdList.remove(std);
		return "Deleted student!";
	}
	
}
	

