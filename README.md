# Library Management System (JDBC)

A console-based Java 21 application using JDBC and MySQL.

## Requirements
- JDK 21
- MySQL Server
- Maven 3.9+

## Database setup
Run the SQL script in MySQL Workbench:

```sql
SOURCE path/to/SQL;
```

The script creates `library_db` and the `books` table with sample books.

## Configure credentials (PowerShell)
Set these in your local terminal. Do not commit passwords:

```powershell
$env:LIBRARY_DB_URL = "jdbc:mysql://localhost:3306/library_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"
$env:LIBRARY_DB_USER = "root"
$env:LIBRARY_DB_PASSWORD = "your-local-password"
```

## Build and run
```powershell
mvn clean package
mvn exec:java -Dexec.mainClass=LibraryManagementSystem
```

The project includes the MySQL Connector/J driver. The app uses parameterized SQL and atomic status updates for issuing and returning books.
