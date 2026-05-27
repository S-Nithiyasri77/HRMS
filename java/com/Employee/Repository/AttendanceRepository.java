package com.Employee.Repository;

import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Employee.Entity.AttendanceEntity;
import com.Employee.Entity.EmployeeEntity;

public interface AttendanceRepository extends JpaRepository<AttendanceEntity, Long> {
	
	AttendanceEntity findByEmployeeAndDate(EmployeeEntity emp, LocalDate date);
}
