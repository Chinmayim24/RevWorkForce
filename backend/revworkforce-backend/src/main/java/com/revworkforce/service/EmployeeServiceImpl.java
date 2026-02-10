package com.revworkforce.service;

import java.util.List;

import com.revworkforce.dao.EmployeeDao;
import com.revworkforce.dao.EmployeeDaoImpl;
import com.revworkforce.model.Employee;

public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeDao employeeDao = new EmployeeDaoImpl();

    @Override
    public boolean addEmployee(Employee employee) {

        if (employee.getEmpName() == null || employee.getEmpEmail() == null) {
            return false;
        }

        // 🔥 FINAL FIX: HR should never have manager
        if ("HR".equalsIgnoreCase(employee.getRole())) {
            employee.setManagerId(null);
        }

        int result = employeeDao.addEmployee(employee);
        return result > 0;
    }

    @Override
    public Employee getEmployeeById(int empId) {
        return employeeDao.getEmployeeById(empId);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeDao.getAllEmployees();
    }
}
