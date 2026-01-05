# API Documentation - Library Management System

This document provides a detailed overview of the user roles and API endpoints available in the Library Management System.

---

## 👥 User Roles & Permissions

The system implements Role-Based Access Control (RBAC) with three distinct roles:

| Role | Description | Key Permissions |
| :--- | :--- | :--- |
| **ADMIN** | System Administrator | Full access to all endpoints (Users, Books, Borrowing). |
| **LIBRARIAN** | Library Staff | Can manage book inventory (Add/Update books) and view transactions. |
| **MEMBER** | Library Patron | Can view books and manage their own borrowing transactions. |

---

## 🔐 Authentication

The API uses **HTTP Basic Authentication**. For secure endpoints, include the `Authorization` header with base64-encoded credentials.

### Auth Endpoints (`/api/auth`)

#### 1. Register a New User
Create a new user account with a specific role.
- **URL:** `/api/auth/register`
- **Method:** `POST`
- **Access:** Public
- **Request Body:**
```json
{
  "username": "john_doe",
  "password": "password123",
  "email": "john@example.com",
  "role": "MEMBER"
}
```

#### 2. User Login
Authenticate and establish a session.
- **URL:** `/api/auth/login`
- **Method:** `POST`
- **Access:** Public
- **Request Body:**
```json
{
  "username": "john_doe",
  "password": "password123"
}
```

---

## 📚 Book Management (`/api/books`)

#### 1. Get All Books
- **URL:** `/api/books`
- **Method:** `GET`
- **Access:** Authenticated (Any Role)

#### 2. Get Book by ID
- **URL:** `/api/books/{id}`
- **Method:** `GET`
- **Access:** Authenticated (Any Role)

#### 3. Add a New Book
- **URL:** `/api/books`
- **Method:** `POST`
- **Access:** `ADMIN`, `LIBRARIAN`
- **Request Body:**
```json
{
  "title": "The Great Gatsby",
  "author": "F. Scott Fitzgerald",
  "isbn": "9780743273565",
  "totalCopies": 5
}
```

#### 4. Update a Book
- **URL:** `/api/books/{id}`
- **Method:** `PUT`
- **Access:** `ADMIN`, `LIBRARIAN`
- **Request Body:**
```json
{
  "title": "The Great Gatsby - Updated Edition",
  "author": "F. Scott Fitzgerald",
  "isbn": "9780743273565",
  "totalCopies": 10
}
```

#### 5. Delete a Book
- **URL:** `/api/books/{id}`
- **Method:** `DELETE`
- **Access:** `ADMIN`

---

## 🔄 Borrowing Transactions (`/api/borrow`)

#### 1. Borrow a Book
- **URL:** `/api/borrow/{bookId}?userId=123`
- **Method:** `POST`
- **Access:** `MEMBER`
- **Description:** Decrements available copies and creates a transaction record.

#### 2. Return a Book
- **URL:** `/api/borrow/return/{transactionId}`
- **Method:** `POST`
- **Access:** `MEMBER`, `LIBRARIAN`, `ADMIN`
- **Description:** Increments available copies and marks the transaction as `RETURNED`.

#### 3. View My Borrowings
- **URL:** `/api/borrow/my-books/{userId}`
- **Method:** `GET`
- **Access:** `MEMBER`, `LIBRARIAN`, `ADMIN`

---

## 👤 User Management (`/api/users`)

#### 1. List All Users
- **URL:** `/api/users`
- **Method:** `GET`
- **Access:** `ADMIN`


