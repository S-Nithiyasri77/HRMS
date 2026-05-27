package com.Employee.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Employee.Dao.LeaveDao;
import com.Employee.Entity.LeaveEntity;

@Service
public class LeaveService {

	@Autowired
	LeaveDao ld;
	
	public String applyLeave(LeaveEntity l, Long id) {
		return ld.applyLeave(l,id);
	}

}
