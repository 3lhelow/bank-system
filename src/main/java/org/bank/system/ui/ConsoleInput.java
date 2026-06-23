package org.bank.system.ui;

import org.bank.system.model.Client;
import org.bank.system.util.ValidationUtil;

import java.util.Scanner;

public class ConsoleInput {

    private static final Scanner SCANNER = new Scanner(System.in);
    static final String SEPARATOR = "#//#";

    private static String clientInput(String message) {
        String input;

        do {
            System.out.print(message);
            input = SCANNER.nextLine();
        } while (input.isEmpty());

        return input;
    }

    private int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                int numberInput = Integer.parseInt(SCANNER.nextLine());

                if (ValidationUtil.validateNumber(numberInput)) {
                    return numberInput;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid Number");
            }
        }
    }

    private double readDouble(String message) {
        while (true) {
            try {
                System.out.print(message);
                double numberInput = Double.parseDouble(SCANNER.nextLine());

                if (ValidationUtil.validateNumber(numberInput)) {
                    return numberInput;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid Number");
            }
        }
    }

    public Client clientRecord() {
        Client data = new Client();

        data.accountNumber = clientInput("Enter Account Number: ");
        data.pinCode = readInt("Enter Pin Code: ");
        data.name = clientInput("Enter Your Name: ");
        data.phone = clientInput("Enter Your Phone: ");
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

    public Client convertLineToData(String data, String separator) {
        String[] splitData = data.split(separator);

        if (splitData.length != 5) {
            throw new IllegalArgumentException("Invalid Record");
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
