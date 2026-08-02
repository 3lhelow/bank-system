package org.bank.system.util;

import org.bank.system.model.Employee;

import static org.bank.system.config.ApplicationContext.SEPARATOR;

public class EmployeeMapper {

    public static String toLine(Employee employee) {
        return employee.getId() + SEPARATOR +
                employee.getEmployeeName() + SEPARATOR +
                employee.getPassword() + SEPARATOR +
                employee.getPermissions() + SEPARATOR;
    }

    public static Employee toEmployee(String lineData) {
        if (lineData == null || lineData.isBlank()) {
            throw new IllegalArgumentException("Data line is empty or null");
        }

        String[] splitData = lineData.split(SEPARATOR);

        if (splitData.length != 4) {
            throw new IllegalArgumentException("Invalid employee record");
        }

        return new Employee(
                splitData[0], // ID
                splitData[1], // Name
                splitData[2], // Password
                Integer.parseInt(splitData[3]) // Permissions
        );
    }

}
