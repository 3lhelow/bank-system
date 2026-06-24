package org.bank.system.service;

import org.bank.system.model.Client;

import java.util.List;
import java.util.Optional;

import static org.bank.system.config.ApplicationContext.*;

public class TransactionsService {

    ClientService service = new ClientService();

    private enum TransactionType {
        DEPOSIT,
        WITHDRAW
    }

    private double processTransaction(double amount, String accountNumber, TransactionType type) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than zero");
            return -1;
        }

        Optional<Client> clientOptional = service.findClientById(accountNumber);

        if (clientOptional.isEmpty()) {
            System.out.println("Client with account number (" + accountNumber + ") not found!");
            return -1;
        }

        Client client = clientOptional.get();

        if (type == TransactionType.WITHDRAW && amount > client.accountBalance) {
            System.out.println("Insufficient balance");
            return -1;
        }

        double newBalance = calculateNewBalance(client.accountBalance, amount, type);

        List<String> clientList = FILE_HANDLING.loadDataToList(PATH);
        int clientIndex = service.findClientIndexById(clientList, accountNumber);

        client.accountBalance = newBalance;
        String updatedData = CONSOLE_INPUT.collectData(client);
        clientList.set(clientIndex, updatedData);

        FILE_HANDLING.reWriteFile(PATH, clientList);

        String operationName = (type == TransactionType.DEPOSIT) ? "Deposit" : "Withdrawal";
        System.out.println(operationName + " successful. New balance: " + client.accountBalance);

        return client.accountBalance;
    }

    private double calculateNewBalance(double currentBalance, double amount, TransactionType type) {
        if (type == TransactionType.DEPOSIT) {
            return currentBalance + amount;
        } else {
            return currentBalance - amount;
        }
    }

    public double deposit(double amount, String accountNumber) {
        return processTransaction(amount, accountNumber, TransactionType.DEPOSIT);
    }

    public double withdraw(double amount, String accountNumber) {
        return processTransaction(amount, accountNumber, TransactionType.WITHDRAW);
    }

}
