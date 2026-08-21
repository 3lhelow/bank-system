package org.bank.system.logger;

import org.bank.system.util.DateUtils;

import static org.bank.system.config.ApplicationContext.*;

public class LoginLogger {

    public static void recordLogin() {
        String fileContent = DateUtils.getCurrentDateTime() + " " + LOGGED_IN_EMPLOYEE;
        FILE_HANDLING.writeToFile(LOGGER_FILE, fileContent);
    }

}
