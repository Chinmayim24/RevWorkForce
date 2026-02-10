package com.revworkforce.model;

import java.sql.Date;

public class Notification {

    private int notificationId;
    private int empId;
    private String message;
    private String isRead;   // 'Y' or 'N'
    private Date createdAt;

    public Notification() {}

    public Notification(int empId, String message) {
        this.empId = empId;
        this.message = message;
        this.isRead = "N";
    }

    public int getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(int notificationId) {
        this.notificationId = notificationId;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getIsRead() {
        return isRead;
    }

    public void setIsRead(String isRead) {
        this.isRead = isRead;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
}
