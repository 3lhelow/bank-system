# Bank Client Management System

A console-based Java application for managing bank clients and employee accounts. Provides authenticated access, permission-based features, CRUD operations, and financial transactions through an interactive text menu interface.

## Features

- **Authentication** — Employees sign in with an ID and password before accessing the system
- **Permission-based Access** — Bitmask permissions control which features each employee can use (view, add, delete, update, find clients, transactions, manage users)
- **Client Management** — Add, update, delete, and search client records
- **Employee Management** — Manage employee accounts with assignable permissions
- **Transactions** — Deposit and withdraw funds with balance validation
- **Balance Reports** — View all client balances with a total balance summary
- **Data Persistence** — Client and employee data is persisted in flat files (`client_data.txt`, `employee_data.txt`)

## Technologies

- Java 21 (JDK 21+)
- Apache Maven
- Pure Java SE — no external frameworks or dependencies
- Flat-file storage with `#//#` delimiter

## Architecture

```
UI Layer       →  Security Layer  →  Service Layer  →  Repository Layer  →  Data Store
(Menus, Login)    (Authentication,   (Business Logic)   (File I/O)          (client_data.txt,
                  Permissions)                                             employee_data.txt)
```

## Build & Run

```bash
# Build
mvn clean package

# Run
mvn exec:java -Dexec.mainClass="org.bank.system.main.Application"
# Or directly:
java -cp target/classes org.bank.system.main.Application
```

## Project Structure

```
src/main/java/org/bank/system/
├── config/ApplicationContext.java     — Global constants & shared services
├── main/Application.java             — Entry point
├── model/
│   ├── Client.java                   — Client POJO
│   └── Employee.java                 — Employee POJO
├── repository/FileRepository.java    — File read/write operations
├── security/
│   ├── Authentication.java           — Login credential validation
│   ├── Permission.java               — Bitmask permission enum
│   └── PermissionUtils.java          — Permission helpers
├── service/
│   ├── CRUD.java                     — Generic CRUD contract
│   ├── ClientService.java            — Client CRUD business logic
│   ├── EmployeeService.java          — Employee CRUD business logic
│   ├── TransactionsService.java      — Deposit/withdraw logic
│   └── TransactionType.java          — DEPOSIT / WITHDRAW enum
├── ui/
│   ├── BaseMenu.java                 — Abstract menu base
│   ├── ClientMenuUI.java             — Client management menu
│   ├── ClientTablePrinter.java       — Client tabular display
│   ├── ConsoleInput.java             — User input handling
│   ├── ConsolePrinter.java           — Console output helpers
│   ├── EmployeeMenuUI.java           — Employee management menu
│   ├── EmployeeTablePrinter.java     — Employee tabular display
│   ├── LoginUI.java                  — Login screen
│   ├── MainMenuUI.java               — Main navigation
│   ├── TablePrinter.java             — Generic tabular display
│   └── TransactionsMenu.java         — Transactions sub-menu
└── util/
    ├── ClientMapper.java             — Client parsing/serialization
    ├── EmployeeMapper.java           — Employee parsing/serialization
    └── ValidationUtil.java           — Input validation
```
