package com.mongo.crudOperation.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mongo.crudOperation.model.User;
import com.mongo.crudOperation.repository.UserRepository;
import com.mongo.crudOperation.service.UserService;

@RestController
@RequestMapping("api/users")
public class UserController {

    private final UserRepository userRepository;
	
	private final  UserService userService;

	public UserController(UserService userService, UserRepository userRepository) {
		super();
		this.userService = userService;
		this.userRepository = userRepository;
	}
	
	@GetMapping("/userDetails")
	public List<User> getUser(){
		return userService.getAlluser();
	}
	
	@PostMapping
	public User save(@RequestBody User user) {
		return userService.saveUser(user);
	}
	
	@PutMapping("/{id}")
	public User update(@PathVariable String id, @RequestBody User user) {
		return userService.updateUser(id,user);
	}
	
	
	
}
