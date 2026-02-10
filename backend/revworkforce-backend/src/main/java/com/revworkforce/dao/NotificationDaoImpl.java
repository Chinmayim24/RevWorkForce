package com.revworkforce.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.revworkforce.model.Notification;
import com.revworkforce.util.DBConnection;

public class NotificationDaoImpl implements NotificationDao {

    @Override
    public boolean addNotification(Notification notification) {

        String sql =
            "INSERT INTO NOTIFICATION " +
            "(NOTIF_ID, EMP_ID, MESSAGE, IS_READ, CREATED_AT) " +
            "VALUES (NOTIF_SEQ.NEXTVAL, ?, ?, 'N', SYSDATE)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, notification.getEmpId());
            ps.setString(2, notification.getMessage());
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Notification> getNotificationsByEmployee(int empId) {

        List<Notification> list = new ArrayList<>();

        String sql =
            "SELECT NOTIF_ID, MESSAGE, IS_READ, CREATED_AT " +
            "FROM NOTIFICATION WHERE EMP_ID = ? " +
            "ORDER BY CREATED_AT DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Notification n = new Notification();
                n.setNotificationId(rs.getInt("NOTIF_ID"));
                n.setMessage(rs.getString("MESSAGE"));
                n.setIsRead(rs.getString("IS_READ"));
                n.setCreatedAt(rs.getDate("CREATED_AT"));
                list.add(n);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean markAsRead(int notificationId) {

        String sql =
            "UPDATE NOTIFICATION SET IS_READ = 'Y' WHERE NOTIF_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, notificationId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
