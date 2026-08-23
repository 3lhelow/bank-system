package org.bank.system.security;

import org.bank.system.config.ApplicationContext;
import org.bank.system.logger.Logger;

import org.bank.system.model.Employee;
import org.bank.system.service.EmployeeService;

import java.util.Optional;

public class Authentication {

    private final EmployeeService employeeService = new EmployeeService();

    public boolean validateCredentials(String id, String password) {
        if (!isInputValid(id, password)) return false;

        Optional<Employee> optionalEmployee = employeeService.findById(id);

        Boolean employeeExist = optionalEmployee
                .map(emp -> PasswordEncryptionUtils.decrypt(emp.getPassword()).equals(password))
                .orElse(false);

        if (employeeExist) {
            ApplicationContext.LOGGED_IN_EMPLOYEE = optionalEmployee.get();
            Logger.logLogin(ApplicationContext.LOGIN_LOGGER, ApplicationContext.LOGGED_IN_EMPLOYEE);
        }

        return employeeExist;
    }

    private boolean isInputValid(String id, String password) {
        return id != null && !id.isBlank() &&
                password != null && !password.isBlank();
    }

}
