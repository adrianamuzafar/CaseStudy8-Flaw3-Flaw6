Flaw 6 – CSRF on Watermark & Policy Settings

Case Study 8: DeepDetect AI

1. Project Overview

This project demonstrates a Cross-Site Request Forgery (CSRF) vulnerability in the watermark and policy settings of the DeepDetect AI platform.

The vulnerable implementation allows attackers to change watermark settings without proper CSRF protection. The secure implementation uses CSRF token verification to ensure that requests are legitimate.

2. What is the Vulnerability?

Cross-Site Request Forgery (CSRF) is an attack that tricks an authenticated user into performing unwanted actions on a website without their knowledge.

In this case, an attacker can create a malicious website that automatically sends a request to change the watermark settings when an administrator visits the website.

3. Vulnerable Implementation

The vulnerable endpoint is:

POST /vulnerable/settings/watermark

This endpoint accepts POST requests without requiring a valid CSRF token.

Example request:

Invoke-RestMethod -Uri "http://localhost:8080/vulnerable/settings/watermark?enabled=false" -Method Post

Expected output:

VULNERABLE: Watermark setting updated to false

This shows that the watermark setting can be changed without CSRF token verification.

4. Secure Implementation

The secure implementation uses Spring Security CSRF protection with HttpSessionCsrfTokenRepository.

The system generates a CSRF token and requires the token to be included in POST requests. Requests without a valid token are rejected.

The secure endpoint is:

POST /secure/settings/watermark

The CSRF token can be obtained from:

GET /csrf-token

5. Testing the Secure Implementation

First, retrieve the CSRF token and store the session:

$csrf = Invoke-RestMethod -Uri "http://localhost:8080/csrf-token" -SessionVariable csrfSession

$headers = @{ "X-CSRF-TOKEN" = $csrf.token }

Next, submit the request with the CSRF token:

Invoke-RestMethod -Uri "http://localhost:8080/secure/settings/watermark?enabled=false" -Method Post -WebSession $csrfSession -Headers $headers

Expected output:

SECURE: Watermark setting updated to false

A request without a valid CSRF token should be rejected with HTTP 403 Forbidden.

6. Mitigation

The vulnerability is mitigated through the following methods:

Enable CSRF protection using Spring Security.

Generate CSRF tokens for user sessions.

Validate CSRF tokens for sensitive POST requests.

Reject requests that do not contain valid CSRF tokens.

7. Project Files

CsrfDemoApplication.java – Main Spring Boot application.

SecurityConfig.java – Configures Spring Security and CSRF protection.

VulnerableCsrfController.java – Demonstrates the vulnerable endpoint.

SecureCsrfController.java – Implements the secure endpoint.

application.properties – Application configuration.

pom.xml – Maven dependencies and project configuration.

8. Technologies Used

Java 11

Spring Boot 2.7.18

Spring Security

Maven

PowerShell (for testing HTTP requests)

9. Conclusion

This project demonstrates how CSRF attacks can affect important system settings and how enabling CSRF protection helps prevent unauthorised requests. By implementing CSRF token verification, the system becomes more secure.
