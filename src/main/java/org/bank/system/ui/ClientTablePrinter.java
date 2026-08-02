package org.bank.system.ui;

import org.bank.system.model.Client;

import java.util.List;

public class ClientTablePrinter {

    private static final TablePrinter<Client> PRINTER = new TablePrinter<>(
            "Client List",
            new String[]{"Id", "Account Number", "Pin Code", "Client Name", "Phone", "Balance"},
            new int[]{5, 20, 10, 35, 20, 15},
            (client, id) -> new String[]{
                    String.valueOf(id),
                    client.accountNumber,
                    String.valueOf(client.pinCode),
                    client.name,
                    client.phone,
                    String.valueOf(client.accountBalance)
            }
    );

    public static void print(List<Client> clients) {
        PRINTER.print(clients);
    }
}
