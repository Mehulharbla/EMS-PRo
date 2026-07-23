package main;

import java.util.ArrayList;
import java.util.Scanner;

public class ReportManager {

    private Scanner input = new Scanner(System.in);

    private ArrayList<Report> reportList = new ArrayList<>();

    private EmployeeManager employeeManager;
    private DepartmentManager departmentManager;
    private AttendanceManager attendanceManager;
    private LeaveManager leaveManager;
    private SalaryManager salaryManager;

    // ===========================
    // Constructor
    // ===========================

    public ReportManager(EmployeeManager employeeManager,
    DepartmentManager departmentManager,
    AttendanceManager attendanceManager,
    LeaveManager leaveManager,
    SalaryManager salaryManager) {

        this.employeeManager = employeeManager;
        this.departmentManager = departmentManager;
        this.attendanceManager = attendanceManager;
        this.leaveManager = leaveManager;
        this.salaryManager = salaryManager;

    }

    // ===========================
    // Report Menu
    // ===========================

    public void reportMenu() {

        boolean running = true;

        while (running) {

            System.out.println();
            System.out.println("========================================");
            System.out.println("         REPORT MANAGEMENT");
            System.out.println("========================================");
            System.out.println("1. Employee Report");
            System.out.println("2. Department Report");
            System.out.println("3. Attendance Report");
            System.out.println("4. Leave Report");
            System.out.println("5. Salary Report");
            System.out.println("6. Back to Main Menu");

            System.out.print("Enter your choice: ");
            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1 -> employeeReport();

                case 2 -> departmentReport();

                case 3 -> attendanceReport();

                case 4 -> leaveReport();

                case 5 -> salaryReport();

                case 6 -> {
                    System.out.println("Returning to Main Menu...");
                    running = false;
                }

                default -> System.out.println("Invalid Choice.");

            }

        }

    }

    // ===========================
    // Employee Report
    // ===========================

    public void employeeReport() {

        System.out.println();
        System.out.println("========== EMPLOYEE REPORT ==========");

        Report report = new Report(
                "Employee Report",
                getCurrentDate(),
                "Employee Report Generated Successfully.");

        reportList.add(report);

        printReport(report);

    }
    // ===========================
// Department Report
// ===========================

public void departmentReport() {

    System.out.println();
    System.out.println("========== DEPARTMENT REPORT ==========");

    Report report = new Report(
            "Department Report",
            getCurrentDate(),
            "Department Report Generated Successfully.");

    reportList.add(report);

    printReport(report);

}

// ===========================
// Attendance Report
// ===========================

public void attendanceReport() {

    System.out.println();
    System.out.println("========== ATTENDANCE REPORT ==========");

    Report report = new Report(
            "Attendance Report",
            getCurrentDate(),
            "Attendance Report Generated Successfully.");

    reportList.add(report);

    printReport(report);

}

// ===========================
// Leave Report
// ===========================

public void leaveReport() {

    System.out.println();
    System.out.println("========== LEAVE REPORT ==========");

    Report report = new Report(
            "Leave Report",
            getCurrentDate(),
            "Leave Report Generated Successfully.");

    reportList.add(report);

    printReport(report);

}

// ===========================
// Salary Report
// ===========================

public void salaryReport() {

    System.out.println();
    System.out.println("========== SALARY REPORT ==========");

    Report report = new Report(
            "Salary Report",
            getCurrentDate(),
            "Salary Report Generated Successfully.");

    reportList.add(report);

    printReport(report);

}
// ===========================
// Print Report
// ===========================

private void printReport(Report report) {

    System.out.println("----------------------------------------");
    System.out.println("Report Type   : " + report.getReportType());
    System.out.println("Generated On  : " + report.getGeneratedDate());
    System.out.println("Report Details: " + report.getReportDetails());
    System.out.println("----------------------------------------");

}

// ===========================
// Get Current Date
// ===========================

private String getCurrentDate() {

    java.time.LocalDate currentDate = java.time.LocalDate.now();

    return currentDate.toString();

}


}