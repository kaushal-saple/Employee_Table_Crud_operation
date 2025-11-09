package com.kaushal.employee_crud.service;

import java.util.List;
import java.util.Optional;

import com.kaushal.employee_crud.model.Employee;

public interface EmployeeService {
    Employee createEmployee(Employee employee);
    Employee updateEmployee(Employee employee);
    boolean deleteEmployee(int id);
    List<Employee> getAllEmployees();
    Optional<Employee> getEmployeeById(int id);
}
