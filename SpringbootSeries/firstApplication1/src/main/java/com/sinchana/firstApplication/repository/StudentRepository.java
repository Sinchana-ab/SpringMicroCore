package com.sinchana.firstApplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sinchana.firstApplication.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer>  {

}
