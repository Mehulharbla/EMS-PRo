package main;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Welcome Screen
        System.out.println("==================================================");
        System.out.println("        EMPLOYEE MANAGEMENT SYSTEM");
        System.out.println("==================================================");
        System.out.println("             Welcome to EMS-Pro");
        System.out.println("==================================================");

        try (Scanner input = new Scanner(System.in)) {

            // Create Manager Objects Only Once
            EmployeeManager employeeManager = new EmployeeManager();
            DepartmentManager departmentManager = new DepartmentManager();
            AttendanceManager attendanceManager = new AttendanceManager(employeeManager);
            LeaveManager leaveManager = new LeaveManager(employeeManager);
            SalaryManager salaryManager =new SalaryManager(employeeManager,attendanceManager,leaveManager);
            ReportManager reportManager =new ReportManager(employeeManager,departmentManager,attendanceManager,leaveManager,salaryManager);

            boolean running = true;

            while (running) {

                System.out.println();
                System.out.println("============= MAIN MENU ==========================");
                System.out.println("1. Employee Management");
                System.out.println("2. Department Management");
                System.out.println("3. Attendance");
                System.out.println("4. Salary Management");
                System.out.println("5. Leave Management");
                System.out.println("6. Reports");
                System.out.println("7. Exit");

                System.out.print("Enter your choice: ");
                int choice = input.nextInt();

                switch (choice) {

                    case 1 -> employeeManager.employeeMenu();

                    case 2 -> departmentManager.departmentMenu();

                    case 3 -> attendanceManager.attendanceMenu();

                    case 4 -> salaryManager.salaryMenu();
                    
                    case 5 ->leaveManager.leaveMenu();

                    case 6 -> reportManager.reportMenu();

                    case 7 -> {
                        System.out.println("Thank you for using EMS-Pro.");
                        running = false;
                    }

                    default -> System.out.println("Invalid choice. Please try again.");
                }
            }
        }
    }
    
}