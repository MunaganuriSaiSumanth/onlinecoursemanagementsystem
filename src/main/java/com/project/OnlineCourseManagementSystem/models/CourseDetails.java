package com.project.OnlineCourseManagementSystem.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "course_Details")
@JsonIdentityInfo(
	    generator = ObjectIdGenerators.PropertyGenerator.class,
	    property = "courseId"
	)
public class CourseDetails {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long courseId;
	private String courseName;
	private String courseDiscription;
	private double coursePrice;
	
	@ManyToOne
	@JoinColumn(name = "instroctor_id")
	private InstroctorDetails instroctor;
	
	
	@ManyToMany(mappedBy = "studentCourses")
	private List<StudentDetails> students;
	
	
	
	public long getCourseId() {
		return courseId;
	}
	public void setCourseId(long courseId) {
		this.courseId = courseId;
	}
	public String getCourseName() {
		return courseName;
	}
	public InstroctorDetails getInstroctor() {
		return instroctor;
	}
	public void setInstroctor(InstroctorDetails instroctor) {
		this.instroctor = instroctor;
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
	public List<StudentDetails> getStudents() {
		return students;
	}
	public void setStudents(List<StudentDetails> students) {
		this.students = students;
	}
	
	
	

}
