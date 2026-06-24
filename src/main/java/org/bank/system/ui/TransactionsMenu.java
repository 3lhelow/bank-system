package org.bank.system.ui;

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
                double balance = CONSOLE_INPUT.readDouble("Enter Your Account Balance: ");
                String accountNumber = CONSOLE_INPUT.clientInput("Enter Account Number: ");
                TRANSACTIONS_SERVICE.deposit(balance, accountNumber);
                break;

            case 2:
                clearScreen();
                double balance2 = CONSOLE_INPUT.readDouble("Enter Your Account Balance: ");
                String accountNumber2 = CONSOLE_INPUT.clientInput("Enter Account Number: ");
                TRANSACTIONS_SERVICE.withdraw(balance2, accountNumber2);
                break;

            case 3:
                clearScreen();
                TRANSACTIONS_SERVICE.totalBalances();
                break;

            case 4:
                clearScreen();
                MAIN_MENU.start();
                break;
        }
    }

}