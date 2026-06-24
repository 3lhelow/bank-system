package org.bank.system.service;

import org.bank.system.model.Client;

import java.util.List;
import java.util.Optional;

import static org.bank.system.config.ApplicationContext.*;

public class TransactionsService {

    ClientService service = new ClientService();

    public double deposit(double amount, String accountNumber) {
        List<String> loadDataToList = FILE_HANDLING.loadDataToList(PATH);
        int clientIndex = service.findClientIndexById(loadDataToList, accountNumber);

        if (clientIndex == -1) {
            System.out.println("Client with account number (" + accountNumber + ") not found!");
            return -1;
        }

        String client = loadDataToList.get(clientIndex);
        Client clientData = CONSOLE_INPUT.convertLineToData(client);
        clientData.accountBalance += amount;

        loadDataToList.set(clientIndex, CONSOLE_INPUT.collectData(clientData));

        FILE_HANDLING.reWriteFile(PATH, loadDataToList);
        System.out.println("Client updated successfully.");

        return clientData.accountBalance;
    }

    public double withdraw(double amount, String accountNumber) {
        if (!checkBalance(amount, accountNumber)) {
            System.out.println("Insufficient balance");
            return -1;
        }
        return deposit(-amount, accountNumber);
    }

    private Optional<Client> getSpecificClient(String accountNumber) {
        List<String> loadDataToList = FILE_HANDLING.loadDataToList(PATH);
        int clientIndex = service.findClientIndexById(loadDataToList, accountNumber);

        if (clientIndex == -1) {
            System.out.println("Client with account number (" + accountNumber + ") not found!");
            return Optional.empty();
        }

        String client = loadDataToList.get(clientIndex);
        Client convertLineToData = CONSOLE_INPUT.convertLineToData(client);

        return Optional.of(convertLineToData);
    }

    private boolean checkBalance(double amount, String accountNumber) {
        var clientData = getSpecificClient(accountNumber);

        return clientData
                .filter(client -> amount <= client.accountBalance)
                .isPresent();
    }


}
