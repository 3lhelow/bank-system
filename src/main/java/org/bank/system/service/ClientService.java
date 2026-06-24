package org.bank.system.service;

import org.bank.system.model.Client;
import org.bank.system.util.ValidationUtil;

import java.util.List;
import java.util.Optional;

import static org.bank.system.config.ApplicationContext.*;

public class ClientService {

    public void addClients() {
        while (true) {
            System.out.println("\nAdding New Client...\n");
            addNewClient();

            String message = "Client added successfully. Do you want to add another client (y-yes)/(n-no)? ";
            if (!ValidationUtil.getYesNoConfirmation(message)) {
                return;
            }
        }
    }

    public void addNewClient() {
        Client client = CONSOLE_INPUT.clientRecord();

        List<String> dataList = FILE_HANDLING.loadDataToList(PATH);

        while (clientExist(client.accountNumber, dataList)) {
            System.out.println("\nClient with " + client.accountNumber + " already exists, " +
                    "enter anther account number...");

            client.accountNumber = CONSOLE_INPUT.clientInput("Enter Account Number: ");
        }

        addDataToFile(PATH, CONSOLE_INPUT.collectData(client));
    }

    public void addDataToFile(String fileName, String Client) {
        FILE_HANDLING.createFile(fileName);
        FILE_HANDLING.writeToFile(fileName, Client);
    }

    private boolean clientExist(String accountNumber, List<String> dataList) {
        for (String client : dataList) {
            Client convertLineToData = CONSOLE_INPUT.convertLineToData(client);

            if (convertLineToData.accountNumber.equals(accountNumber)) {
                return true;
            }
        }

        return false;
    }

    public Optional<Client> findClientById(String id) {
        List<String> clientList = FILE_HANDLING.loadDataToList(PATH);

        for (String client : clientList) {
            Client Client = CONSOLE_INPUT.convertLineToData(client);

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
            Client client = CONSOLE_INPUT.convertLineToData(currentClient);

            if (client.accountNumber.equals(accountNumber)) {
                return i;
            }
        }

        return -1;
    }

    private boolean confirmAction(String operation) {
        String message = "Are you sure you want to " + operation + " this (y/yes)-(n/no)? ";
        return ValidationUtil.getYesNoConfirmation(message);
    }

    public void deleteClientById(String id) {
        List<String> clientList = FILE_HANDLING.loadDataToList(PATH);

        int targetIndex = getConfirmedClientIndex(clientList, id, "delete");

        if (targetIndex == -1) {
            return;
        }

        clientList.remove(targetIndex);
        FILE_HANDLING.reWriteFile(PATH, clientList);

        System.out.println("Client deleted successfully.");
    }

    public void updateClientById(String id) {
        List<String> loadDataToList = FILE_HANDLING.loadDataToList(PATH);

        int targetIndex = getConfirmedClientIndex(loadDataToList, id, "update");

        if (targetIndex == -1) {
            return;
        }

        Client clientRecord = CONSOLE_INPUT.clientRecordUpdate(id);
        loadDataToList.set(targetIndex, CONSOLE_INPUT.collectData(clientRecord));

        FILE_HANDLING.reWriteFile(PATH, loadDataToList);
        System.out.println("Client updated successfully.");
    }

    private int getConfirmedClientIndex(List<String> clientList, String id, String operation) {
        int clientIndexById = findClientIndexById(clientList, id);

        if (clientIndexById == -1) {
            System.out.println("Client with account number (" + id + ") not found!");
            return -1;
        }

        Client Client = CONSOLE_INPUT.convertLineToData(clientList.get(clientIndexById));
        CONSOLE_INPUT.printClientRecord(Client);

        if (!confirmAction(operation)) {
            System.out.println(operation + " operation cancelled.");
            return -1;
        }

        return clientIndexById;
    }

}
