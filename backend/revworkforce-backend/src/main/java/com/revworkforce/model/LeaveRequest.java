package com.revworkforce.model;

import java.sql.Date;

public class LeaveRequest {

    private int leaveId;
    private int empId;
    private String leaveType;
    private Date fromDate;
    private Date toDate;
    private String reason;
    private String status;

    public LeaveRequest() {}

    // ✅ Use this constructor for APPLY LEAVE
    public LeaveRequest(int empId, String leaveType, Date fromDate,
                        Date toDate, String reason) {
        this.empId = empId;
        this.leaveType = leaveType;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.reason = reason;
    }

    // getters & setters
    public int getLeaveId() { return leaveId; }
    public void setLeaveId(int leaveId) { this.leaveId = leaveId; }

    public int getEmpId() { return empId; }
    public void setEmpId(int empId) { this.empId = empId; }

    public String getLeaveType() { return leaveType; }
    public void setLeaveType(String leaveType) { this.leaveType = leaveType; }

    public Date getFromDate() { return fromDate; }
    public void setFromDate(Date fromDate) { this.fromDate = fromDate; }

    public Date getToDate() { return toDate; }
    public void setToDate(Date toDate) { this.toDate = toDate; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
