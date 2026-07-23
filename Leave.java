package main;

public class Leave {

    private int employeeId;
    private String employeeName;
    private String leaveDate;
    private String leaveType;
    private String reason;
    private String status;

    // Constructor
    public Leave(int employeeId, String employeeName,
    String leaveDate, String leaveType,
            String reason, String status) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.leaveDate = leaveDate;
        this.leaveType = leaveType;
        this.reason = reason;
        this.status = status;
    }

    // Getters

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getLeaveDate() {
        return leaveDate;
    }

    public String getLeaveType() {
        return leaveType;
    }

    public String getReason() {
        return reason;
    }

    public String getStatus() {
        return status;
    }

    // Setters

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public void setLeaveDate(String leaveDate) {
        this.leaveDate = leaveDate;
    }

    public void setLeaveType(String leaveType) {
        this.leaveType = leaveType;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}