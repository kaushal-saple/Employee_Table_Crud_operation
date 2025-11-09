package com.kaushal.employee_crud.repository;

//import com.example.demo.model.Employee;
import java.util.List;
import java.util.Optional;

import com.kaushal.employee_crud.model.Employee;

public interface EmployeeRepository {
    int save(Employee employee);
    int update(Employee employee);
    int deleteById(int id);
    List<Employee> findAll();
    Optional<Employee> findById(int id);
}
