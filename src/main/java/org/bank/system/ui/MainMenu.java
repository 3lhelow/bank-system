package org.bank.system.ui;

import org.bank.system.model.Client;
import org.bank.system.service.ClientService;

import java.util.Optional;

import static org.bank.system.config.ApplicationContext.*;

public class MainMenu extends BaseMenu {

    private final ClientService CLIENT_SERVICE = new ClientService();

    public void showMainMenu() {
        String[] items = {
                "[1] Show Client List.",
                "[2] Add New Client.",
                "[3] Delete Client.",
                "[4] Update Client Info.",
                "[5] Find Client.",
                "[6] Transactions.",
                "[7] Exit."
        };

        printMenuItems(items);

        System.out.println("=".repeat(TOTAL_WIDTH));
    }

    private void showAllClientsTable() {
        ClientTablePrinter.printHeader();
        ClientTablePrinter.printTable();
        ClientTablePrinter.printTableContent();
    }

    public void start() {
        while (true) {
            clearScreen();
            printMenuHeader("Main Menu Screen");
            showMainMenu();

            int choice = readMenuChoice("What would you like to do? [1-7]: ", 1, 7);

            switch (choice) {
                case 1:
                    clearScreen();
                    showAllClientsTable();
                    break;

                case 2:
                    clearScreen();
                    CLIENT_SERVICE.addClients();
                    break;

                case 3:
                    clearScreen();
                    showAllClientsTable();
                    String clientToDelete = CONSOLE_INPUT.clientInput("Which account number do you want to delete? ");
                    CLIENT_SERVICE.deleteClientById(clientToDelete);
                    break;

                case 4:
                    clearScreen();
                    showAllClientsTable();
                    String clientToUpdate = CONSOLE_INPUT.clientInput("Which account number do you want to update? ");
                    CLIENT_SERVICE.updateClientById(clientToUpdate);
                    break;

                case 5:
                    clearScreen();
                    String clientToFind = CONSOLE_INPUT.clientInput("What account number are you looking for? ");
                    Optional<Client> clientById = CLIENT_SERVICE.findClientById(clientToFind);

                    clientById.ifPresentOrElse(
                            CONSOLE_INPUT::printClientRecord,
                            () -> System.out.println("Client Not Found!!")
                    );

                    break;

                case 6:
                    new TransactionsMenu().start();
                    break;

                case 7:
                    System.out.println("\nThank you for using our Bank System. Goodbye!");
                    return;
            }

            System.out.print("\nPress Enter to return to Main Menu...");
            SCANNER.nextLine();
        }
    }

}