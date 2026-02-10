package com.revworkforce.controller;

import java.util.List;
import java.util.Scanner;

import com.revworkforce.model.Employee;
import com.revworkforce.service.EmployeeService;
import com.revworkforce.service.EmployeeServiceImpl;

public class RevWorkforceApp {

    public static void main(String[] args) {

        EmployeeService employeeService = new EmployeeServiceImpl();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== RevWorkForce HRM System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employee by ID");
            System.out.println("3. View All Employees");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String password = sc.nextLine();

                    // 🔥 ROLE FIX (DB allows only EMPLOYEE, MANAGER, ADMIN)
                    System.out.print("Enter Role (EMPLOYEE / MANAGER / ADMIN): ");
                    String role = sc.nextLine().toUpperCase();

                    // Allow HR keyword → map to ADMIN
                    if (role.equals("HR")) {
                        role = "ADMIN";
                    }

                    // Validate role
                    if (!(role.equals("EMPLOYEE") || role.equals("MANAGER") || role.equals("ADMIN"))) {
                        System.out.println("❌ Invalid role! Allowed: EMPLOYEE, MANAGER, ADMIN");
                        break;
                    }

                    System.out.print("Enter Manager ID (0 if none): ");
                    int mgr = sc.nextInt();

                    Integer managerId = (mgr == 0) ? null : mgr;

                    Employee emp = new Employee(id, name, email, password, role, managerId);

                    boolean added = employeeService.addEmployee(emp);

                    if (added) {
                        System.out.println("✅ Employee added successfully");
                    } else {
                        System.out.println("❌ Failed to add employee");
                    }
                    break;

                case 2:
                    System.out.print("Enter Employee ID: ");
                    int searchId = sc.nextInt();

                    Employee found = employeeService.getEmployeeById(searchId);

                    if (found != null) {
                        System.out.println(found);
                    } else {
                        System.out.println("❌ Employee not found");
                    }
                    break;

                case 3:
                    List<Employee> employees = employeeService.getAllEmployees();

                    if (employees.isEmpty()) {
                        System.out.println("No employees found");
                    } else {
                        employees.forEach(System.out::println);
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using RevWorkForce 🙏");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 4);

        sc.close();
    }
}
