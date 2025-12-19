package com.sinchana.firstApplication.controller;


import com.sinchana.firstApplication.entity.Student;
import com.sinchana.firstApplication.service.StudentService;

import java.security.Provider.Service;
import java.util.List;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;





@RestController
@RequestMapping("/studentCrud")
public class HomeController {
	
	
	private StudentService serivce;
	
	
	public HomeController(StudentService serivce) {
		super();
		this.serivce = serivce;
	}

	@GetMapping
	public String Home() {
		return "hello world";
	}
	
	@GetMapping("/students")
	public List<Student> getStudent() {
		List<Student> student = serivce.getStudent();
		return student;
	}
	
	@PostMapping("/add")
	public 	Student addStudent(@RequestBody Student student) {
		return serivce.add(student);
	}
	
	@PutMapping("/{id}")
	public Student update(@PathVariable Integer id, @RequestBody Student student) {
		return serivce.update(id, student);
	}
	
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Integer id) {
		serivce.delete(id);
	}
}
