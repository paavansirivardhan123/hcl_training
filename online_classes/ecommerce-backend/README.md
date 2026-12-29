# E-Commerce Backend (Spring Boot)

A Spring Boot backend application implementing **Product CRUD operations**, **FakeStore API integration**, **Spring Data JPA pagination & sorting**, **input validation (`@Valid`)**, and **centralized exception handling (`GlobalExceptionHandler`)**.

## Tech Stack

- **Java 17**
- **Spring Boot 3.4.1** (Web, Data JPA, Validation)
- **H2 In-Memory Database**
- **Maven**

## Project Structure

```text
ecommerce-backend/
├── pom.xml
├── postman_collection.json
├── README.md
└── src/
    ├── main/
    │   ├── java/com/hcl/training/ecommerce/
    │   │   ├── EcommerceApplication.java
    │   │   ├── controller/
    │   │   │   ├── FakeStoreController.java
    │   │   │   └── ProductController.java
    │   │   ├── dto/
    │   │   │   ├── ErrorResponse.java
    │   │   │   ├── FakeStoreProductDto.java
    │   │   │   ├── PagedResponse.java
    │   │   │   ├── ProductRequest.java
    │   │   │   └── ProductResponse.java
    │   │   ├── exception/
    │   │   │   ├── ExternalServiceException.java
    │   │   │   ├── GlobalExceptionHandler.java
    │   │   │   └── ResourceNotFoundException.java
    │   │   ├── model/
    │   │   │   └── Product.java
    │   │   ├── repository/
    │   │   │   └── ProductRepository.java
    │   │   └── service/
    │   │       ├── FakeStoreService.java
    │   │       └── ProductService.java
    │   └── resources/
    │       └── application.properties
    └── test/
        └── java/com/hcl/training/ecommerce/
            └── EcommerceApplicationTests.java
```

## Running the Application

```bash
mvn spring-boot:run
```

The server starts on `http://localhost:8080`.

- **H2 Console:** `http://localhost:8080/h2-console`
  - JDBC URL: `jdbc:h2:mem:ecommercedb`
  - Username: `sa` (password blank)

## API Endpoints

### Local Product CRUD (`/api/products`)

| Method | Endpoint | Description | Status Codes |
|---|---|---|---|
| `POST` | `/api/products` | Create a new product (`@Valid`) | `201 Created`, `400 Bad Request` |
| `GET` | `/api/products?page=0&size=10&sortBy=id&sortDir=asc&category=` | Get paginated & sorted products (optional category filter) | `200 OK` |
| `GET` | `/api/products/{id}` | Get product by ID | `200 OK`, `404 Not Found` |
| `PUT` | `/api/products/{id}` | Update product by ID (`@Valid`) | `200 OK`, `400 Bad Request`, `404 Not Found` |
| `DELETE` | `/api/products/{id}` | Delete product by ID | `200 OK`, `404 Not Found` |

### FakeStore API Integration (`/api/fakestore`)

| Method | Endpoint | Description | Status Codes |
|---|---|---|---|
| `GET` | `/api/fakestore/products` | Fetch all products from FakeStore API | `200 OK`, `502 Bad Gateway` |
| `GET` | `/api/fakestore/products/{id}` | Fetch single product from FakeStore API | `200 OK`, `404 Not Found`, `502 Bad Gateway` |
| `GET` | `/api/fakestore/products/categories` | Fetch all categories from FakeStore API | `200 OK`, `502 Bad Gateway` |
| `GET` | `/api/fakestore/products/category/{category}` | Fetch FakeStore products by category | `200 OK`, `502 Bad Gateway` |
| `POST` | `/api/fakestore/sync` | Import all FakeStore products into local H2 DB | `201 Created`, `502 Bad Gateway` |

## Sample Request (`POST /api/products`)

```json
{
  "title": "Wireless Mouse",
  "price": 29.99,
  "description": "Ergonomic wireless mouse with USB-C",
  "category": "electronics",
  "imageUrl": "https://example.com/mouse.jpg",
  "stock": 50
}
```

## Validation & Error Handling

Invalid payloads return `400 Bad Request` with field-level details from `GlobalExceptionHandler`:

```json
{
  "timestamp": "2026-12-29T15:35:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed for one or more fields",
  "path": "/api/products",
  "fieldErrors": {
    "title": "Product title is required",
    "price": "Price must be greater than 0"
  }
}
```

## Testing

### Automated Tests

```bash
mvn test
```

### Postman

Import [`postman_collection.json`](./postman_collection.json) into Postman and run the requests against `http://localhost:8080`.
