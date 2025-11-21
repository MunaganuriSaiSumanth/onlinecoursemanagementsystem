package com.project.OnlineCourseManagementSystem.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "instroctor_details")
@JsonIdentityInfo(
	    generator = ObjectIdGenerators.PropertyGenerator.class,
	    property = "instroctorId"
	)
public class InstroctorDetails {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long instroctorId;
	private String instroctorName;
	private String instroctorEmail;
	
	@OneToMany(mappedBy = "instroctor")
	private List<CourseDetails> instroctorCourses;
	
	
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
	public List<CourseDetails> getInstroctorCourses() {
		return instroctorCourses;
	}
	public void setInstroctorCourses(List<CourseDetails> instroctorCourses) {
		this.instroctorCourses = instroctorCourses;
	}
	
	

}
