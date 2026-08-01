package org.bank.system.ui;

public class MainMenuUI {

    private final ClientMenuUI CLIENT_UI = new ClientMenuUI();
    private final LoginUI LOGIN = new LoginUI();


    public void start() {
        LOGIN.loginScreen();
        CLIENT_UI.start();
    }

}
