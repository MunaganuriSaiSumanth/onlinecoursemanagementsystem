package com.project.OnlineCourseManagementSystem.DTOS;

import java.util.List;

import com.project.OnlineCourseManagementSystem.models.InstroctorDetails;

public class CourseDTO {
	
	private long courseId;
	private String courseName;
	private String courseDiscription;
	private double coursePrice;
	private InstroctorDTO instroctor;
	
	
	public long getCourseId() {
		return courseId;
	}
	public void setCourseId(long courseId) {
		this.courseId = courseId;
	}
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public String getCourseDiscription() {
		return courseDiscription;
	}
	public void setCourseDiscription(String courseDiscription) {
		this.courseDiscription = courseDiscription;
	}
	public double getCoursePrice() {
		return coursePrice;
	}
	public void setCoursePrice(double coursePrice) {
		this.coursePrice = coursePrice;
	}
	public InstroctorDTO getInstroctor() {
		return instroctor;
	}
	public void setInstroctor(InstroctorDTO instroctor) {
		this.instroctor = instroctor;
	}
	
	
	
}
