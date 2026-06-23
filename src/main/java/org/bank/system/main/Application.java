package org.bank.system.main;

import org.bank.system.service.ClientService;
import org.bank.system.ui.ClientTablePrinter;
import static org.bank.system.config.ApplicationContext.SCANNER;

public class Application {

    public static void main(String[] args) {

        ClientService clientService = new ClientService();

        clientService.addClients();

        ClientTablePrinter.printHeader();
        ClientTablePrinter.printTable();
        ClientTablePrinter.printTableContent();

        System.out.print("Enter an account number to update: ");
        String accountNumber = SCANNER.nextLine();
        clientService.updateClientById(accountNumber.trim());

    }

}