package org.bank.system.main;

import org.bank.system.service.TransactionsService;
import org.bank.system.ui.MainMenu;

public class Application {

    public static void main(String[] args) {

        MainMenu mainMenu = new MainMenu();

        mainMenu.start();

//        TransactionsService transactionsService = new TransactionsService();
//
//        System.out.println(
//                transactionsService.withdraw(.43, "C400"));

    }

}