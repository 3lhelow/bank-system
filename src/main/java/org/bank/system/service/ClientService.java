package org.bank.system.service;

import org.bank.system.model.Client;
import org.bank.system.util.ValidationUtil;

import java.util.List;
import java.util.Optional;

import static org.bank.system.config.ApplicationContext.*;

public class ClientService {

    private final Client client = new Client();

    public void addClients() {
        while (true) {
            System.out.println("\nAdding New Client...\n");
            addNewClient();

            String message = "Client added successfully. Do you want to add another client? ";
            if (!ValidationUtil.getYesNoConfirmation(message)) {
                return;
            }
        }
    }

    public void addNewClient() {
        Client Client = CONSOLE_INPUT.clientRecord();
        addDataToFile(PATH, CONSOLE_INPUT.collectData(Client, SEPARATOR));
    }

    public void addDataToFile(String fileName, String Client) {
        FILE_HANDLING.createFile(fileName);
        FILE_HANDLING.writeToFile(fileName, Client);
    }

    public void readDataFromFile() {
        System.out.println("\nFile Content:");
        System.out.println(FILE_HANDLING.readFile(PATH));
    }

    public Optional<Client> findClientById(String id) {
        List<String> clientList = FILE_HANDLING.loadDataToList(PATH);

        for (String client : clientList) {
            Client Client = CONSOLE_INPUT.convertLineToData(client, SEPARATOR);

            if (id.equals(Client.accountNumber)) {
                return Optional.of(Client);
            }

        }

        return Optional.empty();
    }

    public int findClientIndexById(List<String> clientList, String accountNumber) {
        if (clientList == null || accountNumber == null) {
            return -1;
        }

        int listSize = clientList.size();

        for (int i = 0; i < listSize; i++) {
            String currentClient = clientList.get(i);
            Client Client = CONSOLE_INPUT.convertLineToData(currentClient, SEPARATOR);

            if (Client.accountNumber.equals(accountNumber)) {
                return i;
            }
        }

        return -1;
    }

    public boolean confirmAction(String operation) {
        String message = "Are you sure you want to " + operation + " this (y/yes)-(n/no)? ";
        return ValidationUtil.getYesNoConfirmation(message);
    }

    public void deleteClientById(String id) {
        List<String> ClientList = FILE_HANDLING.loadDataToList(PATH);

        int clientIndexById = findClientIndexById(ClientList, id);

        if (clientIndexById == -1) {
            System.out.println("Client with account number (" + id + ") not found!");
            return;
        }

        Client Client = CONSOLE_INPUT.convertLineToData(ClientList.get(clientIndexById), SEPARATOR);
        CONSOLE_INPUT.printClientRecord(Client);

        if (!confirmAction("delete")) {
            System.out.println("Delete operation cancelled.");
            return;
        }

        ClientList.remove(clientIndexById);

        FILE_HANDLING.reWriteFile(PATH, ClientList);

        System.out.println("Client deleted successfully.");
    }

    public void updateClientById(String id) {
        List<String> loadDataToList = FILE_HANDLING.loadDataToList(PATH);

        int clientIndexById = findClientIndexById(loadDataToList, id);

        if (clientIndexById == -1) {
            System.out.println("Client with account number (" + id + ") not found!");
            return;
        }

        Client Client = CONSOLE_INPUT.convertLineToData(loadDataToList.get(clientIndexById), SEPARATOR);
        CONSOLE_INPUT.printClientRecord(Client);

        if (!confirmAction("update")) {
            System.out.println("update operation cancelled.");
            return;
        }

        Client clientRecord = CONSOLE_INPUT.clientRecordUpdate();
        clientRecord.accountNumber = id;
        loadDataToList.set(clientIndexById, CONSOLE_INPUT.collectData(clientRecord, SEPARATOR));

        FILE_HANDLING.reWriteFile(PATH, loadDataToList);
        System.out.println("Client updated successfully.");
    }

}
