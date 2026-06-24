package org.bank.system.ui;

import org.bank.system.model.Client;
import org.bank.system.util.ValidationUtil;

import static org.bank.system.config.ApplicationContext.*;

public class ConsoleInput {

    public String clientInput(String message) {
        String input;

        do {
            System.out.print(message);
            input = SCANNER.nextLine();
        } while (input.trim().isEmpty());

        return input.trim();
    }

    private int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                int numberInput = Integer.parseInt(SCANNER.nextLine().trim());

                if (ValidationUtil.validateNumber(numberInput)) {
                    return numberInput;
                }
                System.out.println("Number is out of allowed range.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid Number");
            }
        }
    }

    public double readDouble(String message) {
        while (true) {
            try {
                System.out.print(message);
                double numberInput = Double.parseDouble(SCANNER.nextLine().trim());

                if (ValidationUtil.validateNumber(numberInput)) {
                    return numberInput;
                }
                System.out.println("Number is out of allowed range.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid Number");
            }
        }
    }

    private String readPhoneNumber(String message) {
        while (true) {
            String phoneNumber = clientInput(message);

            if (ValidationUtil.validatePhoneNumber(phoneNumber)) {
                return phoneNumber;
            }

            System.out.println("Invalid phone number! Must be 11 digits starting with 0.");
        }
    }

    public Client clientRecord() {
        Client data = new Client();

        data.accountNumber = clientInput("Enter Account Number: ");
        data.pinCode = readInt("Enter Pin Code: ");
        data.name = clientInput("Enter Your Name: ");
        data.phone = readPhoneNumber("Enter Your Phone with 11 digits: ");
        data.accountBalance = readDouble("Enter Your Account Balance: ");

        return data;
    }

    public Client clientRecordUpdate(String accountNumber) {
        Client data = new Client();

        data.accountNumber = accountNumber;
        data.pinCode = readInt("Enter Pin Code: ");
        data.name = clientInput("Enter Your Name: ");
        data.phone = readPhoneNumber("Enter Your Phone: ");
        data.accountBalance = readDouble("Enter Your Account Balance: ");

        return data;
    }

    public String collectData(Client data) {
        return data.accountNumber + SEPARATOR +
                data.pinCode + SEPARATOR +
                data.name + SEPARATOR +
                data.phone + SEPARATOR +
                data.accountBalance + SEPARATOR;
    }

    public void printClientRecord(Client data) {
        System.out.printf("%-20s : %s%n", "Account Number", data.accountNumber);
        System.out.printf("%-20s : %s%n", "Pin Code", data.pinCode);
        System.out.printf("%-20s : %s%n", "Name", data.name);
        System.out.printf("%-20s : %s%n", "Phone", data.phone);
        System.out.printf("%-20s : %.2f%n", "Account Balance", data.accountBalance);
    }

    public Client convertLineToData(String data) {
        String[] splitData = data.split(SEPARATOR);

        if (splitData.length != 5) {
            throw new IllegalArgumentException(
                    "Invalid record. Expected 5 fields, but found " + splitData.length +
                            ", corrupted client records " + data
            );
        }

        Client clientData = new Client();

        clientData.accountNumber = splitData[0];
        clientData.pinCode = Integer.parseInt(splitData[1]);
        clientData.name = splitData[2];
        clientData.phone = splitData[3];
        clientData.accountBalance = Double.parseDouble(splitData[4]);

        return clientData;
    }

}
