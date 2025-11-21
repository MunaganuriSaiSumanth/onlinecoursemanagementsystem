package com.project.OnlineCourseManagementSystem.repositors;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.project.OnlineCourseManagementSystem.models.CourseDetails;


@Repository
public interface CourseRepository extends JpaRepository<CourseDetails,Long> {
	
	Optional<CourseDetails> findByCourseName(String name);

	void save(Optional<CourseDetails> cd);

	void deleteByCourseName(String name);
	
}
