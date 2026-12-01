package com.learn.Sphere.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.Sphere.entity.Users;

public interface UserRepository extends JpaRepository<Users, Integer> {
       boolean existsByEmail(String email);

	  Users getByEmail(String email);
	  
	  
}
