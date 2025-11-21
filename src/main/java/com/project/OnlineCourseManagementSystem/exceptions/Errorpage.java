package com.project.OnlineCourseManagementSystem.exceptions;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Errorpage {

	private HttpStatus statusCode;
	private String message;
	

}
