package org.bank.system.ui;

import org.bank.system.model.Client;
import org.bank.system.util.ClientMapper;

import java.util.List;

import static org.bank.system.config.ApplicationContext.*;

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

    public static void print() {
        List<String> rowData = FILE_HANDLING.loadDataToList(CLIENT_DATA);
        List<Client> clients = rowData.stream()
                .map(ClientMapper::toClient)
                .toList();

        PRINTER.print(clients);
    }
}
