package com.revworkforce.controller;

import java.util.List;
import java.util.Scanner;

import com.revworkforce.model.LeaveRequest;
import com.revworkforce.service.LeaveService;
import com.revworkforce.service.LeaveServiceImpl;

public class ManagerMenu {

    public static void show(int managerId) {

        Scanner sc = new Scanner(System.in);
        LeaveService leaveService = new LeaveServiceImpl();
        int choice;

        do {
            System.out.println("\n===== MANAGER MENU =====");
            System.out.println("1. View Pending Leave Requests");
            System.out.println("2. Approve Leave");
            System.out.println("3. Reject Leave");
            System.out.println("0. Logout");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // buffer clear

            switch (choice) {

                case 1:
                    List<LeaveRequest> pendingLeaves =
                        leaveService.viewPendingLeaves(managerId);

                    if (pendingLeaves.isEmpty()) {
                        System.out.println("No pending leave requests.");
                    } else {
                        System.out.println("LEAVE_ID | EMP_ID | TYPE | FROM | TO | STATUS");
                        for (LeaveRequest lr : pendingLeaves) {
                            System.out.println(
                                lr.getLeaveId() + " | " +
                                lr.getEmpId() + " | " +
                                lr.getLeaveType() + " | " +
                                lr.getFromDate() + " | " +
                                lr.getToDate() + " | " +
                                lr.getStatus()
                            );
                        }
                    }
                    break;

                case 2:
                    System.out.print("Enter Leave ID to APPROVE: ");
                    int approveId = sc.nextInt();

                    if (leaveService.approveLeave(approveId)) {
                        System.out.println("✅ Leave approved successfully.");
                    } else {
                        System.out.println("❌ Failed to approve leave.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Leave ID to REJECT: ");
                    int rejectId = sc.nextInt();

                    if (leaveService.rejectLeave(rejectId)) {
                        System.out.println("❌ Leave rejected successfully.");
                    } else {
                        System.out.println("❌ Failed to reject leave.");
                    }
                    break;

                case 0:
                    System.out.println("Logging out Manager...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }
}
