package com.Employee.Dao;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Employee.Entity.AttendanceEntity;
import com.Employee.Entity.EmployeeEntity;
import com.Employee.Repository.AttendanceRepository;
import com.Employee.Repository.EmployeeRepository;

@Repository
public class AttendanceDao {

	@Autowired
	AttendanceRepository ar;
	@Autowired
	EmployeeRepository er;

	public String checkInDetails(EmployeeEntity emp) {
		//EmployeeEntity emp = er.findById(emp).orElseThrow(() -> new RuntimeException("Employee not found"));
		AttendanceEntity attend = new AttendanceEntity();
		attend.setCheckInTime(LocalDateTime.now());
		attend.setDate(LocalDate.now());
		attend.setStatus("Present");
		attend.setEmployee(emp);
		ar.save(attend);
		return "Checked In Successfully";
	}

	public String checkOutDetails(long id) {
		AttendanceEntity attend = ar.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
//		AttendanceEntity attend=new AttendanceEntity();
		attend.setCheckOutTime(LocalDateTime.now());
		Duration duration = Duration.between(attend.getCheckInTime(), LocalDateTime.now());
		double hours = duration.toMinutes() / 60.0;
		attend.setWorkingHours(hours);
		ar.save(attend);
		return "Checked Out Successfully";
	}

	public List<AttendanceEntity> getAll() {
		return ar.findAll();
	}

}
