Issue Tracking System

Candidate Information



Name: Yarlagadda Ramakrishna

Email: ramyarlagadda@deloitte.com

Assessment Batch: Week 3 Engineering Bootcamp



Project Overview

The Issue Tracking System is a Spring Boot microservices application for managing users, projects, and issues.

The application uses an API Gateway to provide a single entry point for client requests. Services are registered and discovered through a Eureka Server.

Key Features



Create and retrieve users

User login functionality

Create, update, delete, and retrieve projects

Create and update issues

Retrieve issues by project, owner, or assignee

Service registration and discovery using Eureka

Centralized API access through the API Gateway

Separate database schema for each microservice



Application Architecture

|Component|Port|Description|
|-|-|-|
|Eureka Server|8761|Service registry|
|API Gateway|8080|Routes client requests|
|User Service|8081|Manages user data|
|Project Service|8082|Manages project data|
|Issue Service|8083|Manages issue data|



Technology Stack



Java 17

Spring Boot

Spring Cloud Gateway

Spring Cloud Netflix Eureka

Spring Data JPA / Hibernate

MySQL

Maven

REST APIs

JSON



API Gateway Routes

The following endpoints are available through the API Gateway:



GET http://localhost:8080/api/users – Retrieve all users

GET http://localhost:8080/api/projects – Retrieve all projects

GET http://localhost:8080/api/issues – Retrieve all issues



The Gateway routes requests as follows:



/api/users/\*\* → User Service

/api/projects/\*\* → Project Service

/api/issues/\*\* → Issue Service



Setup Instructions





Clone the repository.





Ensure the following tools are installed:



JDK 17 or higher

Maven

MySQL







Create the required MySQL databases or schemas.





Configure the database username, password, URL, and Eureka server URL in each service's application.yml file.





Start the services in the following order:



Eureka Server

User Service

Project Service

Issue Service

API Gateway





Open the Eureka dashboard:

http://localhost:8761





Test the APIs through the Gateway:

curl http://localhost:8080/api/users

curl http://localhost:8080/api/projects

curl http://localhost:8080/api/issues





Assumptions



1\.All services run locally using the configured ports.

2\.MySQL is running before starting the microservices.

3\.All services must be registered with Eureka before using the API Gateway.

4\.Each microservice manages its own database schema.

5\.Authentication is handled by the User Service.



Known Limitations



1\.No frontend application is included.

2\.Production deployment and Docker configuration are not included.

3\.Advanced authentication such as JWT and role-based security may require additional configuration.

4\.Centralized logging and distributed tracing are not configured.

5\.The application is configured primarily for local development and testing.

