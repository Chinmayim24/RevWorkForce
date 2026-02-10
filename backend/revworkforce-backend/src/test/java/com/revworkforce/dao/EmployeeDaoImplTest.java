package com.revworkforce.dao;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.revworkforce.model.Employee;

public class EmployeeDaoImplTest {

    private EmployeeDao dao = new EmployeeDaoImpl();

   
  

    @Test
    void testGetAllEmployees() {
    	List<Employee> list = dao.getAllEmployees();
        assertNotNull(list);
    }
}
