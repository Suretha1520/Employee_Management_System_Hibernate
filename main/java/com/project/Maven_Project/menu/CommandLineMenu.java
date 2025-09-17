package com.project.Maven_Project.menu;

import com.project.Maven_Project.model.Employee;
import com.project.Maven_Project.service.EmployeeService;

import java.util.List;
import java.util.Scanner;

public class CommandLineMenu {
    private EmployeeService service = new EmployeeService();
    private Scanner sc = new Scanner(System.in);

    public void displayMenu() {
        while (true) {
            System.out.println("\n=== Employee Management System ===");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Filter by Department");
            System.out.println("6. Filter by Salary Range");
            System.out.println("7. Sort Employees");
            System.out.println("8. Count Employees per Department");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            try {
                switch (choice) {
                    case 1:
                        addEmployee();
                        break;
                    case 2:
                        viewEmployees();
                        break;
                    case 3:
                        updateEmployee();
                        break;
                    case 4:
                        deleteEmployee();
                        break;
                    case 5:
                        filterByDepartment();
                        break;
                    case 6:
                        filterBySalaryRange();
                        break;
                    case 7:
                        sortEmployees();
                        break;
                    case 8:
                        countEmployeesPerDept();
                        break;
                    case 9:
                        System.out.println("Exiting... Goodbye!");
                        return;
                    default:
                        System.out.println("Invalid choice! Try again.");
                        break;
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void addEmployee() {
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter department: ");
        String dept = sc.nextLine();
        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();
        sc.nextLine(); // consume newline

        Employee emp = new Employee(0, name, dept, salary);
        service.addEmployee(emp);
        System.out.println("✅ Employee added successfully!");
    }

    private void viewEmployees() {
        List<Employee> employees = service.getAllEmployees();
        System.out.println("\n--- Employee List ---");
        for (Employee emp : employees) {
            System.out.println(emp);
        }
    }

    private void updateEmployee() throws Exception {
        System.out.print("Enter Employee ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter new name: ");
        String name = sc.nextLine();
        System.out.print("Enter new department: ");
        String dept = sc.nextLine();
        System.out.print("Enter new salary: ");
        double salary = sc.nextDouble();
        sc.nextLine();

        Employee emp = new Employee(id, name, dept, salary);
        service.updateEmployee(emp);
        System.out.println("✅ Employee updated successfully!");
    }

    private void deleteEmployee() throws Exception {
        System.out.print("Enter Employee ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        service.deleteEmployee(id);
        System.out.println("✅ Employee deleted successfully!");
    }

    private void filterByDepartment() {
        System.out.print("Enter department: ");
        String dept = sc.nextLine();
        List<Employee> employees = service.filterByDepartment(dept);
        for (Employee emp : employees) {
            System.out.println(emp);
        }
    }

    private void filterBySalaryRange() {
        System.out.print("Enter minimum salary: ");
        double min = sc.nextDouble();
        System.out.print("Enter maximum salary: ");
        double max = sc.nextDouble();
        sc.nextLine();
        List<Employee> employees = service.filterBySalaryRange(min, max);
        for (Employee emp : employees) {
            System.out.println(emp);
        }
    }

    private void sortEmployees() {
        System.out.print("Sort by (name/salary): ");
        String sortBy = sc.nextLine();
        List<Employee> employees = service.sortEmployees(sortBy);
        for (Employee emp : employees) {
            System.out.println(emp);
        }
    }

    private void countEmployeesPerDept() {
        List<Object[]> counts = service.countEmployeesByDepartment();
        System.out.println("--- Employee Count per Department ---");
        for (Object[] row : counts) {
            System.out.println("Department: " + row[0] + " | Count: " + row[1]);
        }
    }
}
