Product Similarity
==================

Álvaro Ruiz 

This is a simple Spring Boot application that provides a REST API to obtain similar products based on a given product ID.

## Features

- Provides a REST API to obtain similar products based on a given product ID
- This service actuates as a micro-service and uses Feign to communicate with a remote service
- This service uses Spring Boot for dependency injection and configuration
- This service is structured following the hexagonal architecture

## Requirements

Before running the application, make sure you have the following installed:

- [Docker](https://www.docker.com/)
- [Docker Compose](https://docs.docker.com/compose/)
- [Java 21 Development Kit (JDK)](https://www.oracle.com/java/technologies/downloads/)
- [Gradle](https://gradle.org/)

## Getting Started

To run the application, follow these steps:

1. Clone the repository
2. Open a terminal and navigate to the project directory
3. Run the following command to build the application:

```shell
 docker-compose up 
```

4. Access the application at http://localhost:5000/swagger-ui/index.html
5. You can also use Postman or CURL. CURL example:

```shell
curl -X GET "http://localhost:5000/product/1/similar"
```

