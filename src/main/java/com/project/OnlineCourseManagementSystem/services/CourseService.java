package com.project.OnlineCourseManagementSystem.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.OnlineCourseManagementSystem.DTOS.CourseDTO;
import com.project.OnlineCourseManagementSystem.DTOS.InstroctorDTO;
import com.project.OnlineCourseManagementSystem.exceptions.CourseNotFoundException;
import com.project.OnlineCourseManagementSystem.models.CourseDetails;
import com.project.OnlineCourseManagementSystem.models.InstroctorDetails;
import com.project.OnlineCourseManagementSystem.repositors.CourseRepository;
import com.project.OnlineCourseManagementSystem.repositors.InstroctorRepository;
import com.project.OnlineCourseManagementSystem.repositors.StudentRepository;

import jakarta.transaction.Transactional;


@Service
public class CourseService {
	
	@Autowired
	private CourseRepository cr;
	
	@Autowired
	private InstroctorRepository ir;
	
	@Autowired
	private StudentRepository sr;
	
	

	@Transactional
	public String addCourseDetails(CourseDTO course) {
			
		CourseDetails cd = new CourseDetails();
		
		cd.setCourseName(course.getCourseName());
		cd.setCoursePrice(course.getCoursePrice());
		cd.setCourseDiscription(course.getCourseDiscription());
	
		String name = course.getInstroctor().getInstroctorName();
		Optional<InstroctorDetails> instroctor = ir.findByInstroctorName(name);
		if(instroctor.isPresent()) {
			cd.setInstroctor(instroctor.get());
		}else {
			InstroctorDetails id  = new InstroctorDetails();
			id.setInstroctorName(course.getInstroctor().getInstroctorName());
			id.setInstroctorEmail(course.getInstroctor().getInstroctorEmail());
			cd.setInstroctor(id);
			ir.save(id);
		}
		
		cr.save(cd);
		return "Successfully Added The Coures";
	}

	
	
	
	
	public List<CourseDTO> getAllCourseDTOs() {
	    List<CourseDetails> courses = cr.findAll();
	    List<CourseDTO> dtoList = new ArrayList<>();

	    for (CourseDetails course : courses) {
	    	
	        CourseDTO dto = new CourseDTO();
	        dto.setCourseId(course.getCourseId());
	        dto.setCourseName(course.getCourseName());
	        dto.setCourseDiscription(course.getCourseDiscription());
	        dto.setCoursePrice(course.getCoursePrice());

	        // Map instructor to DTO
	        InstroctorDTO instDto = new InstroctorDTO();
	        instDto.setInstroctorId(course.getInstroctor().getInstroctorId());
	        instDto.setInstroctorName(course.getInstroctor().getInstroctorName());
	        instDto.setInstroctorEmail(course.getInstroctor().getInstroctorEmail());
	       
	        
	        // Set just the list of course IDs
	        List<Long> ids = course.getInstroctor().getInstroctorCourses()
	            .stream()
	            .map(CourseDetails::getCourseId)
	            .collect(Collectors.toList());
	        instDto.setCourseLists(ids);

	        dto.setInstroctor(instDto);

	        dtoList.add(dto);
	    }

	    return dtoList;
	}


	
	
	
	public CourseDetails getByName(String name) throws CourseNotFoundException{
		if(cr.findByCourseName(name).isPresent()) {
			return cr.findByCourseName(name).get();
		}
		throw new CourseNotFoundException("Course Not Found");
		
	}

	
	@Transactional
	public String updateDetails(CourseDTO courseDto) throws CourseNotFoundException {

	    // 1. Find the course by name
	    CourseDetails course = cr.findByCourseName(courseDto.getCourseName())
	            .orElseThrow(() -> new CourseNotFoundException("Course not found: "));

	    // 2. Update course fields
	    course.setCourseDiscription(courseDto.getCourseDiscription());
	    course.setCoursePrice(courseDto.getCoursePrice());

	    // 3. Handle instructor update or reuse
	    String instructorName = courseDto.getInstroctor().getInstroctorName();
	    String instructorEmail = courseDto.getInstroctor().getInstroctorEmail();

	    Optional<InstroctorDetails> existingInstroctor = ir.findByInstroctorName(instructorName);

	    if (existingInstroctor.isPresent()) {
	        course.setInstroctor(existingInstroctor.get());
	    } else {
	        InstroctorDetails newInstructor = new InstroctorDetails();
	        newInstructor.setInstroctorName(instructorName);
	        newInstructor.setInstroctorEmail(instructorEmail);
	        
	        ir.save(newInstructor);
	        
	        course.setInstroctor(newInstructor);
	    }

	    // 4. Save updated course
	    cr.save(course);

	    return "Course updated successfully!";
	}


	
	

	@Transactional
	public String deleteCourse(String name) throws CourseNotFoundException {
		CourseDetails course = cr.findByCourseName(name).orElseThrow(()->new CourseNotFoundException("Course not found"));
		
		InstroctorDetails instroctor = course.getInstroctor();
		
		cr.delete(course);
		
		if(ir.findByInstroctorId(instroctor.getInstroctorId()).isEmpty()) {
			ir.delete(instroctor);
		}
		
		
		return "Deleted Successfully";
	}
	
}
