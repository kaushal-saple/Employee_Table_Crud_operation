package com.kaushal.employee_crud.repository;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.kaushal.employee_crud.model.Employee;

import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeRepositoryImpl implements EmployeeRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public int save(Employee employee) {
        String sql = "INSERT INTO employees (employeeNumber, lastName, firstName, extension, email, officeCode, reportsTo, jobTitle) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        return jdbcTemplate.update(sql,
                employee.getEmployeeNumber(),
                employee.getLastName(),
                employee.getFirstName(),
                employee.getExtension(),
                employee.getEmail(),
                employee.getOfficeCode(),
                employee.getReportsTo(),
                employee.getJobTitle());
    }

    @Override
    public int update(Employee employee) {
        String sql = "UPDATE employees SET lastName=?, firstName=?, extension=?, email=?, officeCode=?, reportsTo=?, jobTitle=? WHERE employeeNumber=?";
        return jdbcTemplate.update(sql,
                employee.getLastName(),
                employee.getFirstName(),
                employee.getExtension(),
                employee.getEmail(),
                employee.getOfficeCode(),
                employee.getReportsTo(),
                employee.getJobTitle(),
                employee.getEmployeeNumber());
    }

    @Override
    public int deleteById(int id) {
        String sql = "DELETE FROM employees WHERE employeeNumber=?";
        return jdbcTemplate.update(sql, id);
    }

    @Override
    public List<Employee> findAll() {
        String sql = "SELECT * FROM employees";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Employee.class));
    }

    @Override
    public Optional<Employee> findById(int id) {
        String sql = "SELECT * FROM employees WHERE employeeNumber=?";
        List<Employee> employees = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Employee.class), id);
        return employees.stream().findFirst();
    }
}
