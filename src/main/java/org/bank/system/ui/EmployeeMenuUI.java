package org.bank.system.ui;

import org.bank.system.model.Employee;
import org.bank.system.service.EmployeeService;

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
