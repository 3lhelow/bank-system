package org.bank.system.service;

import org.bank.system.model.Client;
import org.bank.system.util.ClientMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.bank.system.config.ApplicationContext.CLIENT_DATA;
import static org.bank.system.config.ApplicationContext.FILE_HANDLING;

public class ClientService implements CRUD<Client, String> {

    @Override
    public Client create(Client client) {
        if (client == null) {
            throw new IllegalArgumentException("Client cannot be null.");
        }

        if (client.accountNumber == null || client.accountNumber.isBlank()) {
            throw new IllegalArgumentException("Client account number cannot be null or blank.");
        }

        if (existsById(client.accountNumber)) {
            throw new IllegalArgumentException("Client with account number '" + client.accountNumber + "' already exists.");
        }

        FILE_HANDLING.writeToFile(CLIENT_DATA, ClientMapper.toLine(client));
        return client;
    }

    @Override
    public Optional<Client> findById(String accountNumber) {
        if (accountNumber == null || accountNumber.isBlank()) {
            return Optional.empty();
        }

        List<String> clientList = loadClientRecords();

        for (String line : clientList) {
            Client client = ClientMapper.toClient(line);

            if (accountNumber.equals(client.accountNumber)) {
                return Optional.of(client);
            }
        }

        return Optional.empty();
    }

    public List<Client> findAll() {
        List<String> clientRecords = loadClientRecords();
        List<Client> clients = new ArrayList<>();

        for (String record : clientRecords) {
            if (!record.isBlank()) {
                clients.add(ClientMapper.toClient(record));
            }
        }
        return clients;
    }

    @Override
    public boolean update(String accountNumber, Client updatedClient) {
        if (accountNumber == null || accountNumber.isBlank() || updatedClient == null) {
            return false;
        }

        List<String> clientList = loadClientRecords();
        int targetIndex = findClientIndexById(clientList, accountNumber);

        if (targetIndex == -1) {
            return false;
        }

        updatedClient.accountNumber = accountNumber;
        clientList.set(targetIndex, ClientMapper.toLine(updatedClient));
        saveClientRecords(clientList);

        return true;
    }

    @Override
    public boolean deleteById(String accountNumber) {
        if (accountNumber == null || accountNumber.isBlank()) {
            return false;
        }

        List<String> clientList = loadClientRecords();
        int targetIndex = findClientIndexById(clientList, accountNumber);

        if (targetIndex == -1) {
            return false;
        }

        clientList.remove(targetIndex);
        saveClientRecords(clientList);

        return true;
    }

    private boolean existsById(String accountNumber) {
        return findById(accountNumber).isPresent();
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

    private List<String> loadClientRecords() {
        return FILE_HANDLING.loadDataToList(CLIENT_DATA);
    }

    private void saveClientRecords(List<String> clientRecords) {
        FILE_HANDLING.reWriteFile(CLIENT_DATA, clientRecords);
    }

}
