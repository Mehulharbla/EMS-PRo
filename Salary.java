package main;

public class Salary {

    private int employeeId;
    private String employeeName;
    private String department;
    private double basicSalary;
    private int presentDays;
    private int leaveDays;
    private int absentDays;
    private double deduction;
    private double netSalary;

    // Constructor
    public Salary(int employeeId,
    String employeeName,
    String department,
    double basicSalary,
    int presentDays,
    int leaveDays,
    int absentDays,
    double deduction,
    double netSalary) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.basicSalary = basicSalary;
        this.presentDays = presentDays;
        this.leaveDays = leaveDays;
        this.absentDays = absentDays;
        this.deduction = deduction;
        this.netSalary = netSalary;
    }

    // Getters

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDepartment() {
        return department;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public int getPresentDays() {
        return presentDays;
    }

    public int getLeaveDays() {
        return leaveDays;
    }

    public int getAbsentDays() {
        return absentDays;
    }

    public double getDeduction() {
        return deduction;
    }

    public double getNetSalary() {
        return netSalary;
    }

    // Setters

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public void setPresentDays(int presentDays) {
        this.presentDays = presentDays;
    }

    public void setLeaveDays(int leaveDays) {
        this.leaveDays = leaveDays;
    }

    public void setAbsentDays(int absentDays) {
        this.absentDays = absentDays;
    }

    public void setDeduction(double deduction) {
        this.deduction = deduction;
    }

    public void setNetSalary(double netSalary) {
        this.netSalary = netSalary;
    }

}