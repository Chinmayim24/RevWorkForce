package com.revworkforce.service;

import java.util.List;

import com.revworkforce.dao.LeaveDao;
import com.revworkforce.dao.LeaveDaoImpl;
import com.revworkforce.model.LeaveRequest;
import com.revworkforce.model.Notification;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LeaveServiceImpl implements LeaveService {

    private static final Logger logger =
            LogManager.getLogger(LeaveServiceImpl.class);

    private LeaveDao leaveDao = new LeaveDaoImpl();
    private NotificationService notificationService =
            new NotificationServiceImpl();

    @Override
    public boolean applyLeave(LeaveRequest leave) {

        logger.info("Leave application submitted by EMP_ID: {}",
                leave.getEmpId());

        return leaveDao.applyLeave(leave);
    }

    @Override
    public List<LeaveRequest> viewMyLeaves(int empId) {
        return leaveDao.getLeavesByEmployee(empId);
    }

    @Override
    public List<LeaveRequest> viewPendingLeaves(int managerId) {
        return leaveDao.getPendingLeavesForManager(managerId);
    }

    @Override
    public boolean approveLeave(int leaveId) {

        logger.info("Approving leave for LEAVE_ID: {}", leaveId);

        boolean updated =
                leaveDao.updateLeaveStatus(leaveId, "APPROVED");

        if (updated) {
            int empId = leaveDao.getEmpIdByLeaveId(leaveId);

            Notification notification =
                    new Notification(empId,
                            "Your leave has been APPROVED by manager");

            notificationService.addNotification(notification);

            logger.info("Leave APPROVED successfully for LEAVE_ID: {}", leaveId);
        }

        return updated;
    }

    @Override
    public boolean rejectLeave(int leaveId) {

        logger.info("Rejecting leave for LEAVE_ID: {}", leaveId);

        boolean updated =
                leaveDao.updateLeaveStatus(leaveId, "REJECTED");

        if (updated) {
            int empId = leaveDao.getEmpIdByLeaveId(leaveId);

            Notification notification =
                    new Notification(empId,
                            "Your leave has been REJECTED by manager");

            notificationService.addNotification(notification);

            logger.info("Leave REJECTED successfully for LEAVE_ID: {}", leaveId);
        }

        return updated;
    }
}
