package main;

import java.util.ArrayList;
import java.util.Scanner;

public class LeaveManager {

    private Scanner input = new Scanner(System.in);

    private ArrayList<Leave> leaveList = new ArrayList<>();

    private EmployeeManager employeeManager;

    public LeaveManager(EmployeeManager employeeManager) {
        this.employeeManager = employeeManager;
    }

    // ===========================
    // Leave Menu
    // ===========================

    public void leaveMenu() {

        boolean running = true;

        while (running) {

            System.out.println();
            System.out.println("========================================");
            System.out.println("         LEAVE MANAGEMENT");
            System.out.println("========================================");
            System.out.println("1. Apply Leave");
            System.out.println("2. View Leaves");
            System.out.println("3. Search Leave");
            System.out.println("4. Update Leave");
            System.out.println("5. Delete Leave");
            System.out.println("6. Back to Main Menu");

            System.out.print("Enter your choice: ");
            int choice = input.nextInt();

            switch (choice) {

                case 1:
                    applyLeave();
                    break;

                case 2:
                    viewLeaves();
                    break;

                case 3:
                    searchLeave();
                    break;

                case 4:
                    updateLeave();
                    break;

                case 5:
                    deleteLeave();
                    break;

                case 6:
                    System.out.println("Returning to Main Menu...");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        }

    }

    // ===========================
    // Apply Leave
    // ===========================

    public void applyLeave() {

        System.out.println();
        System.out.println("========== APPLY LEAVE ==========");

        int employeeId = getValidEmployeeId();

        Employee employee = employeeManager.findEmployeeById(employeeId);

        if (employee == null) {

            System.out.println("Employee Not Found.");
            return;

        }

        String employeeName = employee.getName();

        String leaveDate = getValidLeaveDate();

        String leaveType = getValidLeaveType();

        String reason = getValidReason();

        String status = "Pending";

        Leave leave = new Leave(
                employeeId,
                employeeName,
                leaveDate,
                leaveType,
                reason,
                status);

        leaveList.add(leave);

        System.out.println();
        System.out.println("========================================");
        System.out.println("Leave Applied Successfully!");
        System.out.println("Status : Pending");
        System.out.println("========================================");

        printLeave(leave);

    }

// ===========================
// View Leaves
// ===========================

public void viewLeaves() {

    if (leaveList.isEmpty()) {

        System.out.println("\nNo Leave Records Found.");
        return;

    }

    System.out.println("\n============= LEAVE RECORDS =============");

    for (Leave leave : leaveList) {

        printLeave(leave);

    }

}

// ===========================
// Search Leave
// ===========================

public void searchLeave() {

    int employeeId = getValidEmployeeId();

    for (Leave leave : leaveList) {

        if (leave.getEmployeeId() == employeeId) {

            System.out.println("\nLeave Record Found");
            printLeave(leave);
            return;

        }

    }

    System.out.println("Leave Record Not Found.");

}

// ===========================
// Update Leave
// ===========================

public void updateLeave() {

    int employeeId = getValidEmployeeId();

    for (Leave leave : leaveList) {

        if (leave.getEmployeeId() == employeeId) {

            System.out.println("\nUpdating Leave Record...");

            leave.setLeaveDate(getValidLeaveDate());

            leave.setLeaveType(getValidLeaveType());

            leave.setReason(getValidReason());

            System.out.println();
            System.out.println("Leave Status");
            System.out.println("1. Pending");
            System.out.println("2. Approved");
            System.out.println("3. Rejected");
            System.out.print("Choose Status: ");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    leave.setStatus("Pending");
                    break;

                case 2:
                    leave.setStatus("Approved");
                    break;

                case 3:
                    leave.setStatus("Rejected");
                    break;

                default:
                    System.out.println("Invalid Choice.");
                    leave.setStatus("Pending");

            }

            System.out.println("\nLeave Updated Successfully.");

            printLeave(leave);

            return;

        }

    }

    System.out.println("Leave Record Not Found.");

}

// ===========================
// Delete Leave
// ===========================

public void deleteLeave() {

    int employeeId = getValidEmployeeId();

    for (Leave leave : leaveList) {

        if (leave.getEmployeeId() == employeeId) {

            leaveList.remove(leave);

            System.out.println("Leave Deleted Successfully.");

            return;

        }

    }

    System.out.println("Leave Record Not Found.");

}
// ===========================
// Get Valid Employee ID
// ===========================

private int getValidEmployeeId() {

    int employeeId;

    while (true) {

        System.out.print("Enter Employee ID: ");
        employeeId = input.nextInt();
        input.nextLine();

        if (employeeId > 0) {
            return employeeId;
        }

        System.out.println("Employee ID must be greater than 0.");

    }

}

// ===========================
// Get Valid Leave Date
// ===========================

private String getValidLeaveDate() {

    String leaveDate;

    while (true) {

        System.out.print("Enter Leave Date (DD-MM-YYYY): ");
        leaveDate = input.nextLine().trim();

        if (!leaveDate.isEmpty()) {
            return leaveDate;
        }

        System.out.println("Leave Date cannot be empty.");

    }

}

// ===========================
// Get Valid Leave Type
// ===========================

private String getValidLeaveType() {

    while (true) {

        System.out.println();
        System.out.println("Select Leave Type");
        System.out.println("1. Sick Leave");
        System.out.println("2. Casual Leave");
        System.out.println("3. Annual Leave");
        System.out.println("4. Emergency Leave");

        System.out.print("Enter Choice: ");

        int choice = input.nextInt();
        input.nextLine();

        switch (choice) {

            case 1 -> {
                return "Sick Leave";
            }

            case 2 -> {
                return "Casual Leave";
            }

            case 3 -> {
                return "Annual Leave";
            }

            case 4 -> {
                return "Emergency Leave";
            }

            default -> System.out.println("Invalid Choice.");

        }

    }

}

// ===========================
// Get Valid Reason
// ===========================

private String getValidReason() {

    String reason;

    while (true) {

        System.out.print("Enter Reason: ");
        reason = input.nextLine().trim();

        if (!reason.isEmpty()) {
            return reason;
        }

        System.out.println("Reason cannot be empty.");

    }

}

// ===========================
// Print Leave
// ===========================

private void printLeave(Leave leave) {

    System.out.println("----------------------------------------");
    System.out.println("Employee ID   : " + leave.getEmployeeId());
    System.out.println("Employee Name : " + leave.getEmployeeName());
    System.out.println("Leave Date    : " + leave.getLeaveDate());
    System.out.println("Leave Type    : " + leave.getLeaveType());
    System.out.println("Reason        : " + leave.getReason());
    System.out.println("Status        : " + leave.getStatus());
    System.out.println("----------------------------------------");

}
// ===========================
// Get Leave List
// ===========================

public ArrayList<Leave> getLeaveList() {
    return leaveList;
}
// ===========================
// Get Approved Leave Days
// ===========================

public int getApprovedLeaveDays(int employeeId) {

    int count = 0;

    for (Leave leave : leaveList) {

        if (leave.getEmployeeId() == employeeId &&
            leave.getStatus().equalsIgnoreCase("Approved")) {

            count++;

        }

    }

    return count;

}
}