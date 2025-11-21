package com.project.OnlineCourseManagementSystem.controllers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.project.OnlineCourseManagementSystem.models.User;
import com.project.OnlineCourseManagementSystem.repositors.UserRepository;
import com.project.OnlineCourseManagementSystem.services.JwtService;
import com.project.OnlineCourseManagementSystem.services.UserService;


@RestController
@RequestMapping("/OnlineCourseManagementSystem")
public class UserController {
	
	@Autowired
	private UserService service;
	
	@Autowired
	private UserRepository repo;
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private JwtService jwtService;
	
	@PostMapping("register")
	public ResponseEntity<String> registration(@RequestBody User user) {
		String message = service.userRegister(user);
		return new ResponseEntity<>(message,HttpStatus.OK);
		
		
	}
	
	@PostMapping("login")
	public String login(@RequestBody User user){
		
		Authentication authentication = authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
		
		
		if(authentication.isAuthenticated()) {
			
			return jwtService.generateToken(user.getUsername());
		}
		
		return "token not genarated";
		
	}
}