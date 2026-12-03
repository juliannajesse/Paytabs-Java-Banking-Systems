# API Documentation – Java Banking System

## 1. Introduction

This document describes the REST API endpoints implemented in the Java Banking System.

Base URL: http://localhost:8083

## 2. Authentication API

### Admin and Customer Login

- Endpoint: POST /auth/login
- Description: Authenticates users using login credentials.
- Content-Type: application/json

## 3. Admin API

### View Transaction History

- Endpoint: GET /admin/transactions
- Description: Retrieves transaction history.
- Access: ADMIN role only.

## 4. Transaction Processing API

### Process Banking Transaction

- Endpoint: POST /process
- Description: Processes banking transactions after validating card details, PIN and transaction information.

## 5. Transaction API

### Submit Transaction

- Endpoint: POST /transaction
- Description: Handles transaction requests through the transaction controller.

## 6. HTTP Methods

| Method | Purpose |
|---|---|
| GET | Retrieve information |
| POST | Submit or process information |

## 7. Security

Protected endpoints use Spring Security authentication and authorization.

Administrative endpoints are restricted to authorized administrators.

## 8. Testing

The APIs were tested using cURL commands with JSON request payloads.

Test scenarios included successful login, invalid credentials, successful transactions, invalid PIN and insufficient balance.
