package com.sunnysharma.appdost.services;

import com.sunnysharma.appdost.model.Employee;

import java.util.List;

public interface EmployeeService {

    Employee addEmployee(Employee employee);
    Employee updateEmployee(Long id , Employee employee);
    void deleteEmployee(Long id);
    Employee getEmployeeById(Long id);
    List<Employee> getAllEmployee();
    List<Employee> getByDepartment(String department);
}
