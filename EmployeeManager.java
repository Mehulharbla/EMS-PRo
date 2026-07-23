package main;

import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeManager {

    private Scanner input = new Scanner(System.in);
    private ArrayList<Employee> employeeList = new ArrayList<>();

    public void employeeMenu() {

        boolean running = true;

        while (running) {

            System.out.println();
            System.out.println("========================================");
            System.out.println("      EMPLOYEE MANAGEMENT");
            System.out.println("========================================");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Back to Main Menu");

            System.out.print("Enter your choice: ");
            int choice = input.nextInt();

            switch (choice) {

                case 1 -> addEmployee();

                case 2 -> viewEmployees();

                case 3 -> searchEmployee();

                case 4 -> updateEmployee();

                case 5 -> deleteEmployee();

                case 6 -> {
                    System.out.println("Returning to Main Menu...");
                    running = false;
                }

                default -> System.out.println("Invalid Choice. Please try again.");
            }
        }
    }

// ===========================
// Add Employee
// ===========================

public void addEmployee() {

    System.out.println("\n========== ADD EMPLOYEE ==========");

    int id = getValidEmployeeId();

    String name = getValidName();

    String department = getValidDepartment();

    double salary = getValidSalary();

    Employee employee = new Employee(id, name, department, salary);

    employeeList.add(employee);

    System.out.println();
    System.out.println("========================================");
    System.out.println("      EMPLOYEE ADDED SUCCESSFULLY");
    System.out.println("========================================");

    printEmployee(employee);
}

// ===========================
// View Employees
// ===========================


public void viewEmployees() {

    if (employeeList.isEmpty()) {
        System.out.println("\nNo Employees Found.");
        return;
    }

    System.out.println();
    System.out.println("========================================");
    System.out.println("         EMPLOYEE LIST");
    System.out.println("========================================");

    for (Employee employee : employeeList) {

        printEmployee(employee);

    }

    System.out.println("Total Employees : " + employeeList.size());
}

// ===========================
// Search Employee
// ===========================

public void searchEmployee() {

    System.out.print("\nEnter Employee ID: ");
    int id = input.nextInt();

    for (Employee employee : employeeList) {

        if (employee.getId() == id) {

            System.out.println();
            System.out.println("========================================");
            System.out.println("        EMPLOYEE FOUND");
            System.out.println("========================================");

            printEmployee(employee);

            return;
        }
    }

    System.out.println("\nEmployee Not Found.");
}
// ===========================
// Update Employee
// ===========================

public void updateEmployee() {

    System.out.print("\nEnter Employee ID: ");
    int id = input.nextInt();
    input.nextLine();

    for (Employee employee : employeeList) {

        if (employee.getId() == id) {

            String name;

            while (true) {

                System.out.print("Enter New Name: ");
                name = input.nextLine().trim();

                if (name.isEmpty()) {
                    System.out.println("Employee Name cannot be empty.");
                } else {
                    break;
                }
            }

            String department;

            while (true) {

                System.out.print("Enter New Department: ");
                department = input.nextLine().trim();

                if (department.isEmpty()) {
                    System.out.println("Department cannot be empty.");
                } else {
                    break;
                }
            }

            double salary;

            while (true) {

                System.out.print("Enter New Salary: ");
                salary = input.nextDouble();

                if (salary <= 0) {
                    System.out.println("Salary must be greater than 0.");
                } else {
                    break;
                }
            }

            employee.setName(name);
            employee.setDepartment(department);
            employee.setSalary(salary);

            System.out.println();
            System.out.println("========================================");
            System.out.println("Employee Updated Successfully!");
            System.out.println("========================================");

            return;
        }
    }

    System.out.println("\nEmployee Not Found.");
}
// ===========================
// Delete Employee
// ===========================

public void deleteEmployee() {

    System.out.print("\nEnter Employee ID: ");
    int id = input.nextInt();

    for (int i = 0; i < employeeList.size(); i++) {

        if (employeeList.get(i).getId() == id) {

            employeeList.remove(i);

            System.out.println();
            System.out.println("========================================");
            System.out.println("Employee Deleted Successfully!");
            System.out.println("========================================");

            return;
        }
    }

    System.out.println("Employee Not Found.");
}
public Employee findEmployeeById(int id) {

    for (Employee employee : employeeList) {

        if (employee.getId() == id) {
            return employee;
        }

    }

    return null;

}
    // ===========================
// Print Employee Details
// ===========================

private void printEmployee(Employee employee) {

    System.out.println("----------------------------------------");
    System.out.println("Employee ID   : " + employee.getId());
    System.out.println("Employee Name : " + employee.getName());
    System.out.println("Department    : " + employee.getDepartment());
    System.out.println("Salary        : ₹" + employee.getSalary());
    System.out.println("----------------------------------------");

}
// ===========================
// Validate Employee ID
// ===========================

private int getValidEmployeeId() {

    while (true) {

        System.out.print("Enter Employee ID: ");

        if (!input.hasNextInt()) {
            System.out.println("Invalid Input. Please enter numbers only.");
            input.next(); // Remove the wrong input
            continue;
        }

        int id = input.nextInt();
        input.nextLine();

        if (id <= 0) {
            System.out.println("Employee ID must be greater than 0.");
            continue;
        }

        boolean duplicate = false;

        for (Employee employee : employeeList) {

            if (employee.getId() == id) {
                duplicate = true;
                break;
            }
        }

        if (duplicate) {

            System.out.println("Employee ID already exists.");

        } else {

            return id;

        }
    }
}
// ===========================
// Validate Employee Name
// ===========================

private String getValidName() {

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
// ===========================
// Validate Department
// ===========================

private String getValidDepartment() {

    while (true) {

        System.out.print("Enter Department: ");
        String department = input.nextLine().trim();

        if (department.isEmpty()) {

            System.out.println("Department cannot be empty.");

        } else {

            return department;

        }
    }
}
// ===========================
// Validate Salary
// ===========================

private double getValidSalary() {

    while (true) {

        System.out.print("Enter Salary: ");
        double salary = input.nextDouble();

        if (salary <= 0) {

            System.out.println("Salary must be greater than 0.");

        } else {

            return salary;

        }
    }

}
// ===========================
// Get Employee List
// ===========================

public ArrayList<Employee> getEmployeeList() {
    return employeeList;
}

}