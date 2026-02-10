package com.revworkforce.service;

import java.util.List;
import com.revworkforce.model.LeaveRequest;

public interface LeaveService {

    boolean applyLeave(LeaveRequest leave);
    List<LeaveRequest> viewMyLeaves(int empId);
    List<LeaveRequest> viewPendingLeaves(int managerId);
    boolean approveLeave(int leaveId);
    boolean rejectLeave(int leaveId);
}
