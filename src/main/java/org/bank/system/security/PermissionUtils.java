package org.bank.system.security;

import org.bank.system.model.Employee;

import java.util.ArrayList;
import java.util.List;

public class PermissionUtils {

    private PermissionUtils() {}

    public static List<Permission> getEmployeePermissions(Employee employee) {
        if (employee.hasAllPermissions()) return List.of(Permission.values());

        List<Permission> permissions = new ArrayList<>();

        for (Permission permission : Permission.values()) {
            if (employee.hasPermissions(permission)) {
                permissions.add(permission);
            }
        }

        return permissions;
    }

}
