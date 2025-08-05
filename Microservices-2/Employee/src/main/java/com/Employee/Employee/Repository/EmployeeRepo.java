package com.Employee.Employee.Repository;

import com.Employee.Employee.Entity.Employees;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepo extends JpaRepository<Employees,Long> {
    Employees findByid(Long id);
}
