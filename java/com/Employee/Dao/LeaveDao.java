package com.Employee.Dao;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Employee.Entity.EmployeeEntity;
import com.Employee.Entity.LeaveEntity;
import com.Employee.Entity.LeaveStatus;
import com.Employee.Repository.EmployeeRepository;
import com.Employee.Repository.LeaveRepository;
@Repository
public class LeaveDao {

	@Autowired
	LeaveRepository lr;
	@Autowired
	EmployeeRepository er;
	
	public String applyLeave(LeaveEntity l, Long id) {
		EmployeeEntity emp=er.findById(id).orElseThrow(()->new RuntimeException("Employee Not Found"));
		LeaveEntity leave=new LeaveEntity();
		leave.setAppliedDate(LocalDate.now());
		leave.setEmployee(emp);
		leave.setFromDate(l.getFromDate());
		leave.setLeaveStatus(LeaveStatus.PENDING);
		leave.setToDate(l.getToDate());
		leave.setLeaveType(l.getLeaveType());
		leave.setReason(l.getReason());
		leave.setTotalDays((int) ChronoUnit.DAYS.between(l.getFromDate(),l.getToDate())+1);
		lr.save(leave);
		return "Leave Applied Successfully";
	}

}
