package com.Employee.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Employee.Entity.EmployeeEntity;
import com.Employee.Service.EmployeeService;

@RestController
@RequestMapping("/api/employee")
@CrossOrigin(origins = "http://localhost:4200")
public class EmployeeDetails {
	@Autowired
	EmployeeService es;
	
	@PostMapping("/postEmp")
	public String postEmpDetails (@RequestBody EmployeeEntity e) {
		return es.postEmpDetails(e);
	}
	
	@PostMapping("/postAllEmp")
	public String postAll(@RequestBody List<EmployeeEntity> e) {
		return es.postAll(e);
	}
	
	@GetMapping("/getAll")
	public List<EmployeeEntity> getAllEmp(){
		return es.getAllEmp();
	}
	
	@GetMapping("/getAllById/{id}")
	public EmployeeEntity getEmpById(@PathVariable Long id){
		return es.getEmpById(id);
	}

	@PutMapping("/updateById/{id}")
	public String updateAllById(@RequestBody EmployeeEntity a,@PathVariable Long id) {
		return es.updateAllById(a,id);
	}
	
	@DeleteMapping("/deleteById/{id}")
	public String deleteAllByid(@PathVariable Long id) {
		return es.deleteAllById(id);
	}
}
