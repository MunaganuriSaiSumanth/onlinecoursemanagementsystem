package com.project.OnlineCourseManagementSystem.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.OnlineCourseManagementSystem.DTOS.CourseDTO;
import com.project.OnlineCourseManagementSystem.DTOS.CourseStudentRetrivalDTO;
import com.project.OnlineCourseManagementSystem.DTOS.InstroctorDTO;
import com.project.OnlineCourseManagementSystem.DTOS.StudentAddDTO;
import com.project.OnlineCourseManagementSystem.DTOS.StudentRetriveDTO;
import com.project.OnlineCourseManagementSystem.models.CourseDetails;
import com.project.OnlineCourseManagementSystem.models.InstroctorDetails;
import com.project.OnlineCourseManagementSystem.models.StudentDetails;
import com.project.OnlineCourseManagementSystem.repositors.CourseRepository;
import com.project.OnlineCourseManagementSystem.repositors.StudentRepository;

import jakarta.transaction.Transactional;

@Service
public class StudentService {

	@Autowired
	private StudentRepository sr;
	
	@Autowired
	private CourseRepository cr;
	
	
	public List<StudentRetriveDTO> getAllStudents() {
		
		List<StudentRetriveDTO> list = new ArrayList<>();
		
		List<StudentDetails> details =  sr.findAll();
		
		
		for(StudentDetails s : details) {
			StudentRetriveDTO student = new StudentRetriveDTO();
			student.setStudentId(s.getStudentId());
			student.setStudentName(s.getStudentName());
			student.setStudentEmail(s.getStudentEmail());
			
			List<CourseStudentRetrivalDTO> enrolledCourses = new ArrayList<>(); 
			List<CourseDetails> course = s.getStudentCourses();
			for(CourseDetails c : course) {
				CourseStudentRetrivalDTO courseofStudent = new CourseStudentRetrivalDTO();
				courseofStudent.setCourseId(c.getCourseId());
				courseofStudent.setCourseName(c.getCourseName());
				courseofStudent.setCoursePrice(c.getCoursePrice());
				courseofStudent.setCourseDiscription(c.getCourseDiscription());
				enrolledCourses.add(courseofStudent);
			}
			
			student.setStudentCourses(enrolledCourses);
			list.add(student);
		}
		
		return list;
	}

	
	//add student details
	@Transactional
	public String addStudents(StudentAddDTO studentDetails) {
		
		StudentDetails st = new StudentDetails();
		st.setStudentName(studentDetails.getStudentName());
		st.setStudentEmail(studentDetails.getStudentEmail());
		
		 List<CourseDetails> actualCourses = new ArrayList<>();
		    for (CourseDetails courseId : studentDetails.getStudentCourses()) {
		        CourseDetails course = cr.findById(courseId.getCourseId())
		            .orElseThrow(() -> new RuntimeException("Course not found with ID: " + courseId));
		        actualCourses.add(course);
		    }

		st.setStudentCourses(actualCourses);
		sr.save(st);
		return "Student Added Successfully";
	}

	

	//get student by name
	public StudentRetriveDTO getByStudentName(String name) {
		Optional<StudentDetails> student = sr.findByStudentName(name);
		if(student.isPresent()) {
			StudentRetriveDTO s = new StudentRetriveDTO();
			s.setStudentId(student.get().getStudentId());
			s.setStudentName(student.get().getStudentName());
			s.setStudentEmail(student.get().getStudentEmail());
			
			List<CourseStudentRetrivalDTO> enrolledCourses = new ArrayList<>(); 
			List<CourseDetails> course = student.get().getStudentCourses();
			for(CourseDetails c : course) {
				CourseStudentRetrivalDTO courseofStudent = new CourseStudentRetrivalDTO();
				courseofStudent.setCourseName(c.getCourseName());
				courseofStudent.setCoursePrice(c.getCoursePrice());
				courseofStudent.setCourseDiscription(c.getCourseDiscription());
				enrolledCourses.add(courseofStudent);
			}
			s.setStudentCourses(enrolledCourses);
			return s;
			
		}
		else {
			throw new RuntimeException("Student Not Found");
		}
	}

	
	
	//update student details by name;
	public String updateDetails(StudentAddDTO student) {
		
		Optional<StudentDetails> details = sr.findByStudentName(student.getStudentName());
		if(details.isPresent()) {
			details.get().setStudentName(student.getStudentName());
			details.get().setStudentEmail(student.getStudentEmail());
			details.get().setStudentCourses(student.getStudentCourses());
			sr.save(details.get());
			
		}else {
			throw new RuntimeException("student not found");
		}
		
		
		return "updated successfully";
	}

	
	
	//delete student
	public String deleteByName(String name) {
		Optional<StudentDetails> student = sr.findByStudentName(name);
		sr.delete(student.get());
		return "Student Deleted Successfully";
	}
	
	

	
	

	
}
