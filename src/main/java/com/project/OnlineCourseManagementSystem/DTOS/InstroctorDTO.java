package com.project.OnlineCourseManagementSystem.DTOS;

import java.util.List;

import com.project.OnlineCourseManagementSystem.models.CourseDetails;

import jakarta.persistence.OneToMany;

public class InstroctorDTO {
	
	private long instroctorId;
	private String instroctorName;
	private String instroctorEmail;
	private List<Long> courseLists;
	
	
	
	public long getInstroctorId() {
		return instroctorId;
	}
	public void setInstroctorId(long instroctorId) {
		this.instroctorId = instroctorId;
	}
	public String getInstroctorName() {
		return instroctorName;
	}
	public void setInstroctorName(String instroctorName) {
		this.instroctorName = instroctorName;
	}
	public String getInstroctorEmail() {
		return instroctorEmail;
	}
	public void setInstroctorEmail(String instroctorEmail) {
		this.instroctorEmail = instroctorEmail;
	}
	public List<Long> getCourseLists() {
		return courseLists;
	}
	public void setCourseLists(List<Long> courseLists) {
		this.courseLists = courseLists;
	}
	
	
	

}
