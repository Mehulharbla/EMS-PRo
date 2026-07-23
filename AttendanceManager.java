package main;

import java.util.ArrayList;
import java.util.Scanner;

public class AttendanceManager {

    // =========================================
    // 1. Variables
    // =========================================

private Scanner input = new Scanner(System.in);

private ArrayList<Attendance> attendanceList = new ArrayList<>();

private EmployeeManager employeeManager;

public AttendanceManager(EmployeeManager employeeManager) {
    this.employeeManager = employeeManager;
}

    // =========================================
    // 2. Attendance Menu
    // =========================================

    public void attendanceMenu() {

        boolean running = true;

        while (running) {

            System.out.println();
            System.out.println("========================================");
            System.out.println("      ATTENDANCE MANAGEMENT");
            System.out.println("========================================");
            System.out.println("1. Mark Attendance");
            System.out.println("2. View Attendance");
            System.out.println("3. Search Attendance");
            System.out.println("4. Update Attendance");
            System.out.println("5. Delete Attendance");
            System.out.println("6. Back to Main Menu");
            System.out.println("========================================");
            System.out.print("Enter your choice: ");

            int choice = input.nextInt();

            switch (choice) {

                case 1 -> markAttendance();

                case 2 -> viewAttendance();

                case 3 -> searchAttendance();

                case 4 -> updateAttendance();

                case 5 -> deleteAttendance();

                case 6 -> {
                    System.out.println("Returning to Main Menu...");
                    running = false;
                }

                default -> System.out.println("Invalid Choice. Please try again.");
            }
        }
    }
        // =========================================
    // 3. Mark Attendance
    // =========================================

    public void markAttendance() {

        System.out.println("\n========== MARK ATTENDANCE ==========");

        int employeeId = getValidEmployeeId();

        Employee employee = employeeManager.findEmployeeById(employeeId);
if (employee == null) {
    System.out.println("Employee Not Found.");
    return;
}
String employeeName = employee.getName();

        String date = getValidDate();

        String status = getValidStatus();

        Attendance attendance = new Attendance(employeeId, employeeName, date, status);

        attendanceList.add(attendance);

        System.out.println();
        System.out.println("========================================");
        System.out.println("Attendance Marked Successfully!");
        System.out.println("========================================");

        printAttendance(attendance);
    }

    // =========================================
    // 4. View Attendance
    // =========================================

    public void viewAttendance() {

        if (attendanceList.isEmpty()) {

            System.out.println("\nNo Attendance Records Found.");
            return;

        }

        System.out.println();
        System.out.println("========================================");
        System.out.println("        ATTENDANCE RECORDS");
        System.out.println("========================================");

        for (Attendance attendance : attendanceList) {

            printAttendance(attendance);

        }

        System.out.println("Total Records : " + attendanceList.size());
    }

    // =========================================
    // 5. Search Attendance
    // =========================================

    public void searchAttendance() {

        System.out.print("\nEnter Employee ID: ");
        int id = input.nextInt();

        for (Attendance attendance : attendanceList) {

            if (attendance.getEmployeeId() == id) {

                System.out.println();
                System.out.println("========================================");
                System.out.println("      ATTENDANCE FOUND");
                System.out.println("========================================");

                printAttendance(attendance);

                return;

            }

        }

        System.out.println("Attendance Record Not Found.");

    }

    // =========================================
    // 6. Update Attendance
    // =========================================

    

    public void updateAttendance() {

        System.out.print("\nEnter Employee ID: ");
        int id = input.nextInt();
        input.nextLine();

        for (Attendance attendance : attendanceList) {

            if (attendance.getEmployeeId() == id) {

                attendance.setEmployeeName(getValidEmployeeName());

                attendance.setDate(getValidDate());

                attendance.setStatus(getValidStatus());

                System.out.println();
                System.out.println("========================================");
                System.out.println("Attendance Updated Successfully!");
                System.out.println("========================================");

                printAttendance(attendance);

                return;

            }

        }

        System.out.println("Attendance Record Not Found.");

    }

    // =========================================
    // 7. Delete Attendance
    // =========================================

    public void deleteAttendance() {

        System.out.print("\nEnter Employee ID: ");
        int id = input.nextInt();

        for (int i = 0; i < attendanceList.size(); i++) {

            if (attendanceList.get(i).getEmployeeId() == id) {

                attendanceList.remove(i);

                System.out.println();
                System.out.println("========================================");
                System.out.println("Attendance Deleted Successfully!");
                System.out.println("========================================");

                return;

            }

        }

        System.out.println("Attendance Record Not Found.");

    }
        // =========================================
    // 8. Print Attendance
    // =========================================

    private void printAttendance(Attendance attendance) {

        System.out.println("----------------------------------------");
        System.out.println("Employee ID   : " + attendance.getEmployeeId());
        System.out.println("Employee Name : " + attendance.getEmployeeName());
        System.out.println("Date          : " + attendance.getDate());
        System.out.println("Status        : " + attendance.getStatus());
        System.out.println("----------------------------------------");

    }

    // =========================================
    // 9. Validate Employee ID
    // =========================================

    private int getValidEmployeeId() {

        while (true) {

            System.out.print("Enter Employee ID: ");

            if (!input.hasNextInt()) {

                System.out.println("Invalid Input. Numbers Only.");
                input.next();
                continue;

            }

            int id = input.nextInt();
            input.nextLine();

            if (id <= 0) {

                System.out.println("Employee ID must be greater than 0.");

            } else {

                return id;

            }

        }

    }

    // =========================================
    // 10. Validate Employee Name
    // =========================================

    private String getValidEmployeeName() {

        while (true) {

            System.out.print("Enter Employee Name: ");

            String name = input.nextLine().trim();

            if (name.isEmpty()) {

                System.out.println("Employee Name cannot be empty.");

            } else {

                return name;

            }

        }

    }

    // =========================================
    // 11. Validate Date
    // =========================================

    private String getValidDate() {

        while (true) {

            System.out.print("Enter Date (DD-MM-YYYY): ");

            String date = input.nextLine().trim();

            if (date.isEmpty()) {

                System.out.println("Date cannot be empty.");

            } else {

                return date;

            }

        }

    }

    // =========================================
    // 12. Validate Status
    // =========================================

    private String getValidStatus() {

        while (true) {

            System.out.println();
            System.out.println("Select Attendance Status");
            System.out.println("1. Present");
            System.out.println("2. Absent");
            System.out.println("3. Leave");
            System.out.print("Enter Choice: ");

            if (!input.hasNextInt()) {

                System.out.println("Invalid Input.");
                input.next();
                continue;

            }

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1 -> {
                    return "Present";
                }

                case 2 -> {
                    return "Absent";
                }

                case 3 -> {
                    return "Leave";
                }

                default -> System.out.println("Invalid Choice.");

            }

        }

    }
// ===========================
// Get Attendance List
// ===========================

public ArrayList<Attendance> getAttendanceList() {
    return attendanceList;
}
// ===========================
// Get Present Days
// ===========================

public int getPresentDays(int employeeId) {

    int count = 0;

    for (Attendance attendance : attendanceList) {

        if (attendance.getEmployeeId() == employeeId &&
            attendance.getStatus().equalsIgnoreCase("Present")) {

            count++;

        }

    }

    return count;

}

// ===========================
// Get Absent Days
// ===========================

public int getAbsentDays(int employeeId) {

    int count = 0;

    for (Attendance attendance : attendanceList) {

        if (attendance.getEmployeeId() == employeeId &&
            attendance.getStatus().equalsIgnoreCase("Absent")) {

            count++;

        }

    }

    return count;

}

}

