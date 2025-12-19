package com.mongo.crudOperation.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.mongo.crudOperation.model.User;

public interface UserRepository extends MongoRepository<User, String>{

}
