# Flaw 3 – SQL Injection

## Case Study 8: DeepDetect AI

### 1. Project Description
This project demonstrates an SQL Injection vulnerability and its mitigation using Java and MariaDB.

The project compares two implementations:
- **VulnerableSearch.java** – Uses dynamic SQL query construction, which allows SQL Injection attacks.
- **SecureSearch.java** – Uses PreparedStatement to prevent SQL Injection by separating SQL commands from user input.

### 2. Technologies Used
- Java
- MariaDB
- JDBC
- Eclipse IDE
- Maven

### 3. Project Structure
```text
sql-injection-demo/
├── src/main/java/com/deepdetect/
│   ├── DatabaseConnection.java
│   ├── VulnerableSearch.java
│   └── SecureSearch.java
├── pom.xml
└── README.md
```

### 4. Demonstration
The demonstration includes:
1. Testing normal search input.
2. Demonstrating SQL Injection using the vulnerable implementation.
3. Testing the same input using the secure implementation.
4. Comparing the results between both implementations.

### 5. Mitigation
PreparedStatement is used to prevent SQL Injection by treating user input as data instead of executable SQL commands.

### 6. Purpose
This project demonstrates the importance of secure database queries and proper input handling to protect applications against SQL Injection attacks.
