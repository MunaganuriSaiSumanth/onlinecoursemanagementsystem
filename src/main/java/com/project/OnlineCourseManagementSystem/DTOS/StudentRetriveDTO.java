package com.project.OnlineCourseManagementSystem.DTOS;

import java.util.List;

import com.project.OnlineCourseManagementSystem.models.CourseDetails;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;

public class StudentRetriveDTO {

	private long studentId;
	private String studentName;
	private String studentEmail;
	private List<CourseStudentRetrivalDTO> studentCourses;
	
	
	public long getStudentId() {
		return studentId;
	}
	public void setStudentId(long studentId) {
		this.studentId = studentId;
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public String getStudentEmail() {
		return studentEmail;
	}
	public void setStudentEmail(String studentEmail) {
		this.studentEmail = studentEmail;
	}
	public List<CourseStudentRetrivalDTO> getStudentCourses() {
		return studentCourses;
	}
	public void setStudentCourses(List<CourseStudentRetrivalDTO> studentCourses) {
		this.studentCourses = studentCourses;
	}
	
	
}
