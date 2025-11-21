package com.project.OnlineCourseManagementSystem.repositors;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.OnlineCourseManagementSystem.DTOS.StudentAddDTO;
import com.project.OnlineCourseManagementSystem.DTOS.StudentRetriveDTO;
import com.project.OnlineCourseManagementSystem.models.StudentDetails;

@Repository
public interface StudentRepository extends JpaRepository<StudentDetails,Long> {

	Optional<StudentDetails> findByStudentName(String name);
	

}
