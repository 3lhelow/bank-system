package org.bank.system.util;

import org.bank.system.model.Client;

import static org.bank.system.config.ApplicationContext.SEPARATOR;

public class ClientMapper {

    public static String toLine(Client data) {
        return data.accountNumber + SEPARATOR +
                data.pinCode + SEPARATOR +
                data.name + SEPARATOR +
                data.phone + SEPARATOR +
                data.accountBalance + SEPARATOR;
    }

    public static Client toClient(String lineData) {
        if (lineData == null || lineData.isBlank()) {
            throw new IllegalArgumentException("Data line is empty or null.");
        }

        String[] splitData = lineData.split(SEPARATOR);

        if (splitData.length != 5) {
            throw new IllegalArgumentException(
                    "Invalid record. Expected 5 fields, but found " + splitData.length +
                            ", corrupted client records: " + lineData
            );
        }

        return new Client(
                splitData[0],  // accountNumber
                Integer.parseInt(splitData[1]),  // pinCode
                splitData[2],  // name
                splitData[3],  // phone
                Double.parseDouble(splitData[4])  // accountBalance
        );
    }

}
