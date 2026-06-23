package org.bank.system.ui;

public class MainMenu {

    private final static int TOTAL_WIDTH = 50;

    public static void printMainMenuHeader() {
        System.out.println("=".repeat(TOTAL_WIDTH));

        String title = "Main Menu Screen";
        int padding = (TOTAL_WIDTH - title.length()) / 2;
        String format = "%" + (padding + title.length()) + "s%n";

        System.out.printf(format, title);

        System.out.println("=".repeat(TOTAL_WIDTH));
    }

    public static void showMainMenu() {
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

}
