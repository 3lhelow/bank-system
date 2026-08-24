package org.bank.system.main;

import org.bank.system.ui.MainMenuUI;

public class Application {

    public static void main(String[] args) {

        while (true) {

            MainMenuUI dashboard = new MainMenuUI();

            dashboard.start();

        }

    }

}