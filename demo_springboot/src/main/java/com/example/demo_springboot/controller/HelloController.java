package com.example.demo_springboot.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/welcome")
public class HelloController {
	@GetMapping
	public String welcome() {
		return "This is get Method";
	}
	
	@PostMapping
	public String postMethod() {
		return "This is post method";
	}
	
	@PutMapping
	public String putMethod() {
		return "This is put method";
	}
	
	@DeleteMapping
	public String deleteMethod() {
		return "This is delete method";
	}

}
