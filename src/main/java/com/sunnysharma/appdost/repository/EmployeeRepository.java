package com.sunnysharma.appdost.repository;

import com.sunnysharma.appdost.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository  extends JpaRepository<Employee , Long> {

    List<Employee> findByDepartment(String department);
    //   Employee delete(Employee employee);
}
