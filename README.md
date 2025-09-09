# Microservices with Spring Cloud Eureka Demo

This project is a Proof of Concept (PoC) demonstrating the implementation of service discovery using Spring Cloud Netflix Eureka in a microservices architecture.

## Project Structure

The project consists of three main components:

1. **Eureka Server** (`eureka-server`): The service registry server where all microservices register themselves
2. **Order Service** (`order-service`): A microservice that handles order operations and communicates with the Payment Service
3. **Payment Service** (`payment-service`): A microservice that handles payment processing

## Architecture Overview

- The Eureka Server acts as the service registry where all microservices register themselves
- The Order Service and Payment Service are Eureka clients (also known as Eureka Instances)
- Services can discover and communicate with each other through the Eureka Server without hardcoding URLs
- Jersey client is used for REST communication between services

## Components Description

### Eureka Server
- Acts as the service registry
- Runs on default port 8761
- Provides a dashboard to view registered services

### Order Service
- Registers itself with Eureka Server
- Provides endpoints for order management
- Communicates with Payment Service for payment processing
- Uses Jersey client for making HTTP requests

### Payment Service
- Registers itself with Eureka Server
- Handles payment processing requests
- Provides REST endpoints for payment operations

## How to Run

1. Start the Eureka Server first:
   ```bash
   cd eureka-server
   ./mvnw spring-boot:run
   ```

2. Start the Payment Service:
   ```bash
   cd payment-service
   ./mvnw spring-boot:run
   ```

3. Start the Order Service:
   ```bash
   cd order-service
   ./mvnw spring-boot:run
   ```

## Accessing the Services

- Eureka Dashboard: http://localhost:8761
- Order Service: http://localhost:8080
- Payment Service: http://localhost:8081

## Purpose of this PoC

This PoC demonstrates:
- How to implement service discovery in a microservices architecture
- How services can register themselves with Eureka Server
- How services can discover and communicate with each other dynamically
- The basic setup required for a Spring Cloud Netflix Eureka implementation

## Note

This is a demonstration project and should not be used as-is in production. In a production environment, you would need to add:
- Proper error handling
- Security measures
- Load balancing
- Circuit breakers
- Monitoring and logging
- Configuration management

## Technologies Used

- Spring Boot - 4.0.0 (M2)
- Spring Cloud Netflix Eureka
- Jersey Client
- Java - 24
- Maven
