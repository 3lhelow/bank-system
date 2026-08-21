package org.bank.system.ui;

import java.util.List;

public class LoggerTablePrinter {

    private static final TablePrinter<String[]> PRINTER = new TablePrinter<>(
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

    public static void print(List<String[]> data) {
        PRINTER.print(data);
    }

}
