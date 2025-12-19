package com.mongo.crudOperation.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mongo.crudOperation.model.User;
import com.mongo.crudOperation.repository.UserRepository;

@Service
public class UserService {
	
	private final UserRepository repository;
	
	

	public UserService(UserRepository repository) {
		super();
		this.repository = repository;
	}



	public List<User> getAlluser() {
		List<User> users = repository.findAll();
		return users;
	}



	public User saveUser(User user) {
		return repository.save(user);
	}



	public User updateUser(String id, User user) {
		User user1 = repository.findById(id).get();
		user1.setName(user.getName());
		user1.setAge(user.getAge());
		user1.setEmail(user.getEmail());
		return repository.save(user1);
	}

}
