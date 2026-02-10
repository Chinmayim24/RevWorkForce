package com.revworkforce.controller;

import java.util.Scanner;

import com.revworkforce.service.LoginService;
import com.revworkforce.service.LoginServiceImpl;

public class LoginController {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LoginService loginService = new LoginServiceImpl();

        System.out.println("===== Welcome to RevWorkForce HR System =====");

        System.out.print("Enter Employee ID: ");
        int empId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        String role = loginService.login(empId, password);

        if (role == null) {
            System.out.println("❌ Invalid credentials. Login failed.");
        } else {
            System.out.println("✅ Login successful");
            System.out.println("Logged in as: " + role);

            // 🔥 REAL ROLE-BASED REDIRECTION
            if (role.equals("ADMIN")) {
                AdminMenu.show();
            } else if (role.equals("MANAGER")) {
                ManagerMenu.show(empId);   // will be implemented next
            } else if (role.equals("EMPLOYEE")) {
                EmployeeMenu.show(empId);  // will be implemented next
            } else {
                System.out.println("❌ Unknown role. Contact admin.");
            }
        }

        System.out.println("Session ended. Thank you for using RevWorkForce 🙏");
        sc.close();
    }
}
