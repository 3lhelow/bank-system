package org.bank.system.config;

import org.bank.system.repository.FileRepository;
import org.bank.system.ui.ConsoleInput;

import java.util.Scanner;

public final class ApplicationContext {

    public static final FileRepository FILE_HANDLING = new FileRepository();

    public static final String PATH = "src/main/resources/clint_data.txt";

    public static final Scanner SCANNER = new Scanner(System.in);

    public static final String SEPARATOR = "#//#";

    public static final ConsoleInput CONSOLE_INPUT = new ConsoleInput();

}
