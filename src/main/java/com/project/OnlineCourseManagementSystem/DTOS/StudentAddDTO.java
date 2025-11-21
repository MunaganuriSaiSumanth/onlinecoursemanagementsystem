package com.project.OnlineCourseManagementSystem.DTOS;

import java.util.List;

import com.project.OnlineCourseManagementSystem.models.CourseDetails;

public class StudentAddDTO {
	
	private long studentId;
	private String studentName;
	private String studentEmail;
	private List<CourseDetails> studentCourses;
	
	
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
	public List<CourseDetails> getStudentCourses() {
		return studentCourses;
	}
	public void setStudentCourses(List<CourseDetails> studentCourses) {
		this.studentCourses = studentCourses;
	}
	
	
	
}
