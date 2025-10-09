**Secure REST API with JWT Authentication**
**Project Overview**

This project is a scalable and secure RESTful API built using Spring Boot, Spring Security, JWT, and MySQL. It allows full CRUD operations for user management while ensuring secure access through JWT-based authentication.

The API is designed with a modular architecture, separating concerns between Controller, Service, and Repository layers, following industry best practices.

**Technologies Used**

Backend: Java, Spring Boot, Spring Security

Authentication: JWT (JSON Web Tokens)

Database: MySQL

Testing & API Validation: Postman

Version Control: Git & GitHub

**Features**

CRUD Operations: Create, Read, Update, Delete user data via RESTful endpoints.

JWT Authentication: Secures critical endpoints, ensuring only authorized users can access resources.

Layered Architecture:

Controller: Handles API requests and responses.

Service: Implements business logic.

Repository: Interacts with MySQL database.

API Testing: All endpoints tested with Postman, ensuring 100% coverage.

Scalable & Maintainable: Modular structure supports easy future expansion.

**Architecture**
Client --> Controller --> Service --> Repository --> MySQL Database


Controllers handle incoming HTTP requests.

Services process business logic and validations.

Repositories manage database interactions.

**Getting Started
Prerequisites**

Java 11+

Maven

MySQL

Postman (optional, for testing APIs)

**Setup**

Clone the repository:

git clone https://github.com/YourUsername/SecureRestAPI.git


Navigate to the project directory and configure application.properties with your MySQL credentials.

Build the project using Maven:

mvn clean install


Run the Spring Boot application:

mvn spring-boot:run


Test the APIs via Postman using the endpoints provided in the documentation.

**API Endpoints**
Method	Endpoint	Description	Auth Required
POST	/api/auth/login	User login and JWT token generation	
POST	/api/users	Create a new user	
GET	/api/users	Fetch all users	
GET	/api/users/{id}	Fetch user by ID	
PUT	/api/users/{id}	Update user details	
DELETE	/api/users/{id}	Delete user	
Security

JWT token is required for accessing protected endpoints.

Tokens are validated in Spring Security filters.

Role-based access can be easily added for future scalability.

**Achievements**

Designed and implemented secure and scalable RESTful APIs.

Achieved 100% endpoint coverage via Postman testing.

Modular architecture ensures maintainability and easy upgrades.

**Future Enhancements**

Add role-based access control (RBAC).

Integrate OAuth 2.0 for external authentication.

Implement logging and monitoring for API requests.

Expand to microservices architecture for high scalability.


Zainab Nisa J

GitHub: https://github.com/ZainabNisa
