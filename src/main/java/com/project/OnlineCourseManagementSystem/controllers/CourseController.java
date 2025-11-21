package com.project.OnlineCourseManagementSystem.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.OnlineCourseManagementSystem.DTOS.CourseDTO;
import com.project.OnlineCourseManagementSystem.exceptions.CourseNotFoundException;
import com.project.OnlineCourseManagementSystem.services.CourseService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("course")
public class CourseController {
	
	@Autowired
	private CourseService cs;
	
	@GetMapping("getAllCourses")
	public ResponseEntity<List<CourseDTO>> getAllCourses() {
		List<CourseDTO> allCourses = cs.getAllCourseDTOs();
		return ResponseEntity.ok(allCourses);
	}

	@PostMapping("/addCourse")
	public ResponseEntity<String> addCourse(@RequestBody CourseDTO course) {
		String message = cs.addCourseDetails(course);
		return new ResponseEntity<>(message,HttpStatus.CREATED);
	}

	@GetMapping("/getById/{name}")
	public ResponseEntity<?> getById(@PathVariable String name) {
		try {
			return ResponseEntity.ok(cs.getByName(name));
		} catch (CourseNotFoundException e) {
			
			return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
		}
	}
	
	@PutMapping("/updateByCourseName")
	public ResponseEntity<String> updateDetails(@RequestBody CourseDTO courseDetails){
		
		try {
			String message = cs.updateDetails(courseDetails);
			return ResponseEntity.ok(message);
		} catch (CourseNotFoundException e) {
			return new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
		}
	}
	
	@DeleteMapping("/deleteByCourseName/{name}")
	public ResponseEntity<String> deleteCourse(@PathVariable String name){
		try {
		String message =cs.deleteCourse(name);
		return new ResponseEntity<>(message,HttpStatus.OK);
		}catch(CourseNotFoundException e) {
			return new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
		}
	}
	
	
	
}
