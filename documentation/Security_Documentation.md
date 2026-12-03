# Security Documentation

## 1. Introduction

Security is an important component of the Java Banking System.

The application implements authentication and role-based authorization using Spring Security.

## 2. Authentication

Users must authenticate before accessing protected application functionality.

The application provides login functionality for Admin and Customer users.

## 3. Role-Based Authorization

The system supports two user roles:

- ADMIN
- CUSTOMER

Administrative functionality is restricted to authorized administrators.

Customers are prevented from accessing restricted administrative endpoints.

## 4. PIN Validation

The application validates card PINs before processing banking transactions.

The PinHasher component is used for PIN hashing-related functionality.

## 5. Transaction Validation

The application performs validation to prevent:
- Invalid PIN transactions.
- Non-positive transaction amounts.
- Withdrawals exceeding the available balance.

## 6. Conclusion

The security implementation helps protect banking operations through authentication, authorization and transaction validation.
