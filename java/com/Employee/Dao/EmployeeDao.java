package com.Employee.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Employee.Entity.EmployeeEntity;
import com.Employee.Repository.EmployeeRepository;

@Repository
public class EmployeeDao {

	@Autowired
	EmployeeRepository er;
	
	public String postEmpDetails(EmployeeEntity e) {
		er.save(e);
		return "Saved Successfully";
	}

	public String postAll(List<EmployeeEntity> e) {

		er.saveAll(e);
		return "Saved Successfully";
	}

	public List<EmployeeEntity> getAll() {
		// TODO Auto-generated method stub
		return er.findAll();
	}

	public EmployeeEntity getEmpById(Long id) {
		// TODO Auto-generated method stub
		return er.findById(id).orElse(null);
	}

	public String updateAllById(EmployeeEntity a,Long id) {
		EmployeeEntity x= er.findById(id).get();
		x.setAge(a.getAge());
		x.setEmail(a.getEmail());
		x.setGender(a.getGender());
		x.setLocation(a.getLocation());
		x.setName(a.getName());
		x.setSalary(a.getSalary());
		er.save(x);
		return "Updated Sucessfully";
	}

	public String deleteAllById(Long id) {
		er.deleteById(id);
		return "Deleted Sucessfully";
	}

}
