# Bank Client Management System

A console-based Java application for managing bank client accounts. Provides CRUD operations and financial transactions through an interactive text menu interface.

## Features

- **Client Management** — Add, update, delete, and search client records
- **Transactions** — Deposit and withdraw funds with balance validation
- **Balance Reports** — View all client balances with a total balance summary
- **Data Persistence** — Client data is persisted in a flat file (`client_data.txt`)

## Technologies

- Java 21 (JDK 21+)
- Apache Maven
- Pure Java SE — no external frameworks or dependencies
- Flat-file storage with `#//#` delimiter

## Architecture

```
UI Layer    →  Service Layer  →  Repository Layer  →  Data Store
(Menus)        (Business         (File I/O)           (client_data.txt)
                 Logic)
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
├── model/Client.java                 — Client POJO
├── repository/FileRepository.java    — File read/write operations
├── service/
│   ├── ClientService.java            — CRUD business logic
│   ├── TransactionsService.java      — Deposit/withdraw logic
│   └── TransactionType.java          — DEPOSIT / WITHDRAW enum
├── ui/
│   ├── BaseMenu.java                 — Abstract menu base
│   ├── ClientTablePrinter.java       — Tabular display
│   ├── ConsoleInput.java             — User input handling
│   ├── MainMenu.java                 — Main navigation
│   └── TransactionsMenu.java         — Transactions sub-menu
└── util/ValidationUtil.java          — Input validation
```
