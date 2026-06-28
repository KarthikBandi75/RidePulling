# 🚖 Ride Sharing Backend

A scalable ride-sharing backend built using **Spring Boot Microservices**. The application manages users, vehicles, trips, and bookings through independently deployable services with secure authentication and service-to-service communication.

---

## 🚀 Features

* JWT Authentication & Authorization
* User & Driver Management
* Vehicle Management
* Trip Creation
* Trip Booking
* Seat Availability Validation
* Ownership Verification
* API Gateway
* Eureka Service Discovery
* OpenFeign Communication

---

## 🏛️ Architecture

```text
                    +----------------+
                    |     Client     |
                    +--------+-------+
                             |
                             v
                  +---------------------+
                  |    API Gateway      |
                  |   JWT Validation    |
                  +----------+----------+
                             |
     ---------------------------------------------------------
     |              |               |              |
     v              v               v              v
+-----------+ +-------------+ +-------------+ +---------------+
| User      | | Vehicle     | | Trip        | | Booking       |
| Service   | | Service     | | Service     | | Service       |
+-----------+ +-------------+ +-------------+ +---------------+
      \            |               |               /
       \           |               |              /
        \----------+---------------+-------------/
                           |
                           v
                 +-------------------+
                 | Eureka Discovery  |
                 +-------------------+
```

---

## 🔄 Booking Flow

```text
Passenger
    │
    ▼
API Gateway
    │
    ▼
Booking Service
    │
    ├── Validate Trip
    ├── Check Seat Availability
    ├── Create Booking
    └── Update Remaining Seats
```

---

## 🛠 Tech Stack

| Technology      | Description                 |
| --------------- | --------------------------- |
| Java            | Programming Language        |
| Spring Boot     | Microservices Framework     |
| Spring Cloud    | Distributed Services        |
| Eureka          | Service Discovery           |
| OpenFeign       | Inter-Service Communication |
| Spring Security | Authentication              |
| JWT             | Secure APIs                 |
| API Gateway     | Centralized Routing         |
| Spring Data JPA | ORM                         |
| MySQL           | Database                    |
| Maven           | Build Tool                  |

---

## 📁 Project Structure

```text
ride-sharing-backend/
│
├── api-gateway/
├── eureka-server/
├── user-service/
├── vehicle-service/
├── trip-service/
├── booking-service/
│
└── README.md
```

---

## ✨ Highlights

* Microservices Architecture
* Secure JWT Authentication
* API Gateway
* Eureka Service Discovery
* OpenFeign Communication
* Real-Time Cross-Service Validation
* Clean Layered Architecture
* DTO-Based Communication
* Independent Deployable Services

---

## 🔮 Future Improvements

* Docker
* Kubernetes
* Kafka
* Redis
* Payment Service
* Notification Service
* Driver Live Location
* Distributed Tracing

---

## 👨‍💻 Author

**Karthik Bandi**

Java • Spring Boot • Spring Cloud • Microservices • MySQL
