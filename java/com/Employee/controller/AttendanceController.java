package com.Employee.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Employee.Entity.AttendanceEntity;
import com.Employee.Service.AttendanceService;
import com.ExceptionHandling.AttendanceAlreadyExistsException;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

	@Autowired
	AttendanceService as;

	@PostMapping("/checkIn/{id}")
	public String checkInDetails(@PathVariable long id) throws AttendanceAlreadyExistsException {
		return as.checkInDetails(id);
	}

	@PutMapping("/checkOut/{id}")
	public String checkOutDetails(@PathVariable long id) {
		return as.checkOutDetails(id);
	}
	
	@GetMapping("/getAll")
	public List<AttendanceEntity> getAll(){
		return as.getAll();
	}
}
