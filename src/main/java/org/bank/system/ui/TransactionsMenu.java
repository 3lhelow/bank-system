package org.bank.system.ui;

import org.bank.system.config.ApplicationContext;
import org.bank.system.logger.Logger;
import org.bank.system.model.Client;
import org.bank.system.service.ClientService;
import org.bank.system.service.TransactionType;
import org.bank.system.service.TransactionsService;
import org.bank.system.util.ClientMapper;
import org.bank.system.util.ValidationUtil;

import java.util.List;

import static org.bank.system.config.ApplicationContext.*;

public class TransactionsMenu extends BaseMenu {

    private final TransactionsService TRANSACTIONS_SERVICE = new TransactionsService();
    private final ClientService CLIENT_SERVICE = new ClientService();

    private void showTransactionsMenu() {
        String[] items = {
                "[1] Deposit.",
                "[2] Withdraw.",
                "[3] Total Balance.",
                "[4] Transfer",
                "[5] Transfer Log",
                "[6] Main Menu."
        };

        printMenuItems(items);
    }

    public void start() {
        while (true) {
            showScreenHeader("Transactions Menu Screen");
            showTransactionsMenu();

            int choice = readMenuChoice("What would you like to do? [1-6]: ", 1, 6);

            switch (choice) {
                case 1:
                    showScreenHeader("Deposit Screen");
                    processTransaction(TransactionType.DEPOSIT);
                    break;

                case 2:
                    showScreenHeader("Withdraw Screen");
                    processTransaction(TransactionType.WITHDRAW);
                    break;

                case 3:
                    showScreenHeader("Total Balances Screen");
                    printClientsBalances();
                    break;

                case 4:
                    showScreenHeader("Transfer Screen");
                    processTransfer();
                    break;

                case 5:
                    displayTransferLogsScreen();
                    break;

                case 6:
                    return;
            }

            System.out.print("\nPress Enter to return to Transactions Menu...");
            SCANNER.nextLine();
        }
    }

    private void showScreenHeader(String title) {
        clearScreen();
        printMenuHeader(title);
    }

    private void processTransaction(TransactionType type) {
        String accountNumber = CONSOLE_INPUT.readString("Enter Account Number: ");

        if (!displayClientInfo(accountNumber)) {
            return;
        }

        double amount = CONSOLE_INPUT.readDouble("\nEnter Amount: ");

        switch (type) {
            case DEPOSIT -> TRANSACTIONS_SERVICE.deposit(amount, accountNumber);

            case WITHDRAW -> TRANSACTIONS_SERVICE.withdraw(amount, accountNumber);
        }
    }

    private boolean displayClientInfo(String accountNumber) {
        var client = CLIENT_SERVICE.findById(accountNumber);

        if (client.isEmpty()) {
            System.out.println("Client with account number (" + accountNumber + ") not found!");
            return false;
        }

        ConsolePrinter.printClientRecord(client.get());
        return true;
    }

    private void printClientsBalances() {
        List<String> dataList = FILE_HANDLING.loadDataToList(CLIENT_DATA);

        double totalBalances = 0;

        System.out.printf("%-89s%n", "-".repeat(88));

        System.out.printf(
                "| %-5s | %-20s | %-35s | %-15s |%n",
                "Id",
                "Account Number",
                "Client Name",
                "Balance"
        );

        System.out.printf("%-89s%n", "-".repeat(88));

        int id = 1;

        for (String clientStr : dataList) {

            Client client = ClientMapper.toClient(clientStr);

            System.out.printf(
                    "| %-5d | %-20s | %-35s | %-15.2f |%n",
                    id++,
                    client.accountNumber,
                    client.name,
                    client.accountBalance
            );

            totalBalances += client.accountBalance;
        }

        System.out.printf("%-89s%n", "-".repeat(88));

        System.out.printf(
                "%70s %,.2f%n",
                " ", totalBalances
        );
    }

    private void processTransfer() {
        String from = getValidAccount("Account Number To Transfer from: ", "Sender Client Card");
        if (from == null) return;

        String to = getValidAccount("Account Number To Transfer to: ", "Receiver Client Card");
        if (to == null) return;

        double amount = CONSOLE_INPUT.readDouble("Transfer Amount: ");

        String message = "Are you sure you want to perform this operation (y/n)? ";
        boolean confirmation = ValidationUtil.getYesNoConfirmation(message);

        if (confirmation) {
            try {
                TRANSACTIONS_SERVICE.transfer(from, to, amount);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        } else {
            System.out.println("\nOperation canceled successfully.");
        }
    }

    private String getValidAccount(String inputMessage, String cardHeader) {
        String accountNumber = CONSOLE_INPUT.readString(inputMessage);

        if (!CLIENT_SERVICE.existsById(accountNumber)) {
            System.out.println("Account not found.");
            return null;
        }

        printClientCard(cardHeader, accountNumber);
        return accountNumber;
    }

    private void printClientCard(String headerTitle, String accountNumber) {
        System.out.println("\n" + headerTitle + ":");

        System.out.println("-".repeat(30));
        displayClientInfo(accountNumber);
        System.out.println("-".repeat(30) + "\n");
    }

    private void displayTransferLogsScreen() {
        clearScreen();
        printSessionInfo();
        LoggerTablePrinter.printTransferLogs(
                Logger.getRecordData(TRANSFER_LOGGER, Logger.TRANSFER_REGEX)
        );
    }

}
