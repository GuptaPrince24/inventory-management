# Inventory Management System – Microservices

This repository contains a simple **Inventory Management System** implemented using **Spring Boot microservices** as part of the technical assignment.

## Services
- **Inventory Service** (Port 8080)
- **Order Service** (Port 8081)

## Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA
- H2 In-memory DB
- Liquibase
- Mockito & JUnit 5
- Docker & Docker Compose

## How to Run Using Docker Compose (Recommended)

### Note:
After running with docker, user can simply use index.html page to quickly test the APIs without Postman.

### Prerequisites
- Docker
- Docker Compose

### Steps
```bash
git clone <your-repo-url>
cd inventory-management
cd inventory-service
mvn clean package -DskipTests
cd ../order-service
mvn clean package -DskipTests
docker-compose up --build
```

### Services URLs
- Inventory Service: http://localhost:8080
- Order Service: http://localhost:8081

---

## How to Run Manually (Without Docker)

### Prerequisites
- Java 17
- Maven

### Inventory Service
```bash
cd inventory-service
mvn clean spring-boot:run
```

### Order Service (new terminal)
```bash
cd order-service
mvn clean spring-boot:run
```

---

## API Examples

### Get Inventory
```bash
curl http://localhost:8080/inventory/1001
```

API Response
```json
{
    "productId": 1001,
    "productName": "Laptop",
    "batches": [
        {
            "batchId": 1,
            "quantity": 68,
            "expiryDate": "2026-06-25"
        }
    ]
}
```

### Place Order
```bash
curl --location 'http://localhost:8081/order' \
--header 'Content-Type: application/json' \
--data '{
  "productId": 1001,
  "quantity": 67
}'
```

API Response
```json
{
    "orderId": 1,
    "productId": 1001,
    "productName": "Laptop",
    "quantity": 67,
    "status": "PLACED",
    "reservedFromBatchIds": [
        1
    ],
    "message": "Order placed. Inventory reserved."
}
```

---

## Testing

Run unit tests (Mockito + JUnit):
```bash
cd inventory-service
mvn test
cd ../order-service
mvn test
```

---

## Notes
- Inventory data is preloaded using Liquibase CSV
- Orders are created dynamically via API
- Inventory Service is the source of truth for product data
- Proper error handling is implemented for insufficient inventory

---

## Author
Prince Gupta – Inventory Management System
