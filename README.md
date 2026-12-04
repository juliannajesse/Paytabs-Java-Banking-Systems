Simplified Banking and Transaction Processing System

1. Project Overview

The Simplified Banking System is a Java-based application developed using Spring Boot as part of an internship technical assessment.

The project demonstrates the implementation of core banking operations and a simplified card transaction processing workflow.

The system is designed to simulate how a payment processing application receives transaction requests, validates card information, authenticates customers, processes financial operations and maintains transaction records.

The application supports withdrawal and top-up operations while incorporating security mechanisms such as SHA-256 PIN hashing and role-based access control.

The implementation focuses on backend development, REST API integration, transaction validation, service-layer processing, security and transaction monitoring.

2. Project Objectives

The primary objectives of this project are:

* Develop a simplified banking application using Java and Spring Boot.
* Implement REST APIs for transaction processing.
* Validate card numbers and customer PINs.
* Implement card-based transaction routing.
* Support withdrawal and top-up operations.
* Maintain and update card balances.
* Implement SHA-256 hashing for PIN verification.
* Maintain transaction logs.
* Implement authentication and role-based access.
* Provide administrative transaction monitoring.
* Allow customers to access their own banking information.
* Demonstrate API testing and application execution.

3. Technologies Used

Programming Language: Java

Backend Framework: Spring Boot

Security Framework: Spring Security

Build Tool: Apache Maven

API Architecture: REST APIs

Data Storage: In-memory storage

Cryptographic Algorithm: SHA-256

Development Environment: Visual Studio Code

Testing Tools: curl and Postman

4. System Architecture

The assessment describes two interconnected components.

System 1 – Transaction Routing

System 1 acts as the initial transaction processing layer.

It receives transaction requests from clients and performs basic request validation.

The validation includes checking whether the required card number, PIN, transaction type and amount are provided.

It also verifies that the amount is positive and the transaction type is supported.

Card range validation is performed before forwarding the transaction for further processing.

For this assessment, transactions involving supported card numbers beginning with the digit 4 are routed for further processing.

Unsupported card ranges are rejected with an appropriate response.

System 2 – Card Validation and Transaction Processing

System 2 is responsible for validating the card information and processing the financial transaction.

It verifies whether the requested card exists, checks the customer’s PIN using SHA-256 hashing and validates the transaction conditions.

For withdrawal requests, the system checks whether sufficient balance is available.

For top-up requests, the balance is increased after successful validation.

The result of the transaction is recorded and returned to the requesting component.

5. Core Application Features

Card Validation

The application validates card information before allowing a transaction.

The validation process checks whether the requested card exists in the in-memory storage.

Only valid and eligible cards are allowed to proceed to PIN authentication and transaction processing.

PIN Authentication

Customer PIN verification is implemented using SHA-256 hashing.

The PIN received from the request is hashed and compared against the stored PIN hash.

This ensures that the application does not need to store plaintext PIN values for authentication.

Withdrawal Processing

The withdrawal functionality allows customers to deduct a specified amount from their available card balance.

Before processing the transaction, the application validates the card, PIN and transaction amount.

It also verifies that the available balance is sufficient.

If all validations succeed, the requested amount is deducted and the updated balance is returned.

Top-up Processing

The top-up functionality allows customers to add funds to their existing card balance.

The application validates the transaction request and updates the balance after successful authentication.

The operation is also recorded in the transaction history.

Transaction Logging

The application maintains transaction records for monitoring and tracking purposes.

Transaction records include information such as:

* Transaction ID.
* Masked card number.
* Transaction type.
* Transaction amount.
* Transaction status.
* Transaction response message.

Sensitive PIN information is not included in transaction logs.

Role-Based Access Control

The application incorporates role-based access for different users.

Super Admin

The Super Admin is responsible for monitoring transactions across the system.

Administrative access is intended to provide visibility into transaction records and system activity.

Customer

The Customer role is intended to provide access to individual banking information.

Customer functionality includes viewing available balance, accessing personal transaction history and initiating supported banking operations.

Access to customer information should be restricted to the authenticated customer.

6. Application Security

Security is an important consideration in financial applications.

The project incorporates SHA-256 hashing for PIN verification.

The application also uses Spring Security to manage authentication and restrict access to protected resources.

Important security considerations include:

* PIN hashing before verification.
* Avoiding plaintext PIN storage.
* Avoiding sensitive authentication information in logs.
* Restricting administrative functionality.
* Applying role-based authorization.
* Validating transaction requests.
* Masking card numbers in transaction records.

The application is developed as a proof of concept. A production banking application would require additional controls such as secure password hashing, stronger session management, encrypted communication, persistent audit logging and comprehensive access monitoring.

7. Backend Components

The application follows a layered backend structure to separate different responsibilities.

Controller Layer

Controllers receive HTTP requests and return appropriate responses.

They provide the REST API interface through which clients interact with the application.

Service Layer

The service layer contains the main banking business logic.

It handles transaction validation, card verification, PIN authentication, balance updates and transaction processing.

Repository Layer

The repository component manages access to the application’s in-memory data.

It maintains card information and transaction-related records during application execution.

Security Layer

The security components handle PIN hashing and authentication-related operations.

Model Layer

The model classes represent the application’s banking data, including card details, transaction requests and transaction responses.

8. API Documentation

The application provides REST endpoints for authentication and banking operations.

The following examples illustrate the intended API usage. Endpoint paths and request fields should match the controllers implemented in the repository.

Authentication

The authentication endpoint allows users to submit their login credentials.

Example:

