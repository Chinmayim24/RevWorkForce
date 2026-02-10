package com.revworkforce.controller;

import java.util.List;
import java.util.Scanner;

import com.revworkforce.model.Employee;
import com.revworkforce.service.EmployeeService;
import com.revworkforce.service.EmployeeServiceImpl;

public class AdminMenu {

    public static void show() {

        EmployeeService employeeService = new EmployeeServiceImpl();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Update Employee (Basic)");
            System.out.println("3. Assign Manager");
            System.out.println("4. View All Employees");
            System.out.println("0. Logout");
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

                    System.out.print("Enter Role (EMPLOYEE / MANAGER / ADMIN): ");
                    String role = sc.nextLine().toUpperCase();

                    // HR keyword mapping (optional safety)
                    if (role.equals("HR")) {
                        role = "ADMIN";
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
                    System.out.println("⚠️ Update feature: basic placeholder");
                    System.out.println("Can be extended if required");
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    int empId = sc.nextInt();

                    System.out.print("Enter New Manager ID: ");
                    int newMgrId = sc.nextInt();

                    // Simple update using existing logic
                    Employee e = employeeService.getEmployeeById(empId);

                    if (e != null) {
                        e.setManagerId(newMgrId);
                        boolean updated = employeeService.addEmployee(e); // reuse logic

                        if (updated) {
                            System.out.println("✅ Manager assigned successfully");
                        } else {
                            System.out.println("❌ Failed to assign manager");
                        }
                    } else {
                        System.out.println("❌ Employee not found");
                    }
                    break;

                case 4:
                    List<Employee> employees = employeeService.getAllEmployees();
                    employees.forEach(System.out::println);
                    break;

                case 0:
                    System.out.println("Logging out Admin...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 0);
    }
}
