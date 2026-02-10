package com.revworkforce.dao;

import java.util.List;
import com.revworkforce.model.Notification;

public interface NotificationDao {

    boolean addNotification(Notification notification);
    List<Notification> getNotificationsByEmployee(int empId);
    boolean markAsRead(int notificationId);
}
