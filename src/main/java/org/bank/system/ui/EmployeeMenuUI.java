package org.bank.system.ui;

import org.bank.system.service.EmployeeService;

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

    private void showAllClientsTable() {
        EmployeeTablePrinter.print();
    }



}
