# Employee Dashboard Backend

This is the backend service for the Employee Dashboard application.
Built using Spring Boot, it provides REST APIs to manage employee data.

---

## 🚀 Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Maven

---

## 📁 Project Structure

```
src/
 └── main/
     ├── java/
     ├── resources/
pom.xml
```

---

## ⚙️ How to Run the Project

### 1. Clone the repository

git clone https://github.com/dprachi-cloud/employee_dashboard_backend.git

### 2. Configure Database

Update `application.properties`:

spring.datasource.url=jdbc:mysql://localhost:3306/employee_db  
spring.datasource.username=root
spring.datasource.password=root  

### 3. Run the Application

Using Maven:

mvn spring-boot:run

Application will run on:

http://localhost:8080

---

## 📌 API Endpoints

GET /employees  
GET /employees/{id}  
POST /employees  
PUT /employees/{id}  
DELETE /employees/{id}  

---

## 👩‍💻 Author

Prachi  
GitHub: https://github.com/dprachi-cloud
