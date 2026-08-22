package org.bank.system.logger;

import org.bank.system.model.Client;
import org.bank.system.model.Employee;
import org.bank.system.util.DateUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.bank.system.config.ApplicationContext.FILE_HANDLING;
import static org.bank.system.config.ApplicationContext.SEPARATOR;

public class Logger {

    public static final String LOGIN_REGEX =
            "(\\d{2}/\\d{2}/\\d{4}\\s+-\\s+\\d{2}:\\d{2}:\\d{2})\\s+Employee\\{employeeName='(.*?)',\\s*password='(.*?)',\\s*permissions=(-?\\d+)\\}#//#";

    public static final String TRANSFER_REGEX =
            "Date\\s+: (\\d{2}/\\d{2}/\\d{4}\\s+-\\s+\\d{2}:\\d{2}:\\d{2})#//#\\s+" +
                    "Amount\\s+: ([\\d.E+-]+)#//#\\s+" +
                    "From\\s+: Client\\{accountNumber='(.*?)',\\s*pinCode=\\d+,\\s*name='(.*?)',\\s*phone='(01[0125]\\d{8})',\\s*accountBalance=([\\d.E+-]+)\\}#//#\\s+" +
                    "To\\s+: Client\\{accountNumber='(.*?)',\\s*pinCode=\\d+,\\s*name='(.*?)',\\s*phone='(01[0125]\\d{8})',\\s*accountBalance=([\\d.E+-]+)\\}#//#\\s+" +
                    "Admin\\s+: Employee\\{employeeName='(.*?)',\\s*password='(.*?)',\\s*permissions=(-?\\d+)\\}#//#";

    private Logger() {
    }

    public static void log(String filePath, String content) {
        FILE_HANDLING.writeToFile(filePath, content);
    }

    public static void logLogin(String filePath, Employee employee) {
        String content = DateUtils.getCurrentDateTime() + " " + employee + SEPARATOR;
        log(filePath, content);
    }

    public static void logTransfer(String filePath, double amount, Client fromClient, Client toClient, Employee admin) {
        String content = "Date   : " + DateUtils.getCurrentDateTime() + SEPARATOR + "\n" +
                "Amount : " + amount + SEPARATOR + "\n" +
                "From   : " + fromClient + SEPARATOR + "\n" +
                "To     : " + toClient + SEPARATOR + "\n" +
                "Admin  : " + admin + SEPARATOR + "\n\n";

        log(filePath, content);
    }

    public static List<String[]> getRecordData(String filePath, String regex) {
        String file = FILE_HANDLING.readFile(filePath);

        if (file == null || file.isBlank()) {
            throw new IllegalStateException("Logger file is empty or missing: " + filePath);
        }

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(file);

        List<String[]> records = new ArrayList<>();

        while (matcher.find()) {
            int groupCount = matcher.groupCount();
            String[] row = new String[groupCount];

            for (int i = 1; i <= groupCount; i++) {
                row[i - 1] = matcher.group(i);
            }

            records.add(row);
        }

        return records;
    }

}
