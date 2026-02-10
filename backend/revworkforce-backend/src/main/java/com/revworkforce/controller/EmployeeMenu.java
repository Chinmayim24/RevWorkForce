package com.revworkforce.controller;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

import com.revworkforce.model.LeaveRequest;
import com.revworkforce.model.Notification;
import com.revworkforce.service.LeaveService;
import com.revworkforce.service.LeaveServiceImpl;
import com.revworkforce.service.NotificationService;
import com.revworkforce.service.NotificationServiceImpl;

public class EmployeeMenu {

    public static void show(int empId) {

        Scanner sc = new Scanner(System.in);
        LeaveService leaveService = new LeaveServiceImpl();
        NotificationService notificationService = new NotificationServiceImpl();

        int choice;

        do {
            System.out.println("\n===== EMPLOYEE MENU =====");
            System.out.println("1. Apply Leave");
            System.out.println("2. View Leave Status");
            System.out.println("3. View Notifications");
            System.out.println("0. Logout");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                case 1:
                    System.out.print("Leave Type (CASUAL / SICK / PAID): ");
                    String type = sc.nextLine().toUpperCase();

                    System.out.print("From Date (yyyy-mm-dd): ");
                    Date from = Date.valueOf(sc.nextLine());

                    System.out.print("To Date (yyyy-mm-dd): ");
                    Date to = Date.valueOf(sc.nextLine());

                    System.out.print("Reason: ");
                    String reason = sc.nextLine();

                    LeaveRequest leave =
                        new LeaveRequest(empId, type, from, to, reason);

                    if (leaveService.applyLeave(leave)) {
                        System.out.println("✅ Leave applied successfully (Status: PENDING)");
                    } else {
                        System.out.println("❌ Leave application failed");
                    }
                    break;

                case 2:
                    List<LeaveRequest> myLeaves =
                        leaveService.viewMyLeaves(empId);

                    if (myLeaves.isEmpty()) {
                        System.out.println("No leave records found.");
                    } else {
                        System.out.println("LEAVE_ID | TYPE | FROM | TO | STATUS");
                        for (LeaveRequest l : myLeaves) {
                            System.out.println(
                                l.getLeaveId() + " | " +
                                l.getLeaveType() + " | " +
                                l.getFromDate() + " | " +
                                l.getToDate() + " | " +
                                l.getStatus()
                            );
                        }
                    }
                    break;

                case 3:
                    List<Notification> notifications =
                        notificationService.viewNotifications(empId);

                    if (notifications.isEmpty()) {
                        System.out.println("No notifications available.");
                    } else {
                        System.out.println("NOTIF_ID | MESSAGE | READ | DATE");
                        for (Notification n : notifications) {

                            String readStatus =
                                n.getIsRead().equals("Y") ? "READ" : "UNREAD";

                            System.out.println(
                                n.getNotificationId() + " | " +
                                n.getMessage() + " | " +
                                readStatus + " | " +
                                n.getCreatedAt()
                            );

                            // mark notification as read
                            notificationService.markNotificationAsRead(
                                n.getNotificationId()
                            );
                        }
                    }
                    break;

                case 0:
                    System.out.println("Logging out Employee...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 0);
    }
}
