package org.bank.system.util;

import static org.bank.system.config.ApplicationContext.SCANNER;

public class ValidationUtil {

    public static boolean validateNumber(Number number) {
        if (number == null) {
            return false;
        }

        return number.doubleValue() > 0;
    }

    public static boolean validateNumber(int number, int minValue, int maxValue) {
        return number >= minValue && number <= maxValue;
    }

    public static boolean validatePhoneNumber(String phoneNumber) {
        if (phoneNumber == null) {
            return false;
        }

        return phoneNumber.trim().matches("^01[0125][0-9]{8}$");
    }

    public static boolean getYesNoConfirmation(String promptMessage) {
        while (true) {
            System.out.print(promptMessage);
            String input = SCANNER.nextLine().trim();

            if (input.equalsIgnoreCase("y") || input.equalsIgnoreCase("yes")) {
                return true;
            }

            if (input.equalsIgnoreCase("n") || input.equalsIgnoreCase("no")) {
                return false;
            }

            System.out.println("Invalid input! Please enter (y/yes) or (n/no).");
        }
    }

}
