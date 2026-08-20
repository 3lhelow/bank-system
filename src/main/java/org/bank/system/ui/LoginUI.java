package org.bank.system.ui;

import org.bank.system.security.Authentication;

import static org.bank.system.config.ApplicationContext.SCANNER;

public class LoginUI extends BaseMenu {

    private final Authentication AUTH = new Authentication();

    public void loginScreen() {
        int attemptsCount = 0;
        int maxAttempts = 3;

        clearScreen();
        printMenuHeader("Login Screen");

        do {
            String employeeId = readEmployeeId();
            String employeePassword = readPassword();

            if (AUTH.validateCredentials(employeeId, employeePassword)) {
                return;
            }

            attemptsCount++;
            System.out.println("\nInvalid ID or Password. Please try again.");

            if (attemptsCount < maxAttempts) {
                int remainingAttempts = maxAttempts - attemptsCount;
                System.out.println("You have " + remainingAttempts + " trial(s) left.\n");
            } else {
                System.out.println("Maximum login attempts reached. System lock out.");
            }

        } while (attemptsCount < maxAttempts);

        System.exit(0);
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
