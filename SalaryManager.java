package main;

import java.util.ArrayList;
import java.util.Scanner;

public class SalaryManager {

    private Scanner input = new Scanner(System.in);

    private ArrayList<Salary> salaryList = new ArrayList<>();

    private EmployeeManager employeeManager;
    private AttendanceManager attendanceManager;
    private LeaveManager leaveManager;

    // ===========================
    // Constructor
    // ===========================

    public SalaryManager(EmployeeManager employeeManager,
                        AttendanceManager attendanceManager,
                        LeaveManager leaveManager) {

        this.employeeManager = employeeManager;
        this.attendanceManager = attendanceManager;
        this.leaveManager = leaveManager;

    }

    // ===========================
    // Salary Menu
    // ===========================

    public void salaryMenu() {

        boolean running = true;

        while (running) {

            System.out.println();
            System.out.println("========================================");
            System.out.println("         SALARY MANAGEMENT");
            System.out.println("========================================");
            System.out.println("1. Generate Salary");
            System.out.println("2. View Salaries");
            System.out.println("3. Search Salary");
            System.out.println("4. Update Salary");
            System.out.println("5. Delete Salary");
            System.out.println("6. Back to Main Menu");

            System.out.print("Enter your choice: ");
            int choice = input.nextInt();

            switch (choice) {

                case 1 -> generateSalary();

                case 2 -> viewSalaries();

                case 3 -> searchSalary();

                case 4 -> updateSalary();

                case 5 -> deleteSalary();

                case 6 -> {
                    System.out.println("Returning to Main Menu...");
                    running = false;
                }

                default -> System.out.println("Invalid Choice.");

            }

        }

    }

    // ===========================
    // Generate Salary
    // ===========================

    public void generateSalary() {

        System.out.println();
        System.out.println("========== GENERATE SALARY ==========");

        int employeeId = getValidEmployeeId();

        Employee employee = employeeManager.findEmployeeById(employeeId);

        if (employee == null) {

            System.out.println("Employee Not Found.");
            return;

        }

        String employeeName = employee.getName();

        String department = employee.getDepartment();

        double basicSalary = employee.getSalary();

        // Temporary values
        // We will fetch them automatically in Part 3

// Temporary values
// These will be fetched automatically later

int presentDays =attendanceManager.getPresentDays(employeeId);

int leaveDays =leaveManager.getApprovedLeaveDays(employeeId);

int absentDays =attendanceManager.getAbsentDays(employeeId);

double deduction = calculateDeduction(basicSalary,absentDays);

double netSalary = calculateNetSalary(basicSalary,deduction);

Salary salary = new Salary(employeeId,employeeName,department,basicSalary,presentDays,leaveDays,absentDays,deduction,netSalary);

        salaryList.add(salary);

        System.out.println();
        System.out.println("========================================");
        System.out.println("Salary Generated Successfully!");
        System.out.println("========================================");

        printSalary(salary);

    }
    // ===========================
// View Salaries
// ===========================

public void viewSalaries() {

    if (salaryList.isEmpty()) {

        System.out.println("\nNo Salary Records Found.");
        return;

    }

    System.out.println("\n============= SALARY RECORDS =============");

    for (Salary salary : salaryList) {

        printSalary(salary);

    }

}

// ===========================
// Search Salary
// ===========================

public void searchSalary() {

    int employeeId = getValidEmployeeId();

    for (Salary salary : salaryList) {

        if (salary.getEmployeeId() == employeeId) {

            System.out.println("\nSalary Record Found");
            printSalary(salary);
            return;

        }

    }

    System.out.println("Salary Record Not Found.");

}

// ===========================
// Update Salary
// ===========================

public void updateSalary() {

    int employeeId = getValidEmployeeId();

    for (Salary salary : salaryList) {

        if (salary.getEmployeeId() == employeeId) {

            System.out.println("\nUpdating Salary Record...");

            System.out.print("Enter New Basic Salary: ");
            double basicSalary = input.nextDouble();

            salary.setBasicSalary(basicSalary);

            salary.setNetSalary(basicSalary - salary.getDeduction());

            System.out.println("\nSalary Updated Successfully.");

            printSalary(salary);

            return;

        }

    }

    System.out.println("Salary Record Not Found.");

}

// ===========================
// Delete Salary
// ===========================

public void deleteSalary() {

    int employeeId = getValidEmployeeId();

    for (Salary salary : salaryList) {

        if (salary.getEmployeeId() == employeeId) {

            salaryList.remove(salary);

            System.out.println("Salary Deleted Successfully.");

            return;

        }

    }

    System.out.println("Salary Record Not Found.");

}

// ===========================
// Print Salary
// ===========================

private void printSalary(Salary salary) {

    System.out.println("----------------------------------------");
    System.out.println("Employee ID    : " + salary.getEmployeeId());
    System.out.println("Employee Name  : " + salary.getEmployeeName());
    System.out.println("Department     : " + salary.getDepartment());
    System.out.println("Basic Salary   : ₹" + salary.getBasicSalary());
    System.out.println("Present Days   : " + salary.getPresentDays());
    System.out.println("Leave Days     : " + salary.getLeaveDays());
    System.out.println("Absent Days    : " + salary.getAbsentDays());
    System.out.println("Deduction      : ₹" + salary.getDeduction());
    System.out.println("Net Salary     : ₹" + salary.getNetSalary());
    System.out.println("----------------------------------------");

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
// Calculate Deduction
// ===========================

private double calculateDeduction(double basicSalary, int absentDays) {

    double dailySalary = basicSalary / 30;

    return dailySalary * absentDays;

}

// ===========================
// Calculate Net Salary
// ===========================

private double calculateNetSalary(double basicSalary,
                                double deduction) {

    return basicSalary - deduction;

}
// ===========================
// Get Salary List
// ===========================

public ArrayList<Salary> getSalaryList() {
    return salaryList;
}

}