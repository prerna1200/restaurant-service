Restaurant Service

Overview  
This is a Spring Boot microservice that manages restaurant menu items. It provides REST APIs to add and view menu items.

Description  
The service is responsible for storing and retrieving menu data. It runs independently and is used by other services, such as the Order Service.

Features
- Add new menu items
- Get all menu items
- Store data in database

Technologies Used
- Spring Boot
- Spring Data JPA
- H2 Database
- REST API

API Endpoints

POST /menu  
Used to add a new menu item

Example request  
{
"itemName": "Pizza",
"price": 300
}

GET /menu  
Used to fetch all menu items

How to Run

1. Run the application
2. Open browser or use curl
3. Access: http://localhost:8081/menu

Port  
This service runs on port 8081

Conclusion  
This service handles all restaurant-related data and can be accessed by other microservices.