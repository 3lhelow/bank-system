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

        if (ValidationUtil.getYesNoConfirmation("Do you want to give full access? (y/n): ")) {
            employee.setPermissions(Permission.getAllPermissions());
        } else {
            System.out.println("\nDo you want to give access to:\n");

            if (ValidationUtil.getYesNoConfirmation("Show Client List? (y/n): ")) {
                employee.addPermission(Permission.SHOW_CLIENT_LIST);
            }

            if (ValidationUtil.getYesNoConfirmation("Add New Client? (y/n): ")) {
                employee.addPermission(Permission.ADD_NEW_CLIENT);
            }

            if (ValidationUtil.getYesNoConfirmation("Delete Client? (y/n): ")) {
                employee.addPermission(Permission.DELETE_CLIENT);
            }

            if (ValidationUtil.getYesNoConfirmation("Update Client Info? (y/n): ")) {
                employee.addPermission(Permission.UPDATE_CLIENT);
            }

            if (ValidationUtil.getYesNoConfirmation("Find Client? (y/n): ")) {
                employee.addPermission(Permission.FIND_CLIENT);
            }

            if (ValidationUtil.getYesNoConfirmation("Transactions? (y/n): ")) {
                employee.addPermission(Permission.TRANSACTIONS);
            }

            if (ValidationUtil.getYesNoConfirmation("Manage Employees? (y/n): ")) {
                employee.addPermission(Permission.MANAGE_USERS);
            }
        }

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

    private void handleFindEmployee() {
        String employeeToFind = CONSOLE_INPUT.readString("What employee id are you looking for? ");
        Optional<Employee> employee = EMPLOYEE_SERVICE.findById(employeeToFind);

        employee.ifPresentOrElse(
                ConsolePrinter::printEmployeeRecord,
                () -> System.out.println("Employee Not Found!!")
        );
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
