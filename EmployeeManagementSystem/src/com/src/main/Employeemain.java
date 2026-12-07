
package com.src.main;

import java.util.Scanner;
import com.src.model.Employee;
import com.src.model.PermanentEmployee;
import com.src.model.TemporaryEmployee;
import com.src.service.EmployeeServiceInterface;
import com.src.service.EmployeeServiceImpl;
import com.src.util.EmployeeValidator;

public class Employeemain {

    private static final Scanner sc = new Scanner(System.in);

    private static final EmployeeServiceInterface esi =
            new EmployeeServiceImpl();

    public static void main(String[] args) {

        int choice = 0;

        if (args.length > 0) {
            addEmployeeFromArgs(args);
        }

        do {

            System.out.println("\nWelcome to Employee Management System");
            System.out.println("1. Add Employee");
            System.out.println("2. Delete Employee");
            System.out.println("3. Update Employee");
            System.out.println("4. Display All Employees");
            System.out.println("5. Display Particular Employee");
            System.out.println("6. Total Number of Employees");
            System.out.println("7. View Activity Log");
            System.out.println("8. Clone Employee");
            System.out.println("9. Exit");

            choice = readInt("Enter your choice: ");

            try {

                switch (choice) {

                    case 1:
                        addEmployee();
                        break;

                    case 2:
                        deleteEmployee();
                        break;

                    case 3:
                        updateEmployee();
                        break;

                    case 4:
                        displayAllEmployees();
                        break;

                    case 5:
                        displayOneEmployee();
                        break;

                    case 6:
                        Integer total = esi.totalNoOfEmployees();
                        int count = total;
                        System.out.println("Total Employees: " + count);
                        break;

                    case 7:
                        displayActivityLog();
                        break;

                    case 8:
                        cloneEmployee();
                        break;

                    case 9:
                        System.out.println("Thank you");
                        break;

                    default:
                        System.out.println("Invalid choice");
                }

            } catch (IllegalArgumentException e) {

                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 9);

        sc.close();
    }

    private static void addEmployee() {

        int id = readInt("Enter employee ID: ");

        if (esi.display(id) != null) {
            System.out.println("Employee ID already exists");
            return;
        }

        System.out.println("1. Permanent Employee");
        System.out.println("2. Temporary Employee");

        int type = readInt("Enter employee type: ");

        if (type != 1 && type != 2) {
            System.out.println("Invalid employee type");
            return;
        }

        Employee e = readEmployeeDetails(id, type);

        if (esi.addEmployee(e) == 1) {

            System.out.println("Employee added successfully");
            e.display();

        } else {

            System.out.println("Unable to add employee");
        }
    }

    private static Employee readEmployeeDetails(int id, int type) {

        String name = readText("Enter employee name: ");

        String phone;

        while (true) {

            phone = readText("Enter phone number: ");

            try {

                phone = EmployeeValidator.normalizePhone(phone);
                break;

            } catch (IllegalArgumentException e) {

                System.out.println(e.getMessage());
            }
        }

        String email;

        while (true) {

            email = readText("Enter email: ");

            if (EmployeeValidator.isValidEmail(email)) {

                email = EmployeeValidator.normalizeEmail(email);
                break;

            } else {

                System.out.println("Invalid email. Please try again");
            }
        }

        int productivity = readInt("Enter productivity score: ");
        int teamwork = readInt("Enter teamwork score: ");
        double salary = readDouble("Enter basic monthly salary: ");

        if (type == 1) {

            return new PermanentEmployee(id, name, phone,
                    email, productivity, teamwork, salary);

        } else {

            return new TemporaryEmployee(id, name, phone,
                    email, productivity, teamwork, salary);
        }
    }

    private static void deleteEmployee() {

        int id = readInt("Enter employee ID to delete: ");

        Employee e = esi.display(id);

        if (e == null) {
            System.out.println("Employee not found");
            return;
        }

        if (esi.deleteEmployee(e) == 1) {

            System.out.println("Employee deleted successfully");

        } else {

            System.out.println("Unable to delete employee");
        }
    }

    private static void updateEmployee() {

        int id = readInt("Enter employee ID to update: ");

        Employee existing = esi.display(id);

        if (existing == null) {
            System.out.println("Employee not found");
            return;
        }

        int type;

        if (existing instanceof PermanentEmployee) {
            type = 1;
        } else {
            type = 2;
        }

        Employee updated = readEmployeeDetails(id, type);

        if (esi.updateEmployee(updated) == 1) {

            System.out.println("Employee updated successfully");
            updated.display();

        } else {

            System.out.println("Unable to update employee");
        }
    }

    private static void displayAllEmployees() {

        Employee[] employees = esi.display();

        if (esi.totalNoOfEmployees() == 0) {

            System.out.println("No employees available");
            return;
        }

        for (int i = 0; i < esi.totalNoOfEmployees(); i++) {

            employees[i].display();
        }
    }

    private static void displayOneEmployee() {

        int id = readInt("Enter employee ID: ");

        Employee e = esi.display(id);

        if (e != null) {
            e.display();
        } else {
            System.out.println("Employee not found");
        }
    }

    private static void displayActivityLog() {

        EmployeeServiceImpl impl = (EmployeeServiceImpl) esi;

        String log = impl.getActivityLog();

        if (log.isEmpty()) {
            System.out.println("No activity recorded");
        } else {
            System.out.println(log);
        }
    }

    private static void addEmployeeFromArgs(String[] args) {

        if (args.length != 8) {

            System.out.println("Please enter all 8 employee details");
            System.out.println("ID Name Phone Email Productivity Teamwork Salary Type");

            return;
        }

        try {

            int id = Integer.parseInt(args[0]);
            String name = args[1];
            String phone = args[2];
            String email = args[3];
            int productivity = Integer.parseInt(args[4]);
            int teamwork = Integer.parseInt(args[5]);
            double salary = Double.parseDouble(args[6]);
            String type = args[7];

            Employee e;

            if (type.equalsIgnoreCase("Permanent")) {

                e = new PermanentEmployee(id, name, phone,
                        email, productivity, teamwork, salary);

            } else if (type.equalsIgnoreCase("Temporary")) {

                e = new TemporaryEmployee(id, name, phone,
                        email, productivity, teamwork, salary);

            } else {

                System.out.println("Invalid employee type");
                return;
            }

            if (esi.addEmployee(e) == 1) {

                System.out.println("Employee added through command-line arguments");
                e.display();

            } else {

                System.out.println("Unable to add employee");
            }

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }
    }

    private static void cloneEmployee() {

        int id = readInt("Enter employee ID to clone: ");

        Employee original = esi.display(id);

        if (original == null) {

            System.out.println("Employee not found");
            return;
        }

        try {

            Employee duplicate = original.clone();

            int newId = readInt("Enter new employee ID: ");

            if (esi.display(newId) != null) {

                System.out.println("Employee ID already exists");
                return;
            }

            duplicate.setEmpid(newId);

            if (esi.addEmployee(duplicate) == 1) {

                System.out.println("Employee cloned successfully");
                duplicate.display();

            } else {

                System.out.println("Unable to clone employee");
            }

        } catch (CloneNotSupportedException e) {

            System.out.println(e.getMessage());
        }
    }

    private static String readText(String message) {

        System.out.print(message);
        return sc.nextLine().trim();
    }

    private static int readInt(String message) {

        while (true) {

            String input = readText(message);

            try {

                return Integer.parseInt(input);

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid integer");
            }
        }
    }

    private static double readDouble(String message) {

        while (true) {

            String input = readText(message);

            try {

                double value = Double.parseDouble(input);

                if (!Double.isFinite(value)) {

                    System.out.println("Please enter a valid number");
                    continue;
                }

                return value;

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number");
            }
        }
    }
}
