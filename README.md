# Java Banking System

A simplified banking application developed using Java and Spring Boot as part of the PayTabs technical assessment.

## Features

- Admin and Customer authentication
- Role-based access control
- Card and PIN validation
- Banking transaction processing
- Account top-up
- Cash withdrawal
- Insufficient balance validation
- Transaction history
- Security using Spring Security

## Technologies

- Java
- Spring Boot
- Spring Security
- Maven
- REST API
- JSON

## Project Structure

src/main/java/com/paytabs/banking_system/
|
|-- controller/
|-- service/
|-- repository/
|-- model/
|-- security/

documentation/
screenshots/

pom.xml

## Running the Application

1. Clone or download the repository.
2. Navigate to the project directory.
3. Run the application:

./mvnw spring-boot:run

4. The application runs on the configured server port.

## Testing

REST APIs were tested using cURL.

Test scenarios include:
- Admin login
- Customer login
- Invalid login
- Successful top-up
- Successful withdrawal
- Invalid PIN
- Insufficient balance
- Restricted admin access

## Documentation

Refer to the documentation folder for:
- Project Overview
- System Architecture
- API Documentation
- Test Cases
- Security Documentation

## Screenshots

Refer to the screenshots folder for application testing evidence.

## Note

This project is a simplified banking proof of concept. It uses an in-memory repository and is intended for assessment and demonstration purposes.
