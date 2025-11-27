# Payment Processor API

A robust and scalable Spring Boot REST API for processing multiple payment methods, built with modern design patterns including Strategy Pattern and Factory Pattern.

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Technologies](#technologies)
- [Architecture](#architecture)
- [Getting Started](#getting-started)
- [API Endpoints](#api-endpoints)
- [Payment Methods](#payment-methods)
- [Project Structure](#project-structure)
- [Running the Application](#running-the-application)
- [API Documentation](#api-documentation)
- [Testing](#testing)
- [Database](#database)

## 🎯 Overview

The Payment Processor API is a comprehensive payment processing system that supports multiple payment methods including credit cards, debit cards, PIX (Brazilian instant payment system), bank slips (Boleto), and digital wallets. The application is built using Spring Boot 4.0.0 and follows industry best practices for clean code, SOLID principles, and design patterns.

## ✨ Features

- **Multiple Payment Methods Support**
  - Credit Card
  - Debit Card
  - PIX (Brazilian Instant Payment)
  - Boleto (Bank Slip)
  - Digital Wallet

- **Core Functionalities**
  - Process payments with validation
  - Retrieve payment by transaction ID
  - List payments by customer ID
  - List payments by merchant ID
  - Cancel payment transactions

- **Design Patterns**
  - Strategy Pattern for payment processing
  - Factory Pattern for payment processor instantiation
  - Repository Pattern for data access

- **API Features**
  - RESTful API design
  - Request validation with Bean Validation
  - Global exception handling
  - OpenAPI/Swagger documentation
  - H2 in-memory database for development

## 🛠 Technologies

- **Java 21** - Programming language
- **Spring Boot 4.0.0** - Application framework
- **Spring Web MVC** - REST API development
- **Spring Data JPA** - Data persistence
- **H2 Database** - In-memory database for development
- **Spring Validation** - Request validation
- **SpringDoc OpenAPI 3.0.0** - API documentation
- **Maven** - Build and dependency management

## 🏗 Architecture

The application follows a layered architecture with clear separation of concerns:

```
┌─────────────────────────────────────────┐
│         Controller Layer                │
│  (REST API Endpoints & Request Handling)│
└──────────────────┬──────────────────────┘
                   │
┌──────────────────▼──────────────────────┐
│          Service Layer                  │
│  (Business Logic & Orchestration)       │
└──────────────────┬──────────────────────┘
                   │
┌──────────────────▼──────────────────────┐
│      Strategy Pattern Layer             │
│  (Payment Method Specific Processing)   │
│                                         │
│  ┌─────────────┐  ┌──────────────┐      │
│  │ Credit Card │  │     PIX      │      │
│  │  Processor  │  │   Processor  │ ...  │
│  └─────────────┘  └──────────────┘      │
└──────────────────┬──────────────────────┘
                   │
┌──────────────────▼──────────────────────┐
│       Repository Layer                  │
│  (Data Access with Spring Data JPA)     │
└──────────────────┬──────────────────────┘
                   │
┌──────────────────▼──────────────────────┐
│          H2 Database                    │
└─────────────────────────────────────────┘
```

### Design Patterns Used

1. **Strategy Pattern**: Each payment method has its own processor implementation (`CreditCardProcessor`, `PixProcessor`, `BoletoProcessor`)
2. **Factory Pattern**: `PaymentProcessorFactory` creates the appropriate payment processor based on the payment method
3. **Repository Pattern**: Spring Data JPA repositories for data access abstraction
4. **DTO Pattern**: Data Transfer Objects for request/response handling

## 🚀 Getting Started

### Prerequisites

- Java 21 or higher
- Maven 3.6+ (or use the included Maven wrapper)
- Git (optional)

### Installation

1. **Clone the repository** (if applicable):
   ```bash
   git clone <repository-url>
   cd meios-pagamento
   ```

2. **Build the project**:
   ```bash
   ./mvnw clean install
   ```

## 🎮 Running the Application

### Using Maven Wrapper

```bash
./mvnw spring-boot:run
```

### Using Java

```bash
./mvnw clean package
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

The application will start on `http://localhost:8080`

## 📚 API Endpoints

### Payment Operations

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/payments` | Create a new payment |
| GET | `/api/payments/{transactionId}` | Get payment by transaction ID |
| GET | `/api/payments/customer/{customerId}` | Get all payments by customer |
| GET | `/api/payments/merchant/{merchantId}` | Get all payments by merchant |
| PUT | `/api/payments/{transactionId}/cancel` | Cancel a payment |

### Example Requests

#### Create Payment with Credit Card

```bash
curl -X POST http://localhost:8080/api/payments \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": "customer123",
    "merchantId": "merchant456",
    "amount": 150.00,
    "paymentMethod": "CREDIT_CARD",
    "description": "Purchase of product XYZ",
    "creditCardData": {
      "cardNumber": "4111111111111111",
      "cardHolderName": "John Doe",
      "expiryDate": "12/25",
      "cvv": "123"
    }
  }'
```

#### Create Payment with PIX

```bash
curl -X POST http://localhost:8080/api/payments \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": "customer123",
    "merchantId": "merchant456",
    "amount": 99.90,
    "paymentMethod": "PIX",
    "description": "Payment via PIX",
    "pixData": {
      "pixKey": "customer@email.com",
      "pixKeyType": "EMAIL"
    }
  }'
```

#### Create Payment with Boleto

```bash
curl -X POST http://localhost:8080/api/payments \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": "customer123",
    "merchantId": "merchant456",
    "amount": 250.00,
    "paymentMethod": "BOLETO",
    "description": "Payment via Boleto",
    "boletoData": {
      "dueDate": "2025-12-31"
    }
  }'
```

#### Get Payment by Transaction ID

```bash
curl -X GET http://localhost:8080/api/payments/{transactionId}
```

#### Cancel Payment

```bash
curl -X PUT http://localhost:8080/api/payments/{transactionId}/cancel
```

## 💳 Payment Methods

### Supported Payment Methods

1. **CREDIT_CARD** - Credit card payments
   - Requires: `creditCardData` with card details
   
2. **DEBIT_CARD** - Debit card payments
   - Requires: `creditCardData` with card details
   
3. **PIX** - Brazilian instant payment system
   - Requires: `pixData` with PIX key information
   
4. **BOLETO** - Brazilian bank slip
   - Requires: `boletoData` with due date
   
5. **DIGITAL_WALLET** - Digital wallet payments
   - Can be extended based on requirements

### Payment Status

- **PENDING** - Payment initiated but not confirmed
- **APPROVED** - Payment successfully processed
- **REJECTED** - Payment rejected
- **CANCELLED** - Payment cancelled by user or system
- **FAILED** - Payment processing failed

## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/payment/processor/
│   │   ├── PaymentProcessorApplication.java    # Main application class
│   │   ├── controller/
│   │   │   └── PaymentController.java          # REST API endpoints
│   │   ├── dto/
│   │   │   ├── PaymentRequest.java             # Payment request DTO
│   │   │   ├── PaymentResponse.java            # Payment response DTO
│   │   │   ├── CreditCardData.java             # Credit card data DTO
│   │   │   ├── PixData.java                    # PIX data DTO
│   │   │   └── BoletoData.java                 # Boleto data DTO
│   │   ├── entities/
│   │   │   └── Payment.java                    # Payment entity
│   │   ├── enums/
│   │   │   ├── PaymentMethod.java              # Payment method enum
│   │   │   └── PaymentStatus.java              # Payment status enum
│   │   ├── exception/
│   │   │   └── GlobalExceptionHandler.java     # Exception handling
│   │   ├── factory/
│   │   │   └── PaymentProcessorFactory.java    # Factory for processors
│   │   ├── repository/
│   │   │   └── PaymentRepository.java          # Data access layer
│   │   ├── service/
│   │   │   └── PaymentService.java             # Business logic
│   │   └── strategy/
│   │       ├── PaymentProcessor.java           # Processor interface
│   │       ├── CreditCardProcessor.java        # Credit card processor
│   │       ├── PixProcessor.java               # PIX processor
│   │       └── BoletoProcessor.java            # Boleto processor
│   └── resources/
│       └── application.properties              # Application configuration
└── test/
    └── java/com/payment/processor/
        └── PaymentProcessorApplicationTests.java
```

## 🧪 Testing

Run the tests using Maven:

```bash
./mvnw test
```

Run tests with coverage:

```bash
./mvnw test jacoco:report
```

## 📖 API Documentation

The API documentation is automatically generated using SpringDoc OpenAPI.

### Accessing Swagger UI

Once the application is running, access the interactive API documentation at:

```
http://localhost:8080/swagger-ui.html
```

### OpenAPI Specification

The OpenAPI specification in JSON format is available at:

```
http://localhost:8080/v3/api-docs
```

## 💾 Database

The application uses **H2 in-memory database** for development purposes.

### H2 Console

Access the H2 database console at:

```
http://localhost:8080/h2-console
```

**Connection Details:**
- **JDBC URL**: `jdbc:h2:mem:paymentdb`
- **Username**: `sa`
- **Password**: _(empty)_

### Database Schema

The application automatically creates the following table:

**Payment Table**
- `id` (Primary Key)
- `transaction_id` (Unique)
- `customer_id`
- `merchant_id`
- `amount`
- `payment_method`
- `payment_status`
- `description`
- `created_at`
- `updated_at`
- Additional fields for payment method specific data

## 🔧 Configuration

The application can be configured through `application.properties`:

```properties
# Server Configuration
server.port=8080

# Database Configuration
spring.datasource.url=jdbc:h2:mem:paymentdb
spring.datasource.username=sa
spring.datasource.password=

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect

# H2 Console
spring.h2.console.enabled=true
```

## 📝 Best Practices

This project implements several best practices:

1. **Clean Code**: Meaningful names, single responsibility principle
2. **SOLID Principles**: Interface segregation, dependency inversion
3. **Design Patterns**: Strategy, Factory, Repository patterns
4. **Validation**: Input validation using Bean Validation
5. **Exception Handling**: Global exception handler for consistent error responses
6. **Documentation**: OpenAPI/Swagger for API documentation
7. **Separation of Concerns**: Layered architecture
8. **DTOs**: Data Transfer Objects for API contracts

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

## 👥 Authors

- Your Name - Initial work

## 🙏 Acknowledgments

- Spring Boot team for the excellent framework
- Community contributors and maintainers

---

**Note**: This is a demonstration project. For production use, ensure proper security measures, use a production-grade database, implement authentication/authorization, and add comprehensive monitoring and logging.
