package org.bank.system.ui;

import org.bank.system.logger.Logger;
import org.bank.system.model.Client;
import org.bank.system.security.Permission;
import org.bank.system.service.ClientService;
import org.bank.system.util.ValidationUtil;

import java.util.Optional;

import static org.bank.system.config.ApplicationContext.*;
import org.bank.system.security.PermissionUtils;

public class ClientMenuUI extends BaseMenu {

    private final ClientService CLIENT_SERVICE = new ClientService();

    private void showMainMenu() {
        String[] items = {
                "[1] Show Client List.",
                "[2] Add New Client.",
                "[3] Delete Client.",
                "[4] Update Client Info.",
                "[5] Find Client.",
                "[6] Transactions.",
                "[7] Manage Employees.",
                "[8] Login Register.",
                "[9] Logout."
        };

        printMenuItems(items);

        System.out.println("=".repeat(TOTAL_WIDTH));
    }

    private void executeWithPermission(Permission permission, Runnable action) {
        if (PermissionUtils.checkAccessRight(permission)) {
            action.run();
        } else {
            printCenteredMessage("Access Denied!");
        }
    }

    private void showAllClientsTable() {
        printSessionInfo();
        ClientTablePrinter.print(CLIENT_SERVICE.findAll());
    }

    private void handleAddClients() {
        do {
            printMenuHeader("Adding New Client");
//            System.out.println("\nAdding New Client...\n");
            Client client = CONSOLE_INPUT.readClientRecord();

            try {
                CLIENT_SERVICE.create(client);
                System.out.println("Client added successfully.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (ValidationUtil.getYesNoConfirmation("\nDo you want to add another client (y/n)? "));
    }

    private void handleDeleteClient() {
        String accountNumber = CONSOLE_INPUT.readString("Which account number do you want to delete? ");

        Optional<Client> clientOpt = CLIENT_SERVICE.findById(accountNumber);

        if (clientOpt.isEmpty()) {
            System.out.println("Client with account number (" + accountNumber + ") not found!");
            return;
        }

        ConsolePrinter.printClientRecord(clientOpt.get());

        if (ValidationUtil.getYesNoConfirmation("Are you sure you want to delete this client (y/n)? ")) {
            boolean isDeleted = CLIENT_SERVICE.deleteById(accountNumber);

            if (isDeleted) System.out.println("Client deleted successfully.");

        } else {
            System.out.println("Delete operation cancelled.");
        }
    }

    private void handleUpdateClient() {
        String accountNumber = CONSOLE_INPUT.readString("Which account number do you want to update? ");

        Optional<Client> clientOpt = CLIENT_SERVICE.findById(accountNumber);

        if (clientOpt.isEmpty()) {
            System.out.println("Client with account number (" + accountNumber + ") not found!");
            return;
        }

        ConsolePrinter.printClientRecord(clientOpt.get());

        if (!ValidationUtil.getYesNoConfirmation("Are you sure you want to update this client (y/n)? ")) {
            System.out.println("Update operation cancelled.");
            return;
        }

        System.out.println("\nEnter New Client Details:\n");
        Client updatedRecord = CONSOLE_INPUT.readClientRecord(accountNumber);

        boolean isUpdated = CLIENT_SERVICE.update(accountNumber, updatedRecord);

        if (isUpdated) {
            System.out.println("Client updated successfully.");
        } else {
            System.out.println("Failed to update client.");
        }
    }

    private void handleFindClient() {
        printMenuHeader("Find Client");

        String clientToFind = CONSOLE_INPUT.readString("What account number are you looking for? ");
        Optional<Client> client = CLIENT_SERVICE.findById(clientToFind);

        client.ifPresentOrElse(
                ConsolePrinter::printClientRecord,
                () -> System.out.println("Client Not Found!!")
        );
    }

    private void handelLoggerScreen() {
        printSessionInfo();
        LoggerTablePrinter.printLoginLogs(Logger.getRecordData(LOGIN_LOGGER, Logger.LOGIN_REGEX));
    }

    public void start() {
        while (true) {
            clearScreen();
            printMenuHeader("Main Menu Screen");
            showMainMenu();

            int choice = readMenuChoice("What would you like to do? [1-9]: ", 1, 9);

            switch (choice) {
                case 1:
                    clearScreen();
                    executeWithPermission(Permission.SHOW_CLIENT_LIST, this::showAllClientsTable);
                    break;

                case 2:
                    clearScreen();
                    executeWithPermission(Permission.ADD_NEW_CLIENT, this::handleAddClients);
                    break;

                case 3:
                    clearScreen();
                    executeWithPermission(Permission.DELETE_CLIENT, () -> {
                        showAllClientsTable();
                        handleDeleteClient();
                    });
                    break;

                case 4:
                    clearScreen();
                    executeWithPermission(Permission.UPDATE_CLIENT, () -> {
                        showAllClientsTable();
                        handleUpdateClient();
                    });
                    break;

                case 5:
                    clearScreen();
                    executeWithPermission(Permission.FIND_CLIENT, this::handleFindClient);
                    break;

                case 6:
                    clearScreen();
                    executeWithPermission(Permission.TRANSACTIONS,
                            () -> new TransactionsMenu().start());
                    break;

                case 7:
                    clearScreen();
                    executeWithPermission(Permission.MANAGE_USERS,
                            () -> new EmployeeMenuUI().start());
                    break;

                case 8:
                    clearScreen();
                    executeWithPermission(Permission.LOGIN_REGISTER, this::handelLoggerScreen);
                    break;

                case 9:
                    System.out.println("\nThank you for using our Bank System. Goodbye!");
                    pauseScreen("login screen");
                    return;
            }

            pauseScreen("Main Menu");
        }
    }

    private void pauseScreen(String destination) {
        System.out.print("\nPress Enter to return to " + destination + " ...");
        SCANNER.nextLine();
    }

}