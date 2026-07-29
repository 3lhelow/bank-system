package org.bank.system.ui;

import org.bank.system.model.Employee;
import org.bank.system.util.EmployeeMapper;

import java.util.List;

import static org.bank.system.config.ApplicationContext.EMPLOYEE_DATA;
import static org.bank.system.config.ApplicationContext.FILE_HANDLING;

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

    public static void print() {
        List<String> rawData = FILE_HANDLING.loadDataToList(EMPLOYEE_DATA);
        List<Employee> employees = rawData.stream()
                .map(EmployeeMapper::toEmployee)
                .toList();

        PRINTER.print(employees);
    }

}
