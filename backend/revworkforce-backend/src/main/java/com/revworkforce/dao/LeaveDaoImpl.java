package com.revworkforce.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.revworkforce.model.LeaveRequest;
import com.revworkforce.util.DBConnection;

public class LeaveDaoImpl implements LeaveDao {

    @Override
    public boolean applyLeave(LeaveRequest leave) {

        String sql =
            "INSERT INTO LEAVE_REQUEST " +
            "(LEAVE_ID, EMP_ID, LEAVE_TYPE, FROM_DATE, TO_DATE, REASON, STATUS, APPLIED_DATE) " +
            "VALUES (LEAVE_SEQ.NEXTVAL, ?, ?, ?, ?, ?, 'PENDING', SYSDATE)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, leave.getEmpId());
            ps.setString(2, leave.getLeaveType());
            ps.setDate(3, leave.getFromDate());
            ps.setDate(4, leave.getToDate());
            ps.setString(5, leave.getReason());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<LeaveRequest> getLeavesByEmployee(int empId) {

        List<LeaveRequest> list = new ArrayList<>();
        String sql = "SELECT * FROM LEAVE_REQUEST WHERE EMP_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                LeaveRequest lr = new LeaveRequest();
                lr.setLeaveId(rs.getInt("LEAVE_ID"));
                lr.setEmpId(rs.getInt("EMP_ID"));
                lr.setLeaveType(rs.getString("LEAVE_TYPE"));
                lr.setFromDate(rs.getDate("FROM_DATE"));
                lr.setToDate(rs.getDate("TO_DATE"));
                lr.setReason(rs.getString("REASON"));
                lr.setStatus(rs.getString("STATUS"));
                list.add(lr);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<LeaveRequest> getPendingLeavesForManager(int managerId) {

        List<LeaveRequest> list = new ArrayList<>();

        String sql =
            "SELECT lr.* FROM LEAVE_REQUEST lr " +
            "JOIN EMPLOYEE e ON lr.EMP_ID = e.EMP_ID " +
            "WHERE e.MANAGER_ID = ? AND lr.STATUS = 'PENDING'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, managerId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                LeaveRequest lr = new LeaveRequest();
                lr.setLeaveId(rs.getInt("LEAVE_ID"));
                lr.setEmpId(rs.getInt("EMP_ID"));
                lr.setLeaveType(rs.getString("LEAVE_TYPE"));
                lr.setFromDate(rs.getDate("FROM_DATE"));
                lr.setToDate(rs.getDate("TO_DATE"));
                lr.setStatus(rs.getString("STATUS"));
                list.add(lr);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean updateLeaveStatus(int leaveId, String status) {

        String sql =
            "UPDATE LEAVE_REQUEST SET STATUS = ? WHERE LEAVE_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, leaveId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // 🔥 IMPORTANT: Used for notification
    @Override
    public int getEmpIdByLeaveId(int leaveId) {

        String sql = "SELECT EMP_ID FROM LEAVE_REQUEST WHERE LEAVE_ID = ?";
        int empId = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, leaveId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                empId = rs.getInt("EMP_ID");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return empId;
    }
}
