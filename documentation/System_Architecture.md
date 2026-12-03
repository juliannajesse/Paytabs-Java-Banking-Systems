# System Architecture

## 1. Overview

The Java Banking System follows a layered architecture to separate application responsibilities.

## 2. Architecture Components

### Controller Layer
Handles incoming HTTP requests and provides REST API endpoints.

Controllers:
- AuthController
- AdminController
- ProcessingController
- TransactionController

### Service Layer
Contains the business logic.

Services:
- BankingService
- UserService

### Repository Layer
InMemoryBankStore manages application data in memory.

### Model Layer
Contains the application's data structures.

Models:
- User
- UserRole
- BankCard
- LoginRequest
- TransactionRequest
- TransactionResponse
- TransactionLog

### Security Layer
Contains authentication and security-related functionality.

Components:
- SecurityConfig
- PinHasher

## 3. Request Flow

Client
  |
  v
REST Controller
  |
  v
Service Layer
  |
  v
Repository Layer
  |
  v
Response to Client

## 4. Conclusion

The layered architecture improves code organization, maintainability and separation of responsibilities.
