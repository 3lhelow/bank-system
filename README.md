# Bank Client Management System

A console-based Java application for managing bank clients and employee accounts. Provides authenticated access, permission-based features, CRUD operations, and financial transactions through an interactive text menu interface. Data is persisted in flat files using a custom delimiter format.

## Key Features

- **Authentication** -- Employees sign in with an ID and password; accounts are locked after 3 failed attempts
- **Permission-based Access Control** -- 8 granular bitmask permissions control which features each employee can access
- **Client Management** -- Full CRUD operations on client records with phone number and account validation
- **Employee Management** -- Create, update, delete, and search employee accounts with configurable permissions
- **Transactions** -- Deposit, withdraw, and transfer funds between accounts with balance validation
- **Balance Reports** -- Tabular view of all client balances with a total summary
- **Activity Logging** -- Timestamped login register and transfer logs for audit trails
- **Tabular Display** -- Formatted console tables for clients, employees, and activity logs
- **Lazy Password Migration** -- Transparently encrypts legacy plaintext passwords on login
- **Admin Protection** -- Administrator account cannot be updated or deleted through the UI

## Technologies

- Java 21 (JDK 21+)
- Apache Maven
- Pure Java SE — no external frameworks or dependencies
- A terminal that supports `System.console()` (required for hidden password input at login)

## Build & Run

```bash
# Build the project
mvn clean package

# Run the application
mvn exec:java -Dexec.mainClass="org.bank.system.main.Application"

# Or run the compiled classes directly
java -cp target/classes org.bank.system.main.Application
```

## Project Structure

```
src/main/java/org/bank/system/
├── config/
│   └── ApplicationContext.java          # Global constants & shared state
├── logger/
│   └── Logger.java                     # Audit log writers & regex record parser
├── main/
│   └── Application.java                # Entry point
├── model/
│   ├── Client.java                     # Client data model
│   └── Employee.java                   # Employee data model (with bitmask permissions)
├── repository/
│   └── FileRepository.java             # Flat-file read/write operations
├── security/
│   ├── Authentication.java             # Login credential validation
│   ├── PasswordEncryptionUtils.java    # Password encryption utilities
│   ├── Permission.java                 # 8-value bitmask permission enum
│   └── PermissionUtils.java            # Permission lookup helpers
├── service/
│   ├── CRUD.java                       # Generic CRUD interface
│   ├── ClientService.java              # Client business logic
│   ├── EmployeeService.java            # Employee business logic
│   ├── TransactionsService.java        # Deposit / withdraw / transfer logic
│   └── TransactionType.java            # DEPOSIT / WITHDRAW enum
├── ui/
│   ├── BaseMenu.java                   # Abstract menu base (clear screen, headers)
│   ├── ClientMenuUI.java               # Main menu with 9 navigation options
│   ├── ClientTablePrinter.java         # Client tabular display
│   ├── ConsoleInput.java               # Typed input helpers (String, int, double, phone)
│   ├── ConsolePrinter.java             # Formatted record display
│   ├── EmployeeMenuUI.java             # Employee management sub-menu
│   ├── EmployeeTablePrinter.java       # Employee tabular display
│   ├── LoginUI.java                    # Login screen with attempt limiting
│   ├── LoggerTablePrinter.java         # Login & transfer log display
│   ├── MainMenuUI.java                 # Login gate + main menu launcher
│   ├── TablePrinter.java               # Generic tabular display engine
│   └── TransactionsMenu.java           # Transactions sub-menu
└── util/
    ├── ClientMapper.java              # Client line parsing / serialization
    ├── DateUtils.java                 # Current date-time formatting
    ├── EmployeeMapper.java            # Employee line parsing / serialization
    └── ValidationUtil.java            # Input validation (numbers, phone, y/n)
```

## Architecture

```
UI Layer          Security Layer       Service Layer       Repository Layer     Data Store
(LoginUI,         (Authentication,     (ClientService,     (FileRepository)     (client_data.txt,
 ClientMenuUI)     Permissions)         EmployeeService,                         employee_data.txt,
                                        TransactionsService)                     login_logger.txt,
                                                                                transfer_logger.txt)
```

## Data Files

| File | Purpose |
|------|---------|
| `client_data.txt` | Client records (account number, PIN, name, phone, balance) |
| `employee_data.txt` | Employee records (ID, name, encrypted password, permissions) |
| `login_logger.txt` | Timestamped login audit log |
| `transfer_logger.txt` | Timestamped transfer audit log |

All data files use the `#//#` field delimiter and are created automatically on first run.

## License

This project is for educational purposes.
