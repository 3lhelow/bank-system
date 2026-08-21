package org.bank.system.logger;

import org.bank.system.util.DateUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.bank.system.config.ApplicationContext.*;

public class LoginLogger {

    public static void recordLogin() {
        String fileContent = DateUtils.getCurrentDateTime() + " " + LOGGED_IN_EMPLOYEE + SEPARATOR;
        FILE_HANDLING.writeToFile(LOGGER_FILE, fileContent);
    }

    public static List<String[]> getRecordDate() {
        String file = FILE_HANDLING.readFile(LOGGER_FILE);

        if (file.isBlank()) {
            throw new IllegalStateException("Logger File Is Empty or Has Invalid Format");
        }

        String regex = "(\\d{2}/\\d{2}/\\d{4}\\s+-\\s+\\d{2}:\\d{2}:\\d{2})\\s+Employee\\{employeeName='(.*?)',\\s*password='(.*?)',\\s*permissions=(-?\\d+)\\}#//#";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(file);

        List<String[]> records = new ArrayList<>();

        while (matcher.find()) {
            String dateTime = matcher.group(1);
            String employeeName = matcher.group(2);
            String password = matcher.group(3);
            String permissions = matcher.group(4);

            records.add(new String[]{dateTime, employeeName, password, permissions});
        }

        return records;
    }

}
