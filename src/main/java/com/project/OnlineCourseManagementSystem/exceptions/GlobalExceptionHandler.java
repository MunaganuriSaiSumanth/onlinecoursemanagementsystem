package com.project.OnlineCourseManagementSystem.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(CourseNotFoundException.class)
	public Errorpage handlerException1(CourseNotFoundException ce) {
		
		return new Errorpage(HttpStatus.NOT_FOUND,ce.getMessage());
		
	}

}
