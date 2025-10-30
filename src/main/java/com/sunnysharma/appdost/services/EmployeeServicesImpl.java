package com.sunnysharma.appdost.services;


import com.sunnysharma.appdost.model.Employee;
import com.sunnysharma.appdost.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServicesImpl implements EmployeeService {

    @Autowired
   private EmployeeRepository employeeRepository;

    @Override
    public Employee addEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public Employee updateEmployee(Long id, Employee employee) {
        Employee employee1 =  employeeRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("EMployee not found"));
         employee1.setEmployeeName(employee.getEmployeeName());
         employee1.setRole(employee.getRole());
         employee1.setSalary(employee.getSalary());
         employee1.setDepartment(employee.getDepartment());
        return employeeRepository.save(employee1);
    }

    @Override
    public void deleteEmployee(Long id) {
      employeeRepository.deleteById(id);
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    @Override
    public List<Employee> getAllEmployee() {
        return employeeRepository.findAll();
    }

    @Override
    public List<Employee> getByDepartment(String department) {
        return employeeRepository.findByDepartment(department);
    }
}
