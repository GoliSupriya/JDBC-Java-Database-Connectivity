# JDBC Practice Project

This project demonstrates basic JDBC (Java Database Connectivity) operations using MySQL.  
It includes examples for connecting to the database, inserting records, selecting data, and using prepared statements.

---

## 📂 Project Files

| File Name | Description |
|------------|-------------|
| **ConnectionProgram.java** | Establishes a connection to the MySQL database using JDBC. |
| **DAO.java** | Implements a simple Data Access Object (DAO) pattern for database operations. |
| **InsertData.java** | Demonstrates inserting records into the database using SQL statements. |
| **PreparedStmt.java** | Uses `PreparedStatement` to perform secure parameterized insertions. |
| **SelectAllRecords.java** | Retrieves and displays all records from a database table. |

---

## ⚙️ Requirements

- **Java JDK 8+**
- **MySQL Server**
- **JDBC Driver (mysql-connector-j.jar)**
- **IDE**: Eclipse / IntelliJ IDEA / VS Code (Java Extension)

---

## 🧩 Setup Instructions

1. **Clone or download** the project.
2. Add the MySQL JDBC driver JAR file to your project’s build path.
3. Update your database connection details in the code:
   ```java
   String url = "jdbc:mysql://localhost:3306/sample";
   String uname = "root";
   String pass = "your_password";
