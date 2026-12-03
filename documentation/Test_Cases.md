cat > documentation/Test_Cases.md <<'EOF'
# Java Banking System – Test Cases

## 1. Introduction

This document describes the testing performed on the Java Banking System developed using Spring Boot.

The application is tested for authentication, role-based authorization, card validation, PIN verification and transaction processing.

## 2. Test Environment

- Programming Language: Java
- Framework: Spring Boot
- Build Tool: Maven
- Testing Method: REST API Testing using cURL
- Operating System: macOS

## 3. Test Cases

| Test ID | Test Scenario | Expected Result | Status |
|---|---|---|---|
| TC01 | Admin Login | Admin successfully authenticates | Passed |
| TC02 | Customer Login | Customer successfully authenticates | Passed |
| TC03 | Invalid Login Credentials | Authentication rejected | Passed |
| TC04 | Successful Top-up | Account balance increases | Passed |
| TC05 | Successful Withdrawal | Account balance decreases | Passed |
| TC06 | Invalid PIN | Transaction rejected | Passed |
| TC07 | Insufficient Balance | Withdrawal rejected | Passed |
| TC08 | Customer Accessing Admin Endpoint | Access denied | Passed |
| TC09 | Admin Transaction History | Transaction records displayed | Passed |

## 4. Test Results

The application was tested using different authentication and transaction scenarios.

The tests verified that valid transactions are processed successfully and invalid requests are rejected.

Role-based access control was also verified to ensure that customers cannot access restricted administrative functionality.

## 5. Conclusion

The testing process verified the major functionalities of the Java Banking System, including authentication, authorization, PIN validation and transaction processing.
EOF