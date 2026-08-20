package org.bank.system.ui;

import org.bank.system.util.ValidationUtil;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

import static org.bank.system.config.ApplicationContext.LOGGED_IN_EMPLOYEE;
import static org.bank.system.config.ApplicationContext.SCANNER;

public abstract class BaseMenu {

    protected static final int TOTAL_WIDTH = 50;

    protected void printMenuHeader(String title) {
        printSessionInfo();

        System.out.println("=".repeat(TOTAL_WIDTH));

//        int padding = (TOTAL_WIDTH - title.length()) / 2;
//        String format = "%" + (padding + title.length()) + "s%n";
//
//        System.out.printf(format, title);

        printCenteredMessage(title);

        System.out.println("=".repeat(TOTAL_WIDTH));
    }

    protected void printMenuItems(String[] items) {
        int longestTextLength = 24;
        int leftPadding = (TOTAL_WIDTH - longestTextLength) / 2;
        String indent = " ".repeat(leftPadding);

        for (String item : items) {
            System.out.println(indent + item);
        }
    }

    protected int readMenuChoice(String prompt, int min, int max) {
        System.out.print(prompt);

        while (true) {
            try {
                int choice = SCANNER.nextInt();

                if (ValidationUtil.validateNumber(choice, min, max)) {
                    SCANNER.nextLine();
                    return choice;
                } else {
                    System.out.print("Invalid Choice!! you should choice number [" + min + "-" + max + "]: ");
                }

            } catch (Exception e) {
                System.out.print("Invalid Choice!! Please enter a valid number: ");
                SCANNER.nextLine();
            }

        }
    }

    protected void clearScreen() {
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

    protected void printCenteredMessage(String message) {
        int padding = (TOTAL_WIDTH - message.length()) / 2;
        String format = "%" + (padding + message.length()) + "s%n";
        System.out.printf(format, message);
    }

    protected void printSessionInfo() {
        String employeeName = Objects.requireNonNullElse(LOGGED_IN_EMPLOYEE.getEmployeeName(), "");
        String formattedDate = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        System.out.printf("User: %-20s Date: %s%n", employeeName, formattedDate);
    }

}