package com.example.employee_system;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    // JpaRepository gives us save(), findAll(), findById(), delete(), etc. for free
}