package com.example.StudentManagement.b.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.StudentManagement.b.model.Users;

public interface UsersRepository extends JpaRepository<Users, Long> {
	
	boolean existsByUsername(String username);

}
