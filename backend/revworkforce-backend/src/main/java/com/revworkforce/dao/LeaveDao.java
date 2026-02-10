package com.revworkforce.dao;

import java.util.List;
import com.revworkforce.model.LeaveRequest;

public interface LeaveDao {

    boolean applyLeave(LeaveRequest leave);

    List<LeaveRequest> getLeavesByEmployee(int empId);

    List<LeaveRequest> getPendingLeavesForManager(int managerId);

    boolean updateLeaveStatus(int leaveId, String status);

    // 🔥 NEW METHOD (for notification)
    int getEmpIdByLeaveId(int leaveId);
}
