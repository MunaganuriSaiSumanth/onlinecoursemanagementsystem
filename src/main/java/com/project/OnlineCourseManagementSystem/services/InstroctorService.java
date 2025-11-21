package com.project.OnlineCourseManagementSystem.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.OnlineCourseManagementSystem.DTOS.InstroctorDTO;
import com.project.OnlineCourseManagementSystem.models.CourseDetails;
import com.project.OnlineCourseManagementSystem.models.InstroctorDetails;
import com.project.OnlineCourseManagementSystem.repositors.CourseRepository;
import com.project.OnlineCourseManagementSystem.repositors.InstroctorRepository;

import jakarta.transaction.Transactional;

@Service
public class InstroctorService {
	
	@Autowired
	InstroctorRepository ir;
	
	@Autowired
	CourseRepository cr;

	public List<InstroctorDTO> getAllInstroctors() {
		List<InstroctorDTO> list = new ArrayList<InstroctorDTO>();
		List<InstroctorDetails> instroctors = ir.findAll();
		for(InstroctorDetails i : instroctors) {
			InstroctorDTO id = new InstroctorDTO();
			id.setInstroctorId(i.getInstroctorId());
			id.setInstroctorName(i.getInstroctorName());
			id.setInstroctorEmail(i.getInstroctorEmail());
			id.setCourseLists(i.getInstroctorCourses().stream().map(CourseDetails::getCourseId).collect(Collectors.toList()));
			list.add(id);
		}
		
		
		return list;
	}

	
	
	public InstroctorDTO getByName(String name) {
		Optional<InstroctorDetails> instroctor = ir.findByInstroctorName(name);
		InstroctorDTO id = new InstroctorDTO();
		id.setInstroctorId(instroctor.get().getInstroctorId());
		id.setInstroctorName(instroctor.get().getInstroctorName());
		id.setInstroctorEmail(instroctor.get().getInstroctorEmail());
		id.setCourseLists(instroctor.get().getInstroctorCourses().stream().map(CourseDetails::getCourseId).collect(Collectors.toList()));
		return id;
	}



	public String updateByInstroctorName(InstroctorDTO instroctor) {
		Optional<InstroctorDetails> id = ir.findByInstroctorName(instroctor.getInstroctorName());
		id.get().setInstroctorName(instroctor.getInstroctorName());
		id.get().setInstroctorEmail(instroctor.getInstroctorEmail());
		ir.save(id.get());
		return "Updated Instroctor Details Successfully";
	}
	
	

	@Transactional
	public String deleteByName(String name) {
	    Optional<InstroctorDetails> instroctorOpt = ir.findByInstroctorName(name);

	    if (instroctorOpt.isEmpty()) {
	        throw new RuntimeException("Instructor not found with name: " + name);
	    }

	    InstroctorDetails instroctor = instroctorOpt.get();


	    List<CourseDetails> courses = instroctor.getInstroctorCourses();
	    for (CourseDetails course : courses) {
	        cr.delete(course);
	    }

	    // Now delete the instructor
	    ir.delete(instroctor);
	    return "Deleted Instructor and their courses successfully";
	}



	public String addInstroctor(InstroctorDTO instroctor) {
		InstroctorDetails id = new InstroctorDetails();
		
		String name  = instroctor.getInstroctorName();
		if(ir.findByInstroctorName(name).isPresent()) {
			return "Instroctor is already present";
		}else {
			id.setInstroctorName(instroctor.getInstroctorName());
			id.setInstroctorEmail(instroctor.getInstroctorEmail());
			ir.save(id);
			return "Instroctor added successfully";
		}
		
	}


}
