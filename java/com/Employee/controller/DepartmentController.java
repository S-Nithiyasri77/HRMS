package com.Employee.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Employee.Entity.DepartmentEntity;
import com.Employee.Service.DepartmentService;

@RestController
@RequestMapping("/api/dept")
public class DepartmentController {
	@Autowired
	DepartmentService ds;
	
	@PostMapping("/postDept")
	public String postDeptDetails (@RequestBody DepartmentEntity e) {
		return ds.postDeptDetails(e);
	}
	
	@PostMapping("/postAllDept")
	public String postAll(@RequestBody List<DepartmentEntity> e) {
		return ds.postAll(e);
	}
	
	@GetMapping("/getAll")
	public List<DepartmentEntity> getAllDept(){
		return ds.getAllDept();
	}
	
	@GetMapping("/getAllById/{id}")
	public DepartmentEntity getDeptById(@PathVariable Long id){
		return ds.getDeptById(id);
	}

	@PutMapping("/updateById/{id}")
	public String updateAllById(@RequestBody DepartmentEntity a,@PathVariable Long id) {
		return ds.updateAllById(a,id);
	}
	
	@DeleteMapping("/deleteById/{id}")
	public String deleteAllByid(@PathVariable Long id) {
		return ds.deleteAllById(id);
	}

}
