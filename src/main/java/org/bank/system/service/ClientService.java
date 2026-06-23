package org.bank.system.service;

import org.bank.system.model.Client;

import static org.bank.system.config.ApplicationContext.*;

public class ClientService {

    private final Client client = new Client();

    public void addClients() {
        String addMore;

        do {
            System.out.println("\nAdding New Client...\n");
            addNewClient();
            System.out.print("Client added successfully. Do you want to add another client? ");
            addMore = SCANNER.nextLine();
        } while (addMore.equalsIgnoreCase("y") || addMore.equalsIgnoreCase("yes"));
    }

    public void addNewClient() {
        Client clientData = CONSOLE_INPUT.clientRecord();
        addDataToFile(PATH, CONSOLE_INPUT.collectData(clientData, SEPARATOR));
    }

    public void addDataToFile(String fileName, String clientData) {
        FILE_HANDLING.createFile(fileName);
        FILE_HANDLING.writeToFile(fileName, clientData);
    }

    public void readDataFromFile() {
        System.out.println("\nFile Content:");
        System.out.println(FILE_HANDLING.readFile(PATH));
    }


}
