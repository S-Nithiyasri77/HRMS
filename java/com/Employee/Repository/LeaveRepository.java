package com.Employee.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Employee.Entity.LeaveEntity;

public interface LeaveRepository extends JpaRepository<LeaveEntity, Long> {

}
