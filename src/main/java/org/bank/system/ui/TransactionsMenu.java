package org.bank.system.ui;

import org.bank.system.service.TransactionType;
import org.bank.system.service.TransactionsService;

import static org.bank.system.config.ApplicationContext.CONSOLE_INPUT;

public class TransactionsMenu extends BaseMenu {

    private final TransactionsService TRANSACTIONS_SERVICE = new TransactionsService();
    private final MainMenu MAIN_MENU = new MainMenu();

    private void showTransactionsMenu() {
        String[] items = {
                "[1] Deposit.",
                "[2] Withdraw.",
                "[3] Total Balance.",
                "[4] Main Menu."
        };

        printMenuItems(items);
    }

    public void start() {
        clearScreen();
        printMenuHeader("Transactions Menu Screen");
        showTransactionsMenu();

        int choice = readMenuChoice("What would you like to do? [1-4]: ", 1, 4);

        switch (choice) {
            case 1:
                clearScreen();
                processTransaction(TransactionType.DEPOSIT);
                break;

            case 2:
                clearScreen();
                processTransaction(TransactionType.WITHDRAW);
                break;

            case 3:
                clearScreen();
                System.out.println("Total Balances: " + TRANSACTIONS_SERVICE.totalBalances());
                break;

            case 4:
                clearScreen();
                MAIN_MENU.start();
                break;
        }
    }

    private void processTransaction(TransactionType type) {
        String accountNumber = CONSOLE_INPUT.clientInput("Enter Account Number: ");
        double amount = CONSOLE_INPUT.readDouble("Enter Amount: ");

        switch (type) {
            case DEPOSIT -> TRANSACTIONS_SERVICE.deposit(amount, accountNumber);

            case WITHDRAW -> TRANSACTIONS_SERVICE.withdraw(amount, accountNumber);
        }
    }

}
