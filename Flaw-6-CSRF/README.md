# Flaw 6 – CSRF on Watermark & Policy Settings

**Case Study 8: DeepDetect AI**

## 1. Project Overview

This project demonstrates a Cross-Site Request Forgery (CSRF) vulnerability in the watermark and policy settings of the DeepDetect AI platform.

The vulnerable implementation allows an attacker to change the watermark settings without proper CSRF protection. The secure implementation uses CSRF token verification to ensure that requests are legitimate.

## 2. Vulnerability Description

The original system does not properly validate whether a POST request comes from an authorised user action.

An attacker could create a malicious website that automatically sends a request to change the watermark settings when an authenticated administrator visits the website.

This may allow unauthorised changes to important system settings.

## 3. Vulnerable Implementation

The vulnerable endpoint is:

`POST /vulnerable/settings/watermark`

The endpoint accepts requests without requiring a valid CSRF token.

Example request:

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/vulnerable/settings/watermark?enabled=false" -Method Post
```

**Expected result:**

`VULNERABLE: Watermark setting updated to false`

This shows that the setting can be changed without CSRF token verification.

## 4. Secure Implementation

The secure implementation uses Spring Security CSRF protection with `HttpSessionCsrfTokenRepository`.

The system generates a CSRF token and requires the token to be included in POST requests. Requests without a valid token are rejected.

The secure endpoint is:

`POST /secure/settings/watermark`

**CSRF token endpoint:**

`GET /csrf-token`

## 5. Testing the Secure Implementation

First, retrieve the CSRF token and store the session:

```powershell
$csrf = Invoke-RestMethod -Uri "http://localhost:8080/csrf-token" -SessionVariable csrfSession

$headers = @{ "X-CSRF-TOKEN" = $csrf.token }
```

Then, submit the request with the CSRF token:

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/secure/settings/watermark?enabled=false" -Method Post -WebSession $csrfSession -Headers $headers
```

**Expected result:**

`SECURE: Watermark setting updated to false`

A request without a valid CSRF token should be rejected with HTTP 403 Forbidden.

## 6. Mitigation

The vulnerability is mitigated by:

- Enabling CSRF protection using Spring Security.
- Generating CSRF tokens for user sessions.
- Validating CSRF tokens for sensitive POST requests.
- Rejecting requests that do not contain valid CSRF tokens.

## 7. Project Files

| File | Description |
|---|---|
| `CsrfDemoApplication.java` | Main Spring Boot application |
| `SecurityConfig.java` | Configures Spring Security and CSRF protection |
| `VulnerableCsrfController.java` | Demonstrates the vulnerable endpoint |
| `SecureCsrfController.java` | Implements the secure endpoint |
| `application.properties` | Application configuration |
| `pom.xml` | Maven dependencies and project configuration |

## 8. Technologies Used

- Java 11
- Spring Boot 2.7.18
- Spring Security
- Maven
- PowerShell (for testing HTTP requests)
