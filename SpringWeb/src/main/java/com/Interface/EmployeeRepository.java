package com.Interface;

import org.springframework.data.jpa.repository.JpaRepository;

import com.SpringWeb.*;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}