# Inventory Management System

A simple Spring Boot REST API for managing product inventory, built with Spring Data JPA.

## Features

This project supports creating, reading, updating, and deleting products. It also supports searching products by category, searching products by a name keyword, and filtering products by a price range. All searches are case-insensitive.

## Tech Stack

Java, Spring Boot, Spring Data JPA, and Maven.

## Getting Started

Clone the repository, then navigate to the SpringbootRestAPIProject directory. Run the command mvnw spring-boot:run (or mvnw.cmd spring-boot:run on Windows). The API will then be available at http://localhost:8080.

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|--------------|
| GET | /products | Get all products |
| GET | /products/{id} | Get a product by ID |
| POST | /products/add | Add a new product |
| PUT | /products/update/{id} | Update a product |
| DELETE | /products/delete/{id} | Delete a product |
| GET | /products/search/category/{category} | Search products by category |
| GET | /products/search?keyword= | Search products by name |
| GET | /products/price-range?min=&max= | Filter products by price range |

A Postman collection is included in the repository for quick testing of these endpoints.

## Contributing

Contributions, issues, and feature requests are welcome. Feel free to open a pull request.
