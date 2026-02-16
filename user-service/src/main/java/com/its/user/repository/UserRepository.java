package com.its.user.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.its.user.entity.User;

public interface UserRepository extends JpaRepository<User,Integer>{
	//check if user exists by email id
	public boolean existsByEmail(String email);

	//find user by email address
	public Optional<User> findByEmail(String email);
	
	//check if user exists by name
	public boolean existsByName(String name);

}
