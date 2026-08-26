package org.bank.system.ui;

import org.bank.system.model.Client;
import org.bank.system.util.ValidationUtil;

import java.util.function.Function;

import static org.bank.system.config.ApplicationContext.SCANNER;

public class ConsoleInput {

    public String readRequiredString(String message) {
        String input;

        do {
            System.out.print(message);
            input = SCANNER.nextLine().trim();
        } while (input.isEmpty());

        return input;
    }

    public String readOptionalString(String message) {
        System.out.print(message);
        return SCANNER.nextLine().trim();
    }

    public String readPassword(String message) {
        System.out.print(message);
        char[] password = System.console().readPassword();
        return new String(password).trim();
    }

    public String readRequiredPassword(String message) {
        String password;

        do {
            password = readPassword(message);

            if (password.isBlank()) {
                System.out.println("Password cannot be empty, try again");
            }
        } while (password.isBlank());

        return password;
    }

    private <T extends Number> T readNumber(String message, Function<String, T> parser) {
        while (true) {
            try {
                System.out.print(message);
                T numberInput = parser.apply(SCANNER.nextLine().trim());

                if (ValidationUtil.validateNumber(numberInput)) {
                    return numberInput;
                }

                System.out.println("Number is out of allowed range.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid Number");
            }
        }
    }

    public int readInt(String message) {
        return readNumber(message, Integer::parseInt);
    }

    public double readDouble(String message) {
        return readNumber(message, Double::parseDouble);
    }

    private String readPhoneNumber(String message) {
        while (true) {
            String phoneNumber = readRequiredString(message);

            if (ValidationUtil.validatePhoneNumber(phoneNumber)) {
                return phoneNumber;
            }

            System.out.println("Invalid phone number! Must be 11 digits starting with 0.");
        }
    }

    public Client readClientRecord() {
        return readClientRecord(null);
    }

    /// read and update client data
    public Client readClientRecord(String existingAccountNumber) {
        Client client = new Client();

        client.accountNumber = (existingAccountNumber != null)
                ? existingAccountNumber
                : readRequiredString("Enter Account Number: ");

        client.pinCode = readInt("Enter Pin Code: ");
        client.name = readRequiredString("Enter Your Name: ");
        client.phone = readPhoneNumber("Enter Your Phone with 11 digits: ");
        client.accountBalance = readDouble("Enter Your Account Balance: ");

        return client;
    }

}
