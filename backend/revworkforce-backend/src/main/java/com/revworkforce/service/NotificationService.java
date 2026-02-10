package com.revworkforce.service;

import java.util.List;
import com.revworkforce.model.Notification;

public interface NotificationService {

    // add new notification
    boolean addNotification(Notification notification);

    // view notifications for employee
    List<Notification> viewNotifications(int empId);

    // mark notification as read
    boolean markNotificationAsRead(int notificationId);
}
