package main;

import java.util.ArrayList;
import java.util.Scanner;

public class DepartmentManager {

    private Scanner input = new Scanner(System.in);
    private ArrayList<Department> departmentList = new ArrayList<>();

    // ===========================
    // Department Menu
    // ===========================

    public void departmentMenu() {

        boolean running = true;

        while (running) {

            System.out.println();
            System.out.println("========================================");
            System.out.println("     DEPARTMENT MANAGEMENT");
            System.out.println("========================================");
            System.out.println("1. Add Department");
            System.out.println("2. View Departments");
            System.out.println("3. Search Department");
            System.out.println("4. Update Department");
            System.out.println("5. Delete Department");
            System.out.println("6. Back to Main Menu");

            System.out.print("Enter your choice: ");

            int choice = input.nextInt();

            switch (choice) {

                case 1 -> addDepartment();

                case 2 -> viewDepartments();

                case 3 -> searchDepartment();

                case 4 -> updateDepartment();

                case 5 -> deleteDepartment();

                case 6 -> {
                    System.out.println("Returning to Main Menu...");
                    running = false;
                }

                default -> System.out.println("Invalid Choice.");
            }
        }
    }

    // ===========================
    // Add Department
    // ===========================

    public void addDepartment() {

        System.out.println("\n========== ADD DEPARTMENT ==========");

        int id = getValidDepartmentId();

        String name = getValidDepartmentName();

        String head = getValidDepartmentHead();

        Department department = new Department(id, name, head);

        departmentList.add(department);

        System.out.println();
        System.out.println("========================================");
        System.out.println("Department Added Successfully!");
        System.out.println("========================================");

        printDepartment(department);
    }

    // ===========================
    // View Departments
    // ===========================

    public void viewDepartments() {

        if (departmentList.isEmpty()) {

            System.out.println("\nNo Departments Found.");
            return;

        }

        System.out.println();
        System.out.println("========================================");
        System.out.println("        DEPARTMENT LIST");
        System.out.println("========================================");

        for (Department department : departmentList) {

            printDepartment(department);

        }

        System.out.println("Total Departments : " + departmentList.size());
    }

    // ===========================
    // Search Department
    // ===========================

    public void searchDepartment() {

        System.out.print("\nEnter Department ID: ");
        int id = input.nextInt();

        for (Department department : departmentList) {

            if (department.getDepartmentId() == id) {

                System.out.println();
                System.out.println("========================================");
                System.out.println("      DEPARTMENT FOUND");
                System.out.println("========================================");

                printDepartment(department);
                return;

            }

        }

        System.out.println("Department Not Found.");

    }

    // ===========================
    // Update Department
    // ===========================

    public void updateDepartment() {

        System.out.print("\nEnter Department ID: ");
        int id = input.nextInt();
        input.nextLine();

        for (Department department : departmentList) {

            if (department.getDepartmentId() == id) {

                department.setDepartmentName(getValidDepartmentName());

                department.setDepartmentHead(getValidDepartmentHead());

                System.out.println();
                System.out.println("========================================");
                System.out.println("Department Updated Successfully!");
                System.out.println("========================================");

                printDepartment(department);

                return;

            }

        }

        System.out.println("Department Not Found.");

    }

    // ===========================
    // Delete Department
    // ===========================

    public void deleteDepartment() {

        System.out.print("\nEnter Department ID: ");
        int id = input.nextInt();

        for (int i = 0; i < departmentList.size(); i++) {

            if (departmentList.get(i).getDepartmentId() == id) {

                departmentList.remove(i);

                System.out.println();
                System.out.println("========================================");
                System.out.println("Department Deleted Successfully!");
                System.out.println("========================================");

                return;

            }

        }

        System.out.println("Department Not Found.");

    }

    // ===========================
    // Print Department
    // ===========================

    private void printDepartment(Department department) {

        System.out.println("----------------------------------------");
        System.out.println("Department ID   : " + department.getDepartmentId());
        System.out.println("Department Name : " + department.getDepartmentName());
        System.out.println("Department Head : " + department.getDepartmentHead());
        System.out.println("----------------------------------------");

    }

    // ===========================
    // Validate Department ID
    // ===========================

    private int getValidDepartmentId() {

        while (true) {

            System.out.print("Enter Department ID: ");

            if (!input.hasNextInt()) {

                System.out.println("Invalid Input. Please enter numbers only.");
                input.next();
                continue;

            }

            int id = input.nextInt();
            input.nextLine();

            if (id <= 0) {

                System.out.println("Department ID must be greater than 0.");
                continue;

            }

            boolean duplicate = false;

            for (Department department : departmentList) {

                if (department.getDepartmentId() == id) {

                    duplicate = true;
                    break;

                }

            }

            if (duplicate) {

                System.out.println("Department ID already exists.");

            } else {

                return id;

            }

        }

    }

    // ===========================
    // Validate Department Name
    // ===========================

    private String getValidDepartmentName() {

        while (true) {

            System.out.print("Enter Department Name: ");

            String name = input.nextLine().trim();

            if (name.isEmpty()) {

                System.out.println("Department Name cannot be empty.");

            } else {

                return name;

            }

        }

    }

    // ===========================
    // Validate Department Head
    // ===========================

    private String getValidDepartmentHead() {

        while (true) {

            System.out.print("Enter Department Head: ");

            String head = input.nextLine().trim();

            if (head.isEmpty()) {

                System.out.println("Department Head cannot be empty.");

            } else {

                return head;

            }

        }

    }
// ===========================
// Get Department List
// ===========================

public ArrayList<Department> getDepartmentList() {
    return departmentList;
}

}