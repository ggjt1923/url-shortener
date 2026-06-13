# URL Shortener

A full-stack URL shortener service (similar to bit.ly) built as a take-home assignment.

- Backend: Spring Boot (Java)
- Frontend: React (Vite + TypeScript)
- Database: SQLite

---

## 🚀 Features

- Convert long URLs into short URLs
- Redirect short URLs to original URLs
- Persistent storage using SQLite
- Simple and responsive UI
- URL normalization (supports `google.com` → `https://google.com`)
- Input validation and error handling
- REST API backend
- Full end-to-end working system

---

## 🏗️ Architecture

Frontend (React + Vite)
        ↓
REST API (Spring Boot)
        ↓
SQLite Database

---

## ⚙️ How to Run the Project

## 1. Backend (Spring Boot)

### Requirements
- Java 17+
- Maven

### Run backend

cd backend
./mvnw spring-boot:run

Backend runs at:
http://localhost:8080

---

## 2. Frontend (React)

### Requirements
- Node.js 18+

### Install dependencies

cd frontend
npm install

### Run frontend

npm run dev

Frontend runs at:
http://localhost:5173

---

## 🌐 API Documentation

### Create Short URL

POST /api/urls

Request:
{
  "url": "https://open.gov.sg"
}

Response:
{
  "shortCode": "abc123",
  "shortUrl": "http://localhost:8080/abc123"
}

---

### Redirect to Original URL

GET /{shortCode}

Redirects with HTTP 302 to original URL.

---

## 🧪 Running Tests

cd backend
./mvnw test

---

## ⚖️ Design Decisions & Tradeoffs

### 1. URL normalization
Adds https:// if missing to improve usability.

### 2. Short code generation
Simple unique ID generation; can be upgraded to Base62 encoding.

### 3. Database choice
SQLite used for simplicity; replaceable with PostgreSQL in production.

### 4. Redirect strategy
Uses HTTP 302 redirect for flexibility.

### 5. Frontend simplicity
Minimal UI without heavy frameworks.

---

## 🔮 Future Improvements

- Redis caching
- Click analytics
- Custom aliases
- Rate limiting
- Dockerization
- Cloud deployment

---

## 📁 Project Structure

backend/

frontend/

---

## 👨‍💻 Author

Take-home assignment project
