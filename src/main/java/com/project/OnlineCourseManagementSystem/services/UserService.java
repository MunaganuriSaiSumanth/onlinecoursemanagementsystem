package com.project.OnlineCourseManagementSystem.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.project.OnlineCourseManagementSystem.models.User;
import com.project.OnlineCourseManagementSystem.repositors.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private UserRepository repo;
	
	private PasswordEncoder paEncoder = new BCryptPasswordEncoder();
	
	public String userRegister(User user) {
		
		User u = User.builder().userName(user.getUsername()).password(paEncoder.encode(user.getPassword())).build(); 
		
		repo.save(u);
		
		return "User Registerd Successfully";
	}

}
