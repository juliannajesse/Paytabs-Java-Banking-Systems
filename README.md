# Paytabs-Java-Banking-Systems
A simplified banking application developed using Java and Spring Boot, featuring Admin and Customer authentication, role-based access control, card and PIN validation, transaction processing, and transaction history management. Developed as part of the PayTabs Technical Assessment.

PayTabs Java Banking System

Project Overview

The Java Banking System is a simplified banking application developed as part of the PayTabs Technical Assessment.

The main objective of this project is to develop a basic banking application that supports user authentication, role-based access control, card and PIN validation, and transaction processing.

The application provides two types of users: Admin and Customer. Admin users can access administrative functionalities such as viewing transaction history, while customers can perform banking transactions such as account top-ups and withdrawals.

The project was developed using Java and Spring Boot, with REST APIs used for communication between the client and the application.

Technologies Used

* Java
* Spring Boot
* Spring Security
* Maven
* REST APIs
* JSON
* Git and GitHub
* cURL for API testing

Development Process

Step 1: Project Setup

I started by creating a Spring Boot project with Maven as the build tool.

The required dependencies were added to the project, including Spring Web and Spring Security.

The initial project structure was organized into different packages to make the application easier to develop and maintain.

Step 2: Creating the Application Structure

I followed a layered architecture to separate different responsibilities within the application.

The project contains the following packages:

* Controller: Handles incoming HTTP requests and REST API endpoints.
* Service: Contains the main business logic for authentication and banking operations.
* Repository: Manages application data using an in-memory storage approach.
* Model: Contains the classes required to represent users, bank cards, login requests and transaction details.
* Security: Handles application security, authentication and PIN hashing functionality.

Step 3: User Authentication

I implemented login functionality for both Admin and Customer users.

The AuthController handles login requests, while the UserService manages user-related operations.

Spring Security was used to protect application endpoints and control access to different functionalities.

Step 4: Role-Based Access Control

The application supports two user roles: ADMIN and CUSTOMER.

I configured security rules to ensure that administrative functionalities are accessible only to authorized administrators.

I also tested whether a customer could access restricted administrative endpoints and verified that unauthorized access was denied.

Step 5: Card and PIN Validation

I implemented card and PIN validation as part of the transaction processing functionality.

The application checks the submitted card details and PIN before processing a transaction.

A separate PinHasher component was included for PIN hashing-related functionality.

Step 6: Transaction Processing

I implemented the banking transaction functionality to support:

* Account top-up.
* Cash withdrawal.
* PIN verification.
* Transaction amount validation.
* Insufficient balance validation.

The BankingService handles the main transaction processing logic.

The application ensures that invalid PINs, non-positive transaction amounts and withdrawals exceeding the available balance are rejected.

Step 7: Transaction History

I implemented transaction logging to maintain records of banking operations.

The transaction details are managed through the application repository.

An administrative endpoint was also implemented to retrieve transaction history.

Step 8: API Testing

After implementing the main functionalities, I tested the application using cURL commands through the terminal.

Different test scenarios were performed to verify the application’s behaviour.

These included:

* Successful Admin login.
* Successful Customer login.
* Invalid login credentials.
* Successful account top-up.
* Successful withdrawal.
* Invalid PIN.
* Insufficient account balance.
* Customer attempting to access restricted Admin functionality.
* Retrieving transaction history.

The application returned appropriate responses for successful and unsuccessful operations.

API Endpoints

The application provides the following REST API endpoints:

* POST /auth/login – Handles Admin and Customer login.
* GET /admin/transactions – Retrieves transaction history for authorized administrators.
* POST /process – Handles banking transaction processing.
* POST /transaction – Accepts transaction requests through the transaction controller.

The application runs locally on port 8083.

Project Structure

The project is organized into the following directories:

* src/main/java – Contains the Java application source code.
* controller – Contains REST API controllers.
* service – Contains business logic.
* repository – Contains in-memory data management.
* model – Contains application data models.
* security – Contains security configuration and PIN hashing functionality.
* src/main/resources – Contains application configuration.
* src/test – Contains application test files.
* screenshots – Contains screenshots of the API testing results.
* documentation – Contains project overview, system architecture, API documentation, security documentation and test cases.

How to Run the Project

1. Clone the repository from GitHub.
2. Open the project in an IDE such as IntelliJ IDEA or VS Code.
3. Make sure Java and Maven are installed.
4. Navigate to the project directory in the terminal.
5. Run the following command:

./mvnw spring-boot:run

6. Wait for the Spring Boot application to start successfully.
7. Test the REST API endpoints using cURL or another API testing tool.

Screenshots

The screenshots folder contains evidence of the application testing process, including:

* Admin login.
* Customer login.
* Invalid login.
* Successful top-up.
* Successful withdrawal.
* Invalid PIN.
* Insufficient balance.
* Customer access restriction.
* Admin transaction history.

Challenges and Learning Outcomes

While developing this project, I gained practical experience in building REST APIs using Spring Boot and organizing a Java application using a layered architecture.

I also learned how to configure Spring Security, implement role-based access control, validate transaction requests, handle API responses and test endpoints using cURL.

This project helped me understand how different components of a basic banking application work together.

Conclusion

Through this project, I successfully developed a simplified Java Banking System demonstrating authentication, authorization, card and PIN validation, and transaction processing.

The project provided valuable hands-on experience with Java, Spring Boot, REST APIs and application security.

This application is developed as a proof of concept for the PayTabs Technical Assessment.
