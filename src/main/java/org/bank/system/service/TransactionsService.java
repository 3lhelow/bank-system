package org.bank.system.service;

import org.bank.system.config.ApplicationContext;
import org.bank.system.logger.Logger;
import org.bank.system.model.Client;
import org.bank.system.util.ClientMapper;

import java.util.List;
import java.util.Optional;

import static org.bank.system.config.ApplicationContext.CLIENT_DATA;
import static org.bank.system.config.ApplicationContext.FILE_HANDLING;

public class TransactionsService {

    private final ClientService service;

    public TransactionsService() {
        this.service = new ClientService();
    }

    private void processTransaction(double amount, String accountNumber, TransactionType type) {
        if (accountNumber == null || accountNumber.isBlank()) {
            System.out.println("Account number cannot be empty");
            return;
        }

        if (amount <= 0) {
            System.out.println("Amount must be greater than zero");
            return;
        }

        List<String> clientList = FILE_HANDLING.loadDataToList(CLIENT_DATA);
        int clientIndex = service.findClientIndexById(clientList, accountNumber);

        if (clientIndex == -1) {
            System.out.println("Client with account number (" + accountNumber + ") not found!");
            return;
        }

        String clientStr = clientList.get(clientIndex);
        Client client = ClientMapper.toClient(clientStr);

        if (type == TransactionType.WITHDRAW && amount > client.accountBalance) {
            System.out.println("Insufficient balance");
            return;
        }

        client.accountBalance = calculateNewBalance(client.accountBalance, amount, type);

        saveClient(clientList, clientIndex, client);

        System.out.printf(
                "%s successful. New balance: %,.2f%n",
                getOperationName(type),
                client.accountBalance
        );
    }

    private void saveClient(List<String> clientList, int clientIndex, Client client) {
        String updatedData = ClientMapper.toLine(client);
        clientList.set(clientIndex, updatedData);
        FILE_HANDLING.reWriteFile(CLIENT_DATA, clientList);
    }

    private String getOperationName(TransactionType type) {
        return type == TransactionType.DEPOSIT ? "Deposit" : "Withdrawal";
    }

    private double calculateNewBalance(double currentBalance, double amount, TransactionType type) {
        return type == TransactionType.DEPOSIT ? currentBalance + amount : currentBalance - amount;
    }

    public void deposit(double amount, String accountNumber) {
        processTransaction(amount, accountNumber, TransactionType.DEPOSIT);
    }

    public void withdraw(double amount, String accountNumber) {
        processTransaction(amount, accountNumber, TransactionType.WITHDRAW);
    }

    public void transfer(String fromID, String toID, double amount) {
        if (fromID.equals(toID)) {
            throw new IllegalArgumentException("Cannot transfer money to the same account.");
        }

        Optional<Client> fromOpt = service.findById(fromID);
        Optional<Client> toOpt = service.findById(toID);

        if (fromOpt.isEmpty()) {
            throw new IllegalArgumentException("Sender account not found (ID: " + fromID + ").");
        }

        if (toOpt.isEmpty()){
            throw new IllegalArgumentException("Receiver account not found (ID: " + toID + ").");
        }

        Client from = fromOpt.get();
        Client to = toOpt.get();

        if (amount > from.accountBalance) {
            throw new IllegalArgumentException("Insufficient balance. Available: " + from.accountBalance);
        }

        this.withdraw(amount, from.accountNumber);
        this.deposit(amount, to.accountNumber);

        Logger.logTransfer(ApplicationContext.TRANSFER_LOGGER, amount, from, to, ApplicationContext.LOGGED_IN_EMPLOYEE);

        System.out.println("Transfer completed successfully!");
    }

}
