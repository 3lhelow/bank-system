package org.bank.system.config;

import org.bank.system.model.Employee;
import org.bank.system.repository.FileRepository;
import org.bank.system.ui.ConsoleInput;

import java.util.Scanner;

public final class ApplicationContext {

    public static final FileRepository FILE_HANDLING = new FileRepository();

    public static final String CLIENT_DATA = "client_data.txt";

    public static final String EMPLOYEE_DATA = "employee_data.txt";

    public static final String LOGIN_LOGGER = "login_logger.txt";

    public static final String TRANSFER_LOGGER = "transfer_logger.txt";

    public static final Scanner SCANNER = new Scanner(System.in);

    public static final String SEPARATOR = "#//#";

    public static final ConsoleInput CONSOLE_INPUT = new ConsoleInput();

    public static Employee LOGGED_IN_EMPLOYEE = new Employee();

}
