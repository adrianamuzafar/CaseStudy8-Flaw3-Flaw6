# Flaw 3 – Dynamic SQL Injection in Forensics Search

**Case Study 8: DeepDetect AI**

## Description
This project demonstrates the SQL Injection vulnerability in the media search function and its mitigation using Java PreparedStatement.

## Vulnerable Implementation
The vulnerable version directly concatenates user input into an SQL query. This allows attackers to manipulate the SQL statement and retrieve unauthorized records.

## Secure Implementation
The secure version uses PreparedStatement with parameterized queries to prevent user input from changing the SQL query structure.

## Files
- `DatabaseConnection.java` – Establishes the database connection.
- `VulnerableSearch.java` – Demonstrates the SQL Injection vulnerability.
- `SecureSearch.java` – Demonstrates the secure implementation using PreparedStatement.

## Vulnerability Tested
**Payload:** `' OR '1'='1`

- Vulnerable version: Returns all media records.
- Secure version: No matching records found.

## Mitigation
Use PreparedStatement and parameterized queries instead of directly concatenating user input into SQL statements.
