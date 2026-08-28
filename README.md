# Employee Management System

A Java console-based Employee Management System using Object-Oriented Programming, JDBC, and MySQL.

## Features
- Add employee
- View all employees
- Search employee by ID
- Update employee details
- Delete employee
- Input validation and prepared SQL statements

## Tech Stack
Java, OOP, JDBC, MySQL, SQL

## Requirements
- JDK 17 or later
- MySQL Server
- MySQL Connector/J

## Database Setup
1. Open MySQL Workbench.
2. Run `sql/schema.sql`.
3. Open `src/EmployeeManagementSystem.java`.
4. In `DatabaseConnection`, update:
   - `USER`
   - `PASSWORD`
5. Add the MySQL Connector/J `.jar` to the project classpath.

## Run from terminal (Windows example)
Compile:
```bash
javac -cp "mysql-connector-j-<version>.jar" src/EmployeeManagementSystem.java -d out
```

Run:
```bash
java -cp "out;mysql-connector-j-<version>.jar" EmployeeManagementSystem
```

## Project Structure
```text
Employee-Management-System/
├── src/
│   └── EmployeeManagementSystem.java
├── sql/
│   └── schema.sql
└── README.md
```

## Resume Description
Developed a Java-based Employee Management System using OOP and JDBC to manage employee records. Implemented CRUD operations with MySQL, prepared statements, search functionality, and input validation.
