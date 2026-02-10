package com.revworkforce.model;

import java.sql.Date;

public class Employee {

    private int empId;
    private String empName;
    private String empEmail;
    private String empPassword;
    private String role;
    private Integer managerId;   // Integer to allow NULL
    private Date createdAt;

    // ✅ No-arg constructor
    public Employee() {
    }

    // ✅ Constructor without createdAt (DB handles SYSDATE)
    public Employee(int empId, String empName, String empEmail,
                    String empPassword, String role, Integer managerId) {
        this.empId = empId;
        this.empName = empName;
        this.empEmail = empEmail;
        this.empPassword = empPassword;
        this.role = role;
        this.managerId = managerId;
    }

    // ✅ Full constructor
    public Employee(int empId, String empName, String empEmail,
                    String empPassword, String role,
                    Integer managerId, Date createdAt) {
        this.empId = empId;
        this.empName = empName;
        this.empEmail = empEmail;
        this.empPassword = empPassword;
        this.role = role;
        this.managerId = managerId;
        this.createdAt = createdAt;
    }

    // ✅ Getters and Setters
    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getEmpEmail() {
        return empEmail;
    }

    public void setEmpEmail(String empEmail) {
        this.empEmail = empEmail;
    }

    public String getEmpPassword() {
        return empPassword;
    }

    public void setEmpPassword(String empPassword) {
        this.empPassword = empPassword;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Integer getManagerId() {
        return managerId;
    }

    public void setManagerId(Integer managerId) {
        this.managerId = managerId;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    // ✅ toString for output
    @Override
    public String toString() {
        return "Employee{" +
                "empId=" + empId +
                ", empName='" + empName + '\'' +
                ", empEmail='" + empEmail + '\'' +
                ", role='" + role + '\'' +
                ", managerId=" + managerId +
                ", createdAt=" + createdAt +
                '}';
    }
}
