package org.bank.system.ui;

import org.bank.system.model.Employee;
import org.bank.system.security.PasswordEncryptionUtils;

import java.util.List;

public class EmployeeTablePrinter {

    private static final TablePrinter<Employee> PRINTER = new TablePrinter<>(
            "Employee List",
            new String[]{"#", "UUID", "Employee Name", "Password", "Permissions"},
            new int[]{5, 10, 30, 20, 15},
            (emp, id) -> new String[]{
                    String.valueOf(id),
                    emp.getId(),
                    emp.getEmployeeName(),
                    PasswordEncryptionUtils.decrypt(emp.getPassword()),
                    String.valueOf(emp.getPermissions())
            }
    );

    public static void print(List<Employee> employees) {
        PRINTER.print(employees);
    }

}
