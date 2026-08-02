package org.bank.system.ui;

import org.bank.system.model.Client;
import org.bank.system.model.Employee;
import org.bank.system.security.Permission;
import org.bank.system.security.PermissionUtils;

import java.util.List;

public class ConsolePrinter {

    public static void printClientRecord(Client data) {
        System.out.printf("%-20s : %s%n", "Account Number", data.accountNumber);
        System.out.printf("%-20s : %s%n", "Pin Code", data.pinCode);
        System.out.printf("%-20s : %s%n", "Name", data.name);
        System.out.printf("%-20s : %s%n", "Phone", data.phone);
        System.out.printf("%-20s : %.2f%n", "Account Balance", data.accountBalance);
    }

    public static void printEmployeeRecord(Employee employee) {
        System.out.printf("%-20s : %s%n", "Id", employee.getId());
        System.out.printf("%-20s : %s%n", "Name", employee.getEmployeeName());

        if (employee.hasAnyPermission()) {
            System.out.printf("%-20s : %s%n%n", "Permissions", employee.getPermissions());

            System.out.println("Access:");

            if (employee.hasAllPermissions()) {
                System.out.println("- Full Access.");
            } else {
                List<Permission> employeePermissions = PermissionUtils.getEmployeePermissions(employee);

                for (Permission permission : employeePermissions) {
                    System.out.println("- " + permission.getDisplayName() + ".");
                }
            }

        } else {
            System.out.println("This Employee Does Not Have Any Access Permissions On The System.");
        }
    }
}
