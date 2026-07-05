package com.example.StudentManagement.b.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.StudentManagement.b.model.Users;
import com.example.StudentManagement.b.repository.UsersRepository;

@Configuration
public class DataIntializer {
	
	
	
	@Bean
	CommandLineRunner loadSampleData(UsersRepository usersRepository, 
			PasswordEncoder passwordEncoder) {
		
		return args -> {
			if(!usersRepository.existsByUsername("Admin")) {
			Users users = new Users();
			users.setUsername("Admin");
			users.setPassword(passwordEncoder.encode("admin@123"));
			users.setActive(true);
			usersRepository.save(users);
			}
		};
		
	}

}
