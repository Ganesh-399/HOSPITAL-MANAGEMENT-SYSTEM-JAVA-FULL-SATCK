# 🏥 Hospital Management System

Hospital Management System is a full-stack web application designed to streamline hospital operations by enabling patients to book appointments, doctors to manage patient records, and administrators to oversee hospital activities. The system provides a centralized platform for managing appointments, patient information, doctor schedules, and medical records efficiently.

## 🚀 Tech Stack

### Frontend

* React + Vite
* JavaScript
* Axios
* CSS

### Backend

* Spring Boot
* Spring Security
* JWT Authentication
* MySQL
* Maven
* Java Mail

## 📁 Project Structure

```text
Hospital-Management-System/
├── Frontend/
└── Backend/
```

## ▶️ Backend Setup

### 1. Requirements

* Java 17+
* Maven
* MySQL 8+

### 2. Create Database

```sql
CREATE DATABASE hospital_db;
```

### 3. Configure Database

Edit:

```text
Backend/src/main/resources/application.properties
```

Update your database credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hospital_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

### ▶️ Run Backend

```bash
cd Backend
mvn spring-boot:run
```

Backend runs at:

```text
http://localhost:8080
```

## 🔐 Admin Login

Configure admin credentials in the database or application configuration.

Example:

```text
Email    : admin@hospital.com
Password : admin123
```

## 📧 Email Service

For email notifications, configure:

```properties
spring.mail.username=YOUR_EMAIL
spring.mail.password=YOUR_APP_PASSWORD
```

## ▶️ Frontend Setup

```bash
cd Frontend
npm install
npm run dev
```

Frontend runs at:

```text
http://localhost:5173
```

## 🔐 Frontend Environment Variables

Create:

```text
Frontend/.env
```

Add:

```env
VITE_BACKEND_URL=http://localhost:8080
```

Restart the frontend after updating the file.

## 🧩 Features

✔ Patient Registration & Login
✔ Doctor Registration & Management
✔ JWT Authentication
✔ Appointment Booking System
✔ Doctor Schedule Management
✔ Patient Medical Records
✔ Admin Dashboard
✔ Email Notifications
✔ Secure Password Encryption
✔ MySQL Database Integration

## 📦 Database Overview

| Table           | Purpose                   |
| --------------- | ------------------------- |
| users           | Patients, doctors, admins |
| appointments    | Appointment details       |
| doctors         | Doctor information        |
| patients        | Patient records           |
| medical_records | Medical history           |

## 📡 API Overview

### Authentication

```http
POST /auth/login
POST /auth/register
```

### Appointments

```http
POST /appointments
GET /appointments
```

### Admin

```http
GET /admin/dashboard
```

## 🛠 Future Enhancements

* Online Payments
* Telemedicine Integration
* SMS Notifications
* Cloud Deployment
* Docker Support
* Swagger API Documentation
* AI-based Appointment Recommendations

## 👨‍💻 Developer

**Devudu Bala Dhana Ganesh**

* LinkedIn: https://www.linkedin.com/in/devudu-bala-dhana-ganesh-076392306
* GitHub: https://github.com/Ganesh-399
