package org.bank.system.main;

import org.bank.system.service.ClientService;

public class Application {

    public static void main(String[] args) {

        ClientService clientService = new ClientService();

//        clientService.addClients();

        clientService.updateClientById("A150");

    }

}