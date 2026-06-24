package com.prajwal.employeesystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.prajwal.employeesystem.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
