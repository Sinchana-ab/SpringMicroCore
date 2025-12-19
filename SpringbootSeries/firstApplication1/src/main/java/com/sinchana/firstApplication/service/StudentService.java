package com.sinchana.firstApplication.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sinchana.firstApplication.entity.Student;
import com.sinchana.firstApplication.repository.StudentRepository;

@Service
public class StudentService {

	private StudentRepository repository;
	
	
	public StudentService(StudentRepository repository) {
		super();
		this.repository = repository;
	}


	public List<Student> getStudent() {
		List<Student> list = repository.findAll();
		return list;
	}


	public Student add(Student student) {
		return repository.save(student);
	}


	public Student update(Integer id, Student student) {
		Student student2 = repository.findById(id).orElseThrow(()-> new RuntimeException("student not found"));
		student2.setName(student.getName());
		
		return repository.save(student2);
	}


	public void delete(Integer id) {
		repository.deleteById(id);
	}

}
