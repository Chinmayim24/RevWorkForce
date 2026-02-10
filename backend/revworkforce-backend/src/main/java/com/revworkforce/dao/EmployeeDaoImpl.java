package com.revworkforce.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import com.revworkforce.model.Employee;
import com.revworkforce.util.DBConnection;

public class EmployeeDaoImpl implements EmployeeDao {

    private static final String INSERT_EMP =
        "INSERT INTO EMPLOYEE " +
        "(EMP_ID, EMP_NAME, EMP_EMAIL, EMP_PASSWORD, ROLE, MANAGER_ID) " +
        "VALUES (emp_seq.NEXTVAL, ?, ?, ?, ?, ?)";

    private static final String SELECT_BY_ID =
        "SELECT * FROM EMPLOYEE WHERE EMP_ID = ?";

    private static final String SELECT_ALL =
        "SELECT * FROM EMPLOYEE";

    @Override
    public int addEmployee(Employee emp) {
        int rows = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_EMP)) {

            ps.setString(1, emp.getEmpName());
            ps.setString(2, emp.getEmpEmail());
            ps.setString(3, emp.getEmpPassword());
            ps.setString(4, emp.getRole());

            if (emp.getManagerId() != null) {
                ps.setInt(5, emp.getManagerId());
            } else {
                ps.setNull(5, Types.INTEGER);
            }

            rows = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return rows;
    }

    @Override
    public Employee getEmployeeById(int empId) {
        Employee emp = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_BY_ID)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Integer managerId = rs.getInt("MANAGER_ID");
                if (rs.wasNull()) {
                    managerId = null;
                }

                emp = new Employee(
                        rs.getInt("EMP_ID"),
                        rs.getString("EMP_NAME"),
                        rs.getString("EMP_EMAIL"),
                        rs.getString("EMP_PASSWORD"),
                        rs.getString("ROLE"),
                        managerId,
                        rs.getDate("CREATED_AT")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return emp;
    }

    @Override
    public List<Employee> getAllEmployees() {
        List<Employee> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Integer managerId = rs.getInt("MANAGER_ID");
                if (rs.wasNull()) {
                    managerId = null;
                }

                Employee emp = new Employee(
                        rs.getInt("EMP_ID"),
                        rs.getString("EMP_NAME"),
                        rs.getString("EMP_EMAIL"),
                        rs.getString("EMP_PASSWORD"),
                        rs.getString("ROLE"),
                        managerId,
                        rs.getDate("CREATED_AT")
                );
                list.add(emp);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
