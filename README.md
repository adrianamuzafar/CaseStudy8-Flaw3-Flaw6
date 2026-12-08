# Case Study 8 – DeepDetect AI (Flaw 3 & Flaw 6)
## Flaw 3: SQL Injection & Flaw 6: Cross-Site Request Forgery (CSRF)

**Project:** DeepFake Forensics & Synthetic Media Authentication Platform

**Programming Language:** Java

**Framework:** Spring Boot

**Case Study:** 8 – DeepDetect AI

## 1. Project Overview

This repository contains the implementation and mitigation of two security vulnerabilities identified in Case Study 8: DeepDetect AI.

The selected vulnerabilities are Flaw 3 (Dynamic SQL Injection in Forensics Search) and Flaw 6 (CSRF on Watermark & Policy Settings).

The purpose of this project is to demonstrate how these vulnerabilities can be exploited and how appropriate security techniques can be applied to prevent unauthorised access and actions.

## 2. Project Objectives

- Identify and understand the selected security vulnerabilities.
- Demonstrate how attackers can exploit the vulnerabilities.
- Implement secure solutions to mitigate the identified flaws.
- Compare vulnerable and secure implementations through testing.

## 3. Selected Security Flaws

### Flaw 3 – Dynamic SQL Injection in Forensics Search

This vulnerability occurs when user input is directly concatenated into SQL queries without proper validation or parameterisation.

The project demonstrates how malicious SQL input can manipulate database queries and retrieve unauthorised records.

**Mitigation:** Use Java PreparedStatement with parameterised queries to prevent SQL injection attacks.

Project folder: [Flaw-3-SQL-Injection](./Flaw-3-SQL-Injection/)

### Flaw 6 – CSRF on Watermark & Policy Settings

This vulnerability occurs when the system accepts POST requests without proper Cross-Site Request Forgery (CSRF) protection.

An attacker may exploit this weakness to change important system settings without the administrator's knowledge.

**Mitigation:** Implement CSRF protection using Spring Security and CSRF token verification to ensure that requests are legitimate.

Project folder: [Flaw-6-CSRF](./Flaw-6-CSRF/)

## 4. Technologies Used

- Java 11
- Spring Boot 2.7.18
- Spring Security
- Maven
- MySQL (Flaw 3)
- PowerShell (Flaw 6 testing)
- Eclipse IDE

## 5. Repository Structure

- Flaw-3-SQL-Injection/ – Contains the Java source code and README documentation for Flaw 3.
- Flaw-6-CSRF/ – Contains the Java source code, project configuration files and README documentation for Flaw 6.
- README.md – Main project documentation.

## 6. Conclusion

This project provides practical demonstrations of two common security vulnerabilities and their mitigation techniques. By comparing vulnerable and secure implementations, the project highlights the importance of applying proper security practices when developing software systems.

