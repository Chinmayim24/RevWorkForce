package com.revworkforce.dao;

import java.util.List;
import com.revworkforce.model.Employee;

public interface EmployeeDao {

    int addEmployee(Employee employee);

    Employee getEmployeeById(int empId);

    List<Employee> getAllEmployees();
}
