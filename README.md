# Java Practice & Swing / JDBC Projects

A collection of Java GUI (Swing), multithreading, and MySQL JDBC programs.

## Contents

### Swing GUI Applications
- `Calculator.java` – GUI calculator application
- `EmployeeDetailsForm.java` – Employee details form
- `IEEERegistrationForm.java` – IEEE registration form
- `LibraryForm.java` – Library book entry form (uses `library.jpg` as background)
- `LibraryManagement.java` – Full library management system with MySQL integration (uses `library.jpg` as background)
- `SimpleTextEditor.java` – Basic text editor with font chooser

### JDBC / Database
- `DisplayRecords.java` – Connects to MySQL and displays records from the `library` database

### Multithreading Examples
- `EvenOddThreadsDemo.java` – Even/odd threads demonstration
- `SimpleEvenOdd1.java` – Even/odd printing with threads
- `SimpleEvenOddRunnable.java` – Even/odd printing using `Runnable`
- `Threading.java` – Basic threading example
- `ThreadingUsingExtends.java` – Threading by extending `Thread`
- `ThreadingUsingRunnable.java` – Threading by implementing `Runnable`

## Prerequisites

- Java Development Kit (JDK) 8 or higher
- For `DisplayRecords.java` and `LibraryManagement.java`:
  - MySQL Server running locally on port `3306`
  - [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/) JAR on the classpath

## Running the Programs

### Standard Java programs
```bash
javac Calculator.java
java Calculator
```

### JDBC programs (with MySQL Connector/J)
Set your MySQL password via the `DB_PASSWORD` environment variable (defaults to `YOUR_MYSQL_PASSWORD` if unset):

```bash
# Windows PowerShell
$env:DB_PASSWORD="your_mysql_password"
javac LibraryManagement.java
java -cp ".;mysql-connector-j-9.3.0.jar" LibraryManagement
```