curl -i -X POST http://localhost:8083/auth/login \
-H "Content-Type: application/json" \
-d '{"username":"admin","password":"admin123"}'

The server validates the credentials and applies the configured authentication mechanism.

Transaction Processing

The transaction processing functionality accepts withdrawal and top-up requests.

The assessment defines the transaction request structure using a card number, PIN, transaction type and amount.

Example withdrawal request:

{
  "cardNumber": "4123456789012345",
  "pin": "1234",
  "type": "withdraw",
  "amount": 200
}

Example top-up request:

{
  "cardNumber": "4123456789012345",
  "pin": "1234",
  "type": "topup",
  "amount": 500
}

The application validates the transaction request and returns an appropriate response.

Transaction API Testing

The transaction processing endpoint can be tested using curl with the actual endpoint path configured in the transaction controller.

Example request format:

curl -i -X POST http://localhost:8083/transaction \
-H "Content-Type: application/json" \
-d '{"cardNumber":"4123456789012345","pin":"1234","type":"withdraw","amount":200}'

Balance Enquiry

The balance enquiry functionality retrieves the current balance associated with a card.

The exact endpoint depends on the implemented controller mapping.

Transaction History

The transaction history functionality retrieves records associated with banking operations.

The system maintains transaction information to support monitoring and review.

9. Transaction Validation

The application performs several validation checks before processing transactions.

Card Validation

The system checks whether the requested card exists.

PIN Validation

The submitted PIN is hashed using SHA-256 and compared with the stored PIN hash.

Amount Validation

The transaction amount must be greater than zero.

Transaction Type Validation

Only the supported transaction types, withdrawal and top-up, are accepted.

Balance Validation

Withdrawal requests are checked against the available card balance.

Card Range Validation

The routing component checks whether the card number belongs to the supported card range.

Transactions involving unsupported card ranges are rejected.

10. Installation and Setup

Prerequisites

The following software is required:

* Java Development Kit.
* Apache Maven.
* Git.
* Visual Studio Code or another Java development environment.

Verify Java installation:

java -version

Verify Maven installation:

mvn -version

Clone the repository:

git clone https://github.com/juliannajesse/Paytabs-Java-Banking-Systems.git

Navigate to the project directory:

cd Paytabs-Java-Banking-Systems

11. Running the Application

The project uses Maven for dependency management and application execution.

To build the project:

mvn clean install

To start the Spring Boot application:

mvn spring-boot:run

Alternatively, the Maven wrapper included in the repository can be used:

./mvnw spring-boot:run

The application runs on its configured server port.

For the current local development environment, the application has been tested using port 8083.

Base address:

http://localhost:8083

12. Testing and Validation

The application can be tested using curl or Postman.

The testing process focuses on verifying the main banking operations and security validations.

The important test scenarios include:

Successful Withdrawal

A valid card and PIN are provided with a positive withdrawal amount.

The system validates the request, deducts the amount and updates the balance.

Successful Top-up

A valid card and PIN are provided with a positive top-up amount.

The system increases the available balance.

Invalid Card

A transaction involving a card that does not exist should be rejected.

Invalid PIN

A transaction involving an incorrect PIN should be declined.

Insufficient Balance

A withdrawal request exceeding the available balance should be rejected.

Invalid Amount

Zero or negative transaction amounts should not be accepted.

Unsupported Card Range

Card numbers outside the supported card range should not be routed for processing.

Administrative Access

The Super Admin should be able to access the administrative transaction monitoring functionality when properly authenticated and authorized.

Customer Access

Customers should be restricted to their own banking information and transaction records.

13. Data Storage

The application uses in-memory storage for the proof-of-concept implementation.

Card information and transaction records are maintained during application execution.

This approach keeps the implementation lightweight and avoids the need for an external database configuration.

However, the data is temporary and may be lost when the application restarts.

14. Project Structure

The repository is organized according to the Spring Boot application structure.

src/main/java/

Contains the Java source code.

The application source includes the following major components:

* Controller classes for handling HTTP requests.
* Service classes for banking business logic.
* Repository classes for in-memory data management.
* Model classes for transaction and card information.
* Security classes for authentication and PIN hashing.

src/main/resources/

Contains application configuration resources.

src/test/

Contains the available test source files.

pom.xml

Contains Maven dependencies and project configuration.

documentation/

Contains additional implementation and setup documentation.

screenshots/

Contains supporting screenshots of application execution and testing.

15. Screenshots and Evidence

The screenshots directory contains evidence of the application’s execution and validation.

The evidence should demonstrate:

* Successful application startup.
* Authentication testing.
* Transaction processing.
* PIN validation.
* Transaction logging.
* Administrative access.
* Customer functionality.
* Balance updates.
* Error handling.

These screenshots provide supporting evidence of the implemented functionality.

16. Limitations

This application is developed as a simplified proof of concept for an internship assessment.

The implementation uses in-memory storage rather than a persistent banking database.

It is intended to demonstrate core transaction processing and security concepts rather than serve as a production banking platform.

The availability of individual UI features and role-specific operations depends on the implemented application components.

17. Conclusion

The Simplified Banking System demonstrates the implementation of fundamental banking operations using Java and Spring Boot.

The project combines REST API development, card validation, PIN authentication, transaction processing, balance management and transaction logging.

It also introduces important application security concepts through SHA-256 hashing and role-based access control.

Through this implementation, practical experience was gained in developing backend services, organizing application components, handling HTTP requests, validating financial transactions and testing application functionality.

The project provides a foundation for understanding how simplified banking and payment processing applications are designed and implemented.
