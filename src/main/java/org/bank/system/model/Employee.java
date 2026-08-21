package org.bank.system.model;

import org.bank.system.security.Permission;

import java.util.UUID;

public class Employee {

    private final String id;
    private String employeeName;
    private String password;
    private int permissions;

    public Employee() {
        this.id = UUID.randomUUID().toString().substring(0, 8);
    }

    public Employee(String employeeName, String password, int permissions) {
        this(
                UUID.randomUUID().toString().substring(0, 8),
                employeeName, password, permissions
        );
    }

    public Employee(String id, String employeeName, String password, int permissions) {
        this.id = id;
        this.employeeName = employeeName;
        this.password = password;
        this.permissions = permissions;
    }

    public boolean hasNoPermissions() {
        return this.permissions == 0;
    }

    public boolean hasAllPermissions() {
        return this.permissions == Permission.getAllPermissions();
    }

    public boolean hasAnyPermission() {
        return this.permissions != 0;
    }

    public boolean hasPermissions(Permission permission) {
        if (hasAllPermissions()) return true;
        return (this.permissions & permission.getValue()) == permission.getValue();
    }

    public void addPermission(Permission permission) {
        if (!hasAllPermissions()) {
            this.permissions |= permission.getValue();
        }
    }

    public void removePermission(Permission permission) {
        if (!hasAllPermissions()) {
            this.permissions &= ~permission.getValue();
        }
    }

    public String getId() {
        return id;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getPermissions() {
        return permissions;
    }

    public void setPermissions(int permissions) {
        this.permissions = permissions;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "employeeName='" + employeeName + '\'' +
                ", password='" + password + '\'' +
                ", permissions=" + permissions +
                '}';
    }
}
