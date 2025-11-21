package com.project.OnlineCourseManagementSystem.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.project.OnlineCourseManagementSystem.models.User;
import com.project.OnlineCourseManagementSystem.repositors.UserRepository;

@Service
public class MyUserDetailsService  implements UserDetailsService{
	
	@Autowired
	private UserRepository repo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		User user =repo.findByUserName(username);
	
		return user;
	}

}
