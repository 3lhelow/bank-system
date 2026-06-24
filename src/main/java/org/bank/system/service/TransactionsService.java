package org.bank.system.service;

import org.bank.system.model.Client;

import java.util.List;

import static org.bank.system.config.ApplicationContext.*;

public class TransactionsService {

    private final ClientService service;

    public TransactionsService() {
        this.service = new ClientService();
    }

    private double processTransaction(double amount, String accountNumber, TransactionType type) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than zero");
            return -1;
        }

        List<String> loadDataToList = FILE_HANDLING.loadDataToList(PATH);
        int clientIndex = service.findClientIndexById(loadDataToList, accountNumber);

        if (clientIndex == -1) {
            System.out.println("Client with account number (" + accountNumber + ") not found!");
            return -1;
        }

        String clientStr = loadDataToList.get(clientIndex);
        Client client = CONSOLE_INPUT.convertLineToData(clientStr);

        if (type == TransactionType.WITHDRAW && amount > client.accountBalance) {
            System.out.println("Insufficient balance");
            return -1;
        }

        client.accountBalance = calculateNewBalance(client.accountBalance, amount, type);

        saveClient(loadDataToList, clientIndex, client);

        System.out.println(getOperationName(type) + " successful. New balance: " + client.accountBalance);

        return client.accountBalance;
    }

    private void saveClient(List<String> clientList, int clientIndex, Client client) {
        String updatedData = CONSOLE_INPUT.collectData(client);
        clientList.set(clientIndex, updatedData);
        FILE_HANDLING.reWriteFile(PATH, clientList);
    }

    private String getOperationName(TransactionType type) {
        return type == TransactionType.DEPOSIT ? "Deposit" : "Withdrawal";
    }

    private double calculateNewBalance(double currentBalance, double amount, TransactionType type) {
        return type == TransactionType.DEPOSIT ? currentBalance + amount : currentBalance - amount;
    }

    public double deposit(double amount, String accountNumber) {
        return processTransaction(amount, accountNumber, TransactionType.DEPOSIT);
    }

    public double withdraw(double amount, String accountNumber) {
        return processTransaction(amount, accountNumber, TransactionType.WITHDRAW);
    }

    public double totalBalances() {
        List<String> dataList = FILE_HANDLING.loadDataToList(PATH);
        double total = 0;

        for (String client : dataList) {
            Client clientDate = CONSOLE_INPUT.convertLineToData(client);
            total += clientDate.accountBalance;
        }

        return total;
    }


}
