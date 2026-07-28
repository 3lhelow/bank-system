package org.bank.system.security;

import org.bank.system.service.EmployeeService;

public class Authentication {

    private final EmployeeService employeeService = new EmployeeService();

    public boolean validateCredentials(String id, String password) {
        if (!isInputValid(id, password)) return false;

        return employeeService.findEmployee(id)
                .map(emp -> emp.getPassword().equals(password))
                .orElse(false);
    }

    private boolean isInputValid(String id, String password) {
        return id != null && !id.isBlank() &&
                password != null && !password.isBlank();
    }

}
