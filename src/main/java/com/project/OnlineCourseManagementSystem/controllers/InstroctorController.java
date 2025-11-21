package com.project.OnlineCourseManagementSystem.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.project.OnlineCourseManagementSystem.DTOS.InstroctorDTO;
import com.project.OnlineCourseManagementSystem.services.InstroctorService;


@RestController
@RequestMapping("/instroctor")
public class InstroctorController {
	
	@Autowired
	InstroctorService is ;
	
	@GetMapping("/getAllInsroctors")
	public ResponseEntity<List<InstroctorDTO>> getAllInstroctors(){
		List<InstroctorDTO> allInstroctors = is.getAllInstroctors();
		return new ResponseEntity<>(allInstroctors,HttpStatus.OK);
		
	}
	
	@GetMapping("/getByName/{name}")
	public ResponseEntity<InstroctorDTO> getByName(@PathVariable String name){
		InstroctorDTO instroctor = is.getByName(name);
		return new ResponseEntity<>(instroctor,HttpStatus.OK);
	}
	
	@PutMapping("/updateByInstroctor")
	public ResponseEntity<String> updateByName(@RequestBody InstroctorDTO instroctor){
		String message = is.updateByInstroctorName(instroctor);
		return new ResponseEntity<>(message,HttpStatus.OK);
	}
	
	@DeleteMapping("/deleteInstroctorByName/{name}")
	public ResponseEntity<String> deleteByName(@PathVariable String name){
		String message = is.deleteByName(name);
		return new ResponseEntity<>(message,HttpStatus.OK);
	}
	
	
	@PostMapping("/addInstroctor")
	public ResponseEntity<String> addInstroctor(@RequestBody InstroctorDTO instroctor){
		String message = is.addInstroctor(instroctor);
		return new ResponseEntity<>(message,HttpStatus.OK);
	}
}
