package org.bank.system.ui;

import java.util.List;

public class LoggerTablePrinter {

    private static final TablePrinter<String[]> LOGIN_REGISTER_LOGS = new TablePrinter<>(
            "Login Register Screen",
            new String[]{"Date Time", "Username", "Password", "Permissions"},
            new int[]{30, 30, 30, 15},
            (row, index) -> new String[]{
                    row[0], // dateTime
                    row[1], // employeeName
                    row[2], // password
                    row[3]  // permissions
            }
    );

    // Based on the order of groups returned from TRANSFER_REGEX:
    // row[0] -> Date Time
    // row[1] -> Amount
    // row[2] -> From accountNumber
    // row[3] -> From name 
    // row[4] -> From phone 
    // row[5] -> From accountBalance
    // row[6] -> To accountNumber
    // row[7] -> To name 
    // row[8] -> To phone 
    // row[9] -> To accountBalance
    // row[10] -> Admin employeeName
    // row[11] -> Admin password
    // row[12] -> Admin permissions
    private static final TablePrinter<String[]> TRANSFER_LOGS = new TablePrinter<>(
            "Transfer Log Screen",
            new String[]{"Date", "Amount", "From Account", "From Balance", "To Account", "To Balance", "Admin"},
            new int[]{22, 25, 14, 25, 14, 25, 15},
            (row, index) -> new String[]{
                    row[0],  // Date
                    row[1],  // Amount
                    row[2],  // From Account Number
                    row[5],  // From Account Balance
                    row[6],  // To Account Number
                    row[9],  // To Account Balance
                    row[10]  // Admin ID / employeeName
            }
    );

    public static void printLoginLogs(List<String[]> data) {
        LOGIN_REGISTER_LOGS.print(data);
    }

    public static void printTransferLogs(List<String[]> data) {
        TRANSFER_LOGS.print(data);
    }

}
