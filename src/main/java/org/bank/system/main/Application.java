package org.bank.system.main;

import org.bank.system.model.Employee;
import org.bank.system.security.PasswordEncryptionUtils;
import org.bank.system.service.EmployeeService;
import org.bank.system.ui.MainMenuUI;

import java.util.List;

public class Application {

    public static void main(String[] args) {

        while (true) {

            MainMenuUI dashboard = new MainMenuUI();

            dashboard.start();

        }

//        passwordMigration();
//
//        System.out.println(PasswordEncryptionUtils.decrypt("ENC:rcuuyqtf"));

    }

    private static void passwordMigration() {
        EmployeeService service = new EmployeeService();

        List<Employee> all = service.findAll();

        for (Employee employee : all) {
            String employeeId = employee.getId();

            if (service.isAdmin(employeeId)) {
                continue;
            }

            String employeePassword = employee.getPassword();

            String encryption = PasswordEncryptionUtils.encryption(employeePassword);

            employee.setPassword(encryption);

            service.update(employeeId, employee);

        }

        System.out.println(PasswordEncryptionUtils.encryption("admin"));
    }

}