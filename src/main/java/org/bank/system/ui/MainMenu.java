package org.bank.system.ui;

import org.bank.system.model.Client;
import org.bank.system.service.ClientService;
import org.bank.system.util.ValidationUtil;

import java.io.IOException;
import java.util.Optional;

import static org.bank.system.config.ApplicationContext.*;

public class MainMenu {

    private final ClientService CLIENT_SERVICE = new ClientService();

    private static final int TOTAL_WIDTH = 50;

    public void printMainMenuHeader() {
        System.out.println("=".repeat(TOTAL_WIDTH));

        String title = "Main Menu Screen";
        int padding = (TOTAL_WIDTH - title.length()) / 2;
        String format = "%" + (padding + title.length()) + "s%n";

        System.out.printf(format, title);

        System.out.println("=".repeat(TOTAL_WIDTH));
    }

    public void showMainMenu() {
        int longestTextLength = 24;
        int leftPadding = (TOTAL_WIDTH - longestTextLength) / 2;
        String indent = " ".repeat(leftPadding);

        System.out.println(indent + "[1] Show Client List.");
        System.out.println(indent + "[2] Add New Client.");
        System.out.println(indent + "[3] Delete Client.");
        System.out.println(indent + "[4] Update Client Info.");
        System.out.println(indent + "[5] Find Client.");
        System.out.println(indent + "[6] Exit.");

        System.out.println("=".repeat(TOTAL_WIDTH));
    }

    private int readMenuChoice() {
        System.out.print("What would you like to do? [1-6]: ");

        while (true) {
            try {
                int choice = SCANNER.nextInt();

                if (ValidationUtil.validateNumber(choice, 1, 6)) {
                    SCANNER.nextLine(); // clear Scanner
                    return choice;
                } else {
                    System.out.print("Invalid Choice!! you should choice number [1-6]: ");
                }

            } catch (Exception e) {
                System.out.print("Invalid Choice!! Please enter a valid number: ");
                SCANNER.nextLine(); // clear Scanner
            }

        }
    }

    private void showAllClientsTable() {
        ClientTablePrinter.printHeader();
        ClientTablePrinter.printTable();
        ClientTablePrinter.printTableContent();
    }

    private void clearScreen() {
        try {
            Process process;

            String os = System.getProperty("os.name")
                    .toLowerCase();

            if (os.contains("win")) {
                process = new ProcessBuilder("cmd", "/c", "cls")
                        .inheritIO()
                        .start();
            } else {
                process = new ProcessBuilder("clear")
                        .inheritIO()
                        .start();
            }

            process.waitFor();

        } catch (IOException | InterruptedException e) {

            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }

            System.out.print("\033[H\033[2J");
            System.out.flush();
        }
    }

    public void start() {
        while (true) {
            clearScreen();
            printMainMenuHeader();
            showMainMenu();

            int choice = readMenuChoice();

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
                    System.out.println("\nThank you for using our Bank System. Goodbye!");
                    return;
            }

            System.out.print("\nPress Enter to return to Main Menu...");
            SCANNER.nextLine();
        }
    }

}
