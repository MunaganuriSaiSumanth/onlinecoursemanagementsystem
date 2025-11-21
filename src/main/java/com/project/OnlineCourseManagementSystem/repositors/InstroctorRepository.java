package com.project.OnlineCourseManagementSystem.repositors;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.OnlineCourseManagementSystem.DTOS.InstroctorDTO;
import com.project.OnlineCourseManagementSystem.models.InstroctorDetails;

@Repository
public interface InstroctorRepository extends JpaRepository<InstroctorDetails,Long>{

	Optional<InstroctorDetails> findByInstroctorName(String instroctorName);
	
	Optional<InstroctorDetails> findByInstroctorId(long id);

	void deleteByInstroctorName(String instroctorName);

	void delete(InstroctorDetails instroctorDetails);
	
}
