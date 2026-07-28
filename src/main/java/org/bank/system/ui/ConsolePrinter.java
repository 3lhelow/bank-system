package org.bank.system.ui;

import org.bank.system.model.Client;

public class ConsolePrinter {

    public static void printClientRecord(Client data) {
        System.out.printf("%-20s : %s%n", "Account Number", data.accountNumber);
        System.out.printf("%-20s : %s%n", "Pin Code", data.pinCode);
        System.out.printf("%-20s : %s%n", "Name", data.name);
        System.out.printf("%-20s : %s%n", "Phone", data.phone);
        System.out.printf("%-20s : %.2f%n", "Account Balance", data.accountBalance);
    }

}
