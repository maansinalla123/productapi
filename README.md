# Product API

A REST API for managing products, built with Java and Spring Boot. Data is stored in MySQL.

## Built with

- Java 25
- Spring Boot (Web, Data JPA, Validation)
- MySQL
- Maven

## Endpoints

| Method | URL | What it does |
|---|---|---|
| GET | `/products` | List all products |
| GET | `/products/{id}` | Get one product |
| POST | `/products` | Add a product |
| PUT | `/products/{id}` | Replace a product's details |
| PATCH | `/products/{id}` | Change only the fields sent |
| DELETE | `/products/{id}` | Delete a product |

Example body for POST and PUT:

```json
{ "name": "Notebook", "qty": 10, "price": 49.50 }
```

Invalid data returns 400, and a missing product returns 404.

## Run it

1. Install Java 25 and MySQL, and start MySQL.
2. Set the MySQL root password as an environment variable called `DB_PASSWORD`.
3. Run `ProductapiApplication` in IntelliJ, or run `./mvnw spring-boot:run`.
4. Open http://localhost:8080/products

The `product_db` database is created automatically.

## Project structure

- `controller`: handles web requests
- `model`: defines a product and its validation rules
- `repository`: reads and writes to MySQL
