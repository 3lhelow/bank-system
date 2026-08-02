package org.bank.system.ui;

import org.bank.system.model.Employee;

import java.util.List;

public class EmployeeTablePrinter {

    private static final TablePrinter<Employee> PRINTER = new TablePrinter<>(
            "Employee List",
            new String[]{"Id", "UUID", "Employee Name", "Permissions"},
            new int[]{5, 10, 30, 15},
            (emp, id) -> new String[]{
                    String.valueOf(id),
                    emp.getId(),
                    emp.getEmployeeName(),
                    String.valueOf(emp.getPermissions())
            }
    );

    public static void print(List<Employee> employees) {
        PRINTER.print(employees);
    }

}
