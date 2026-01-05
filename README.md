# Library Management System

A robust backend for a Library Management System built with Spring Boot, JPA, and MySQL.

## 🚀 Technologies Used
- **Language:** Java 17
- **Framework:** Spring Boot 3.4.1
- **Security:** Spring Security (Basic Auth)
- **Database:** MySQL
- **ORM:** Spring Data JPA
- **Utilities:** Lombok (for boilerplate reduction)

## ✨ Features
- **User Authentication:** Secure signup and login for members, librarians, and admins.
- **Role-Based Access Control:**
  - `ADMIN`: Full access to manage users and books.
  - `LIBRARIAN`: Manage book inventory.
  - `MEMBER`: Search books and manage their own borrowings.
- **Book Management:** CRUD operations for library books.
- **Borrowing System:** Members can borrow and return books with automated copy count management.
- **Global Error Handling:** Consistent API responses for exceptions.

## ⚙️ Configuration
The application is configured to connect to a MySQL database named `library_db`. Update the `src/main/resources/application.properties` with your local database credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/library_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```

## 🛠️ How to Run
1. Ensure MySQL is running and a database named `library_db` is created.
2. Build the project using Maven:
   ```bash
   mvn clean compile
   ```
3. Run the application:
   ```bash
   mvn spring-boot:run
   ```
4. The API will be available at `http://localhost:8080`.

## 📡 API Endpoints (Example)

| Endpoint | Method | Access | Description |
| :--- | :--- | :--- | :--- |
| `/api/auth/register` | POST | Public | Create a new user account |
| `/api/auth/login` | POST | Public | Authenticate and login |
| `/api/books` | GET | Authenticated | List all books |
| `/api/borrow/{bookId}` | POST | MEMBER | Borrow a specific book |
| `/api/borrow/return/{transactionId}` | POST | MEMBER+ | Return a borrowed book |


