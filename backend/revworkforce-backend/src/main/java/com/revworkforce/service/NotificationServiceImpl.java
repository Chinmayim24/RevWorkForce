package com.revworkforce.service;

import java.util.List;

import com.revworkforce.dao.NotificationDao;
import com.revworkforce.dao.NotificationDaoImpl;
import com.revworkforce.model.Notification;

public class NotificationServiceImpl implements NotificationService {

    private NotificationDao notificationDao = new NotificationDaoImpl();

    @Override
    public boolean addNotification(Notification notification) {
        return notificationDao.addNotification(notification);
    }

    @Override
    public List<Notification> viewNotifications(int empId) {
        return notificationDao.getNotificationsByEmployee(empId);
    }

    @Override
    public boolean markNotificationAsRead(int notificationId) {
        return notificationDao.markAsRead(notificationId);
    }
}
