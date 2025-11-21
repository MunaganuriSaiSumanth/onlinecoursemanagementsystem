package com.project.OnlineCourseManagementSystem.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.project.OnlineCourseManagementSystem.DTOS.CourseStudentRetrivalDTO;
import com.project.OnlineCourseManagementSystem.DTOS.StudentAddDTO;
import com.project.OnlineCourseManagementSystem.DTOS.StudentRetriveDTO;
import com.project.OnlineCourseManagementSystem.models.StudentDetails;
import com.project.OnlineCourseManagementSystem.services.StudentService;

@RestController
@RequestMapping("/student")
public class StudentController {
	
	@Autowired
	private StudentService ss;
	
	
	@GetMapping("/getAllStudents")
	public ResponseEntity<List<StudentRetriveDTO>> getAllStudents(){
		return ResponseEntity.ok(ss.getAllStudents());
	}
	
	@PostMapping("/addStudent")
	public ResponseEntity<String> addStudent(@RequestBody StudentAddDTO studentDetails) {
		
		String message = ss.addStudents(studentDetails);
		return new ResponseEntity<>(message,HttpStatus.OK);
	}
	
	@GetMapping("/getByStudentName/{name}")
	public ResponseEntity<StudentRetriveDTO> getByStudentName(@PathVariable String name){
		StudentRetriveDTO student = ss.getByStudentName(name);
		return new ResponseEntity<>(student,HttpStatus.FOUND) ;
		
	}
	
	
	@PutMapping("/updateStudentByName")
	public ResponseEntity<String> updateStudentByName(@RequestBody StudentAddDTO student){
		String message = ss.updateDetails(student);
		return new ResponseEntity<>(message,HttpStatus.OK);
	}
	
	
	@DeleteMapping("/deleteStudentByName/{name}")
	public ResponseEntity<String> deleteStudentByName(@PathVariable String name){
		String message = ss.deleteByName(name);
		return new ResponseEntity<>(message,HttpStatus.OK);
	}
	
}
