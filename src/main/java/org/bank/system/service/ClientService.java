package org.bank.system.service;

import org.bank.system.model.Client;
import org.bank.system.ui.ConsolePrinter;
import org.bank.system.util.ClientMapper;
import org.bank.system.util.ValidationUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.bank.system.config.ApplicationContext.*;

public class ClientService implements CRUD<Client, String> {

    @Override
    public Client create(Client client) {
        if (client == null || client.accountNumber == null) {
            throw new IllegalArgumentException("Client data cannot be null");
        }

        if (existsById(client.accountNumber)) {
            throw new IllegalArgumentException("Client with account number " + client.accountNumber + " already exists.");
        }

        FILE_HANDLING.createFile(CLIENT_DATA);
        FILE_HANDLING.writeToFile(CLIENT_DATA, ClientMapper.toLine(client));
        return client;
    }

    private boolean existsById(String accountNumber) {
        return findById(accountNumber).isPresent();
    }

    @Override
    public Optional<Client> findById(String accountNumber) {
        if (accountNumber == null || accountNumber.isBlank()) {
            return Optional.empty();
        }

        List<String> clientList = FILE_HANDLING.loadDataToList(CLIENT_DATA);

        for (String line : clientList) {
            Client client = ClientMapper.toClient(line);

            if (accountNumber.equals(client.accountNumber)) {
                return Optional.of(client);
            }
        }

        return Optional.empty();
    }

    public List<Client> findAll() {
        List<String> clientLines = FILE_HANDLING.loadDataToList(CLIENT_DATA);
        List<Client> clients = new ArrayList<>();

        for (String line : clientLines) {
            if (!line.isBlank()) {
                clients.add(ClientMapper.toClient(line));
            }
        }
        return clients;
    }

    @Override
    public boolean update(String accountNumber, Client updatedClient) {
        if (accountNumber == null || accountNumber.isBlank() || updatedClient == null) {
            return false;
        }

        List<String> clientList = FILE_HANDLING.loadDataToList(CLIENT_DATA);
        int targetIndex = findClientIndexById(clientList, accountNumber);

        if (targetIndex == -1) {
            return false;
        }

        updatedClient.accountNumber = accountNumber;
        clientList.set(targetIndex, ClientMapper.toLine(updatedClient));
        FILE_HANDLING.reWriteFile(CLIENT_DATA, clientList);

        return true;
    }

    @Override
    public boolean deleteById(String accountNumber) {
        if (accountNumber == null || accountNumber.isBlank()) {
            return false;
        }

        List<String> clientList = FILE_HANDLING.loadDataToList(CLIENT_DATA);
        int targetIndex = findClientIndexById(clientList, accountNumber);

        if (targetIndex == -1) {
            return false;
        }

        clientList.remove(targetIndex);
        FILE_HANDLING.reWriteFile(CLIENT_DATA, clientList);

        return true;
    }

    public int findClientIndexById(List<String> clientList, String accountNumber) {
        if (clientList == null || clientList.isEmpty() ||
                accountNumber == null || accountNumber.isBlank()) {
            return -1;
        }

        int listSize = clientList.size();

        for (int i = 0; i < listSize; i++) {
            String currentClient = clientList.get(i);
            Client client = ClientMapper.toClient(currentClient);

            if (client.accountNumber.equals(accountNumber)) {
                return i;
            }
        }

        return -1;
    }

}
