# Java Database Connectivity (JDBC) with MySQL

A hands-on Java application demonstrating how to connect to a MySQL database using **JDBC (Java Database Connectivity)**, execute SQL queries, process `ResultSet` records, and perform CRUD operations.

---

## Key Concepts Covered

1. **Import JDBC Packages** (`java.sql.*`)
2. **Load & Register the MySQL JDBC Driver** (`com.mysql.cj.jdbc.Driver`)
3. **Establish a Database Connection** (`DriverManager.getConnection`)
4. **Create a Statement** (`Connection.createStatement`)
5. **Execute SQL Queries** (`Statement.executeQuery` / `executeUpdate`)
6. **Process Query Results** (`ResultSet` iteration)
7. **Perform CRUD Operations** (Create, Read, Update, Delete on MySQL tables)

---

## Tech Stack & Prerequisites

* **Java:** JDK 25 (compatible with JDK 17+)
* **Database:** MySQL Server (running on `localhost:3306`)
* **JDBC Driver:** `mysql-connector-j-26.10.0`
* **IDE:** IntelliJ IDEA

---

## Project Structure

```text
java-database-connectivity/
├── src/
│   └── Main.java        # Step-by-step JDBC connection and CRUD implementation
├── .gitignore
└── README.md