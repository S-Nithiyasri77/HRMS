package com.Employee.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Employee.Dao.DepartmentDao;
import com.Employee.Entity.DepartmentEntity;
@Service
public class DepartmentService {

	@Autowired
	DepartmentDao dd;
	
	public String postDeptDetails(DepartmentEntity e) {
		return dd.postDeptDetails(e);
	}

	public String postAll(List<DepartmentEntity> e) {
		return dd.postAll(e);
	}

	public List<DepartmentEntity> getAllDept() {
		return dd.getAllDept();
	}

	public DepartmentEntity getDeptById(Long id) {
		return dd.getDeptById(id);
	}

	public String deleteAllById(Long id) {
		return dd.deleteAllById(id);
	}

	public String updateAllById(DepartmentEntity a, Long id) {
		return dd.updateAllById(a,id);
	}

}
