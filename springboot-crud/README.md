# Simple CRUD API — Spring Boot

A minimal Product CRUD REST API built with Spring Boot, Spring Data JPA, and an in-memory H2 database.

## Requirements
- Java 17+
- Maven 3.6+

## Run the app

```bash
mvn spring-boot:run
```

The app starts on `http://localhost:8080`.

## Endpoints

| Method | Endpoint              | Description         |
|--------|-----------------------|----------------------|
| POST   | `/api/products`       | Create a product     |
| GET    | `/api/products`       | Get all products     |
| GET    | `/api/products/{id}`  | Get one product      |
| PUT    | `/api/products/{id}`  | Update a product     |
| DELETE | `/api/products/{id}`  | Delete a product     |

## Example requests

**Create a product**
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name": "Laptop", "price": 999.99, "quantity": 10}'
```

**Get all products**
```bash
curl http://localhost:8080/api/products
```

**Get one product**
```bash
curl http://localhost:8080/api/products/1
```

**Update a product**
```bash
curl -X PUT http://localhost:8080/api/products/1 \
  -H "Content-Type: application/json" \
  -d '{"name": "Laptop Pro", "price": 1299.99, "quantity": 5}'
```

**Delete a product**
```bash
curl -X DELETE http://localhost:8080/api/products/1
```

## H2 Database Console

Visit `http://localhost:8080/h2-console` while the app is running.
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: *(leave blank)*

## Project structure

```
src/main/java/com/example/demo/
├── DemoApplication.java          # main entry point
├── model/Product.java            # JPA entity with validation
├── repository/ProductRepository.java   # Spring Data JPA repository
├── service/ProductService.java   # business logic
├── service/ProductNotFoundException.java
└── controller/
    ├── ProductController.java    # REST endpoints
    └── GlobalExceptionHandler.java  # clean JSON error responses
```

## Notes
- Data is in-memory (H2) and resets every time the app restarts. Swap the datasource in `application.properties` for MySQL/PostgreSQL to persist data.
- Validation is enabled (`@NotBlank`, `@Positive`, etc.) — invalid requests return a 400 with field-level error messages.
- Not found requests return a clean 404 JSON response instead of a stack trace.
