package org.bank.system.ui;

import org.bank.system.model.Employee;
import org.bank.system.security.Permission;
import org.bank.system.service.EmployeeService;
import org.bank.system.util.ValidationUtil;

import java.util.Optional;

import static org.bank.system.config.ApplicationContext.CONSOLE_INPUT;
import static org.bank.system.config.ApplicationContext.SCANNER;

public class EmployeeMenuUI extends BaseMenu {

    private final EmployeeService EMPLOYEE_SERVICE = new EmployeeService();

    private void showMainMenu() {
        String[] items = {
                "[1] Employee List.",
                "[2] Add New Employee.",
                "[3] Delete Employee.",
                "[4] Update Employee Info.",
                "[5] Find Employee.",
                "[6] Back to Main Menu."
        };

        printMenuItems(items);

        System.out.println("=".repeat(TOTAL_WIDTH));
    }

    private void showAllEmployeesTable() {
        EmployeeTablePrinter.print(EMPLOYEE_SERVICE.findAll());
    }

    private void handleAddEmployee() {
        printMenuHeader("Add New Employee Screen");

        Employee employee = new Employee();

        String username = CONSOLE_INPUT.readString("Username: ");
        String password = CONSOLE_INPUT.readString("Password: ");

        employee.setEmployeeName(username);
        employee.setPassword(password);

        configurePermissions(employee);

        EMPLOYEE_SERVICE.create(employee);

        if (EMPLOYEE_SERVICE.findById(employee.getId()).isPresent()) {
            System.out.println("Employee added successfully.");
        }
    }

    private void handleAddEmployees() {
        do {
            handleAddEmployee();
        } while (ValidationUtil.getYesNoConfirmation(
                "\nDo you want to add another employee? (y/n): "
        ));
    }

    private void handleDeleteEmployee() {
        printMenuHeader("Delete Employee Screen");

        String id = CONSOLE_INPUT.readString("Which employee id do you want to delete? ");

        Optional<Employee> findEmployeeOptional = EMPLOYEE_SERVICE.findById(id);

        if (findEmployeeOptional.isEmpty()) {
            System.out.println("Employee with id (" + id + ") not found!");
            return;
        }

        ConsolePrinter.printEmployeeRecord(findEmployeeOptional.get());

        if (ValidationUtil.getYesNoConfirmation("Are you sure you want to delete this employee (y/n)? ")) {
            boolean isDeleted = EMPLOYEE_SERVICE.deleteById(id);

            if (isDeleted) System.out.println("Employee deleted successfully.");

        } else {
            System.out.println("Delete operation cancelled.");
        }

    }

    private void handleUpdateEmployee() {
        printMenuHeader("Update Employee Screen");

        String id = CONSOLE_INPUT.readString("Enter Employee ID: ");

        Optional<Employee> employeeOptional = EMPLOYEE_SERVICE.findById(id);

        if (employeeOptional.isEmpty()) {
            System.out.println("Employee not found.");
            return;
        }

        Employee employee = employeeOptional.get();
        ConsolePrinter.printEmployeeRecord(employee);

        if (!ValidationUtil.getYesNoConfirmation("Are you sure you want to update this employee? (y/n): ")) {
            System.out.println("Update operation cancelled.");
            return;
        }

        updatePassword(employee);
        configurePermissions(employee);

        EMPLOYEE_SERVICE.update(id, employee);
        System.out.println("\nEmployee updated successfully.");
    }

    private void handleFindEmployee() {
        printMenuHeader("Find Employee Screen");

        String employeeToFind = CONSOLE_INPUT.readString("What employee id are you looking for? ");
        Optional<Employee> employee = EMPLOYEE_SERVICE.findById(employeeToFind);

        employee.ifPresentOrElse(
                ConsolePrinter::printEmployeeRecord,
                () -> System.out.println("Employee Not Found!!")
        );
    }

    private void configurePermissions(Employee employee) {
        if (ValidationUtil.getYesNoConfirmation("Do you want to give full access? (y/n): ")) {
            employee.setPermissions(Permission.getAllPermissions());
            return;
        }
        System.out.println("\nDo you want to give access to:\n");
        askAndAddPermission(employee, Permission.SHOW_CLIENT_LIST, "Show Client List? (y/n): ");
        askAndAddPermission(employee, Permission.ADD_NEW_CLIENT, "Add New Client? (y/n): ");
        askAndAddPermission(employee, Permission.DELETE_CLIENT, "Delete Client? (y/n): ");
        askAndAddPermission(employee, Permission.UPDATE_CLIENT, "Update Client Info? (y/n): ");
        askAndAddPermission(employee, Permission.FIND_CLIENT, "Find Client? (y/n): ");
        askAndAddPermission(employee, Permission.TRANSACTIONS, "Transactions? (y/n): ");
        askAndAddPermission(employee, Permission.MANAGE_USERS, "Manage Employees? (y/n): ");
    }

    private void askAndAddPermission(Employee employee, Permission permission, String question) {
        if (ValidationUtil.getYesNoConfirmation(question)) {
            employee.addPermission(permission);
        }
    }

    private void updatePassword(Employee employee) {
        String message = "Enter new password (press Enter to keep current password): ";
        String newPassword = CONSOLE_INPUT.readString(message);

        if (!newPassword.isBlank()) {
            employee.setPassword(newPassword);
        }
    }

    public void start() {
        while (true) {
            clearScreen();
            printMenuHeader("Manage Employees Screen");
            showMainMenu();

            int choice = readMenuChoice("What would you like to do? [1-6]: ", 1, 6);

            switch (choice) {
                case 1:
                    clearScreen();
                    showAllEmployeesTable();
                    break;

                case 2:
                    clearScreen();
                    handleAddEmployees();
                    break;

                case 3:
                    clearScreen();
                    handleDeleteEmployee();
                    break;

                case 4:
                    clearScreen();
                    handleUpdateEmployee();
                    break;

                case 5:
                    clearScreen();
                    handleFindEmployee();
                    break;

                case 6:
                    return;
            }

            System.out.print("\nPress Enter to return to Manage Employees Screen...");
            SCANNER.nextLine();
        }
    }
}
