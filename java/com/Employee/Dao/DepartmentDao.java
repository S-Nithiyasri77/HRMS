package com.Employee.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Employee.Entity.DepartmentEntity;
import com.Employee.Repository.DepartmentRepository;
@Repository
public class DepartmentDao {

	@Autowired
	DepartmentRepository dr;
	
	public String postDeptDetails(DepartmentEntity e) {
		dr.save(e);
		return "saved sucessfully";
	}

	public String postAll(List<DepartmentEntity> e) {
		dr.saveAll(e);
		return "saved sucessfully";
	}

	public List<DepartmentEntity> getAllDept() {
		return dr.findAll();
	}

	public DepartmentEntity getDeptById(Long id) {
		return dr.findById(id).orElse(null);
	}

	public String deleteAllById(Long id) {
		dr.deleteById(id);
		return "deleted successfully";
	}

	public String updateAllById(DepartmentEntity a, Long id) {
		DepartmentEntity x=dr.findById(id).get();
		x.setDept_name(a.getDept_name());
		x.setDept_head(a.getDept_head());
		x.setEmployee(a.getEmployee());
		dr.save(x);
		return "updated successfully";
	}

}
