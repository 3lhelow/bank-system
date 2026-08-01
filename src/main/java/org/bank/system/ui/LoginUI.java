package org.bank.system.ui;

import org.bank.system.security.Authentication;

import static org.bank.system.config.ApplicationContext.SCANNER;

public class LoginUI extends BaseMenu {

    private final Authentication AUTH = new Authentication();

    public void loginScreen() {
        while (true) {
            clearScreen();
            printMenuHeader("Login Screen");

            String employeeId = readEmployeeId();
            String employeePassword = readPassword();

            if (AUTH.validateCredentials(employeeId, employeePassword)) {
                return;
            }

            System.out.println("\nInvalid ID or Password. Please try again.");
            pauseScreen();
        }
    }

    private void pauseScreen() {
        System.out.print("Enter to continue...");
        SCANNER.nextLine();
    }

    private String readEmployeeId() {
        System.out.print("Enter ID: ");
        return SCANNER.nextLine().trim();
    }

    private String readPassword() {
        System.out.print("Enter Password: ");
        char[] password = System.console().readPassword();
        return new String(password);
    }

}
