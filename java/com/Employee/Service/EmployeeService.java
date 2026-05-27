package com.Employee.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Employee.Dao.EmployeeDao;
import com.Employee.Entity.EmployeeEntity;
@Service
public class EmployeeService {

	@Autowired
	EmployeeDao ed;
	
	public String postEmpDetails(EmployeeEntity e) {
		// TODO Auto-generated method stub
		return ed.postEmpDetails(e);
	}

	public String postAll(List<EmployeeEntity> e) {
		// TODO Auto-generated method stub
		return ed.postAll(e);
	}

	public List<EmployeeEntity> getAllEmp() {
		// TODO Auto-generated method stub
		return ed.getAll();
	}

	public EmployeeEntity getEmpById(Long id) {
		// TODO Auto-generated method stub
		return ed.getEmpById(id);
	}

	public String updateAllById(EmployeeEntity a,Long id) {
		// TODO Auto-generated method stub
		return ed.updateAllById(a,id);
	}

	public String deleteAllById(Long id) {
		return ed.deleteAllById(id);
	}

}
