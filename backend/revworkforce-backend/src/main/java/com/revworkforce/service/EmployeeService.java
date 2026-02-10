package com.revworkforce.service;

import java.util.List;
import com.revworkforce.model.Employee;

public interface EmployeeService {

    boolean addEmployee(Employee employee);

    Employee getEmployeeById(int empId);

    List<Employee> getAllEmployees();
}
