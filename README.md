# Online Banking Management System (Major Fintech Project)

A complete, production-ready backend for a banking system built with Spring Boot 3.x, Spring Data JPA, and PostgreSQL.

## 🚀 Key Features
- **Secure Authentication**: JWT-based auth with Access and Refresh tokens.
- **Production-Ready DB Management**: Database migrations using Flyway.
- **Core Banking**: Multiple account support (Savings/Checking), Internal/External transfers.
- **Reliability**: ACID-compliant transactions and **Idempotency Keys** for transfers to prevent duplicates.
- **Security**: Soft deletes, JPA Auditing, and Role-Based Access Control (Customer/Admin).
- **Fraud Detection**: Real-time velocity and amount-based fraud checks using Java Streams.
- **Deployment Ready**: Dockerized and ready for Render with `render.yaml`.

## 🛠 Tech Stack
- **Language**: Java 17
- **Framework**: Spring Boot 3.x (Security, Data JPA, Actuator)
- **Database**: PostgreSQL (Neon.tech)
- **Migration**: Flyway
- **Authentication**: JWT (JSON Web Token)
- **Build Tool**: Maven
- **Deployment**: Docker, Render

## 🏗 Setup & Installation

### Prerequisites
- JDK 17+
- Maven 3.6+
- PostgreSQL (Local or Neon)

### Configuration
Create a `.env` file or set environment variables:
```bash
DB_URL=jdbc:postgresql://your-db-url
DB_USERNAME=your-username
DB_PASSWORD=your-password
JWT_SECRET=your-very-secure-secret
JWT_EXPIRATION=3600000
REFRESH_TOKEN_EXPIRATION=604800000
```

### Running Locally
```bash
mvn spring-boot:run
```

## 🛣 API Endpoints (v1)

### Auth
- `POST /api/v1/auth/register` - Register a new customer
- `POST /api/v1/auth/login` - Get Access & Refresh tokens
- `POST /api/v1/auth/refresh` - Refresh access token

### Accounts
- `POST /api/v1/accounts` - Create new Savings/Checking account
- `GET /api/v1/accounts` - List user accounts

### Transactions
- `POST /api/v1/transfers` - Internal/External transfer (requires Idempotency-Key)
- `GET /api/v1/transactions` - Paginated transaction history
- `POST /api/v1/bills/pay` - Pay predefined billers

### Monitoring
- `GET /actuator/health` - Check service health and connectivity

### Admin
- `GET /api/v1/admin/users` - View all users
- `GET /api/v1/admin/transactions` - View all transactions
- `GET /api/v1/admin/fraud-alerts` - Monitor fraud alerts

## 🛡 Security Features
- **Soft Deletes**: Users and Accounts are never hard-deleted.
- **Auditing**: Every record tracks creation and update timestamps.
- **Idempotency**: Prevents double-charging users on network retry.

## 🚀 Deployment
This project is configured for **Render**. Use the provided `render.yaml` for automatic setup.

## 🚀 Future Improvements
While this project is robust, the following would be required for a full production environment:
- **Email Verification**: Implement a verification flow for new user registrations.
- **Rate Limiting**: Protect authentication and transfer endpoints from brute-force/DoS attacks.
- **Async Fraud Detection**: Move fraud rules to a background worker (e.g., using Redis or RabbitMQ) to ensure low-latency transactions.
- **Multi-Factor Authentication (MFA)**: Add an extra layer of security for logins and high-value transfers.
- **Advanced Monitoring**: Integrate with tools like Prometheus and Grafana for deep observability.
