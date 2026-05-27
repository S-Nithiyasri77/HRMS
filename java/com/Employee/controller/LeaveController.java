package com.Employee.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.Employee.Entity.LeaveEntity;
import com.Employee.Service.LeaveService;

@Repository
@RequestMapping("/api/leave")
public class LeaveController {
	@Autowired
	LeaveService ls;
	
	@PostMapping("/apply/{id}")
	public String applyLeave(@RequestBody LeaveEntity l,@PathVariable Long id) {
		return ls.applyLeave(l,id);
	}

}
