package com.Employee.Service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Employee.Dao.AttendanceDao;
import com.Employee.Entity.AttendanceEntity;
import com.Employee.Entity.EmployeeEntity;
import com.Employee.Repository.AttendanceRepository;
import com.Employee.Repository.EmployeeRepository;
import com.ExceptionHandling.AttendanceAlreadyExistsException;

@Service
public class AttendanceService {

	@Autowired
	AttendanceDao ad;
	
	@Autowired
	AttendanceRepository ar;
	
	@Autowired
	EmployeeRepository er;

	public String checkInDetails(long id)throws AttendanceAlreadyExistsException {
		EmployeeEntity emp = er.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
		AttendanceEntity existing=ar.findByEmployeeAndDate(emp, LocalDate.now());
		if((existing!=null)) {
			throw new AttendanceAlreadyExistsException("Employee Already Checked In");
		}
		else {
		return ad.checkInDetails(emp);
		}
	}

	public String checkOutDetails(long id) {
		return ad.checkOutDetails(id);
	}

	public List<AttendanceEntity> getAll() {
		return ad.getAll();
	}

}
