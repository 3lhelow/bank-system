package org.bank.system.ui;

import org.bank.system.model.Client;
import org.bank.system.util.ClientMapper;

import java.util.List;

import static org.bank.system.config.ApplicationContext.*;

public class ClientTablePrinter {

    public static void printHeader() {
        long lines = FILE_HANDLING.fileLines(CLIENT_DATA);

        System.out.printf("%70s%n",
                "Client List (" + lines + ") Client(s).");
    }

    public static void printTable() {
        System.out.println("-".repeat(124));

        System.out.printf("| %-5s | %-20s | %-10s | %-35s | %-20s | %-15s |%n",
                "Id",
                "Account Number",
                "Pin Code",
                "Client Name",
                "Phone",
                "Balance");

        System.out.println("-".repeat(124));
    }

    public static void printTableContent() {
        List<String> clientDataList = FILE_HANDLING.loadDataToList(CLIENT_DATA);

        int id = 1;

        for (String client : clientDataList) {
            Client clientData = ClientMapper.toClient(client);

            System.out.printf("| %-5s | %-20s | %-10s | %-35s | %-20s | %-15s |%n",
                    id++,
                    clientData.accountNumber,
                    clientData.pinCode,
                    clientData.name,
                    clientData.phone,
                    clientData.accountBalance);
        }

        System.out.println("-".repeat(124));
    }

}
