# ADS Dental Surgery Appointment System with JWT Authentication

This is a Spring Boot Web API application for managing dental surgery appointments with Token-based User Authentication and Role-based Authorization using Spring Security and JWT.

## Features

- **JWT Token-based Authentication**: Secure login with JSON Web Tokens
- **Role-based Authorization**: Three user roles (ADMIN, DENTIST, PATIENT)
- **RESTful API**: Complete CRUD operations for all entities
- **Spring Security**: Comprehensive security configuration
- **MySQL Database**: Persistent data storage with JPA/Hibernate

## User Roles and Permissions

### ADMIN
- Full access to all endpoints
- Can create, read, update, and delete all entities
- Can manage users, patients, dentists, surgeries, and appointments

### DENTIST
- Can view all patients and appointments
- Can manage their own profile
- Can view appointment schedules

### PATIENT
- Can view their own profile and appointments
- Can update their own information
- Can view available dentists

## API Endpoints

### Authentication
- `POST /api/auth/login` - Login with username/password
- `POST /api/auth/register` - Register new user
- `GET /api/auth/hello` - Public endpoint

### Patients (Role-based access)
- `GET /api/patient` - Get all patients (ADMIN, DENTIST)
- `GET /api/patient/{id}` - Get patient by ID (ADMIN, DENTIST, PATIENT)
- `GET /api/patient/number/{patientNumber}` - Get patient by number (ADMIN, DENTIST, PATIENT)
- `POST /api/patient` - Create patient (ADMIN)
- `PUT /api/patient/{id}` - Update patient (ADMIN, PATIENT)
- `DELETE /api/patient/{id}` - Delete patient (ADMIN)

### Dentists (Role-based access)
- `GET /api/dentist` - Get all dentists (ADMIN, DENTIST)
- `GET /api/dentist/{id}` - Get dentist by ID (ADMIN, DENTIST)
- `GET /api/dentist/number/{dentistNumber}` - Get dentist by number (ADMIN, DENTIST)
- `POST /api/dentist` - Create dentist (ADMIN)
- `PUT /api/dentist/{id}` - Update dentist (ADMIN, DENTIST)
- `DELETE /api/dentist/{id}` - Delete dentist (ADMIN)

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+
- IDE (IntelliJ IDEA, Eclipse, or VS Code)

## Setup Instructions

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd ads-dental-surgery-jwt
   ```

2. **Configure Database**
   - Create a MySQL database named `ads_dental_surgery`
   - Update database credentials in `src/main/resources/application.properties` if needed

3. **Run the Application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the Application**
   - API Base URL: `http://localhost:8080`
   - The application will automatically create test data on startup

## Test Credentials

The application creates test users on startup:

- **Admin**: username: `admin`, password: `admin123`
- **Dentist**: username: `dentist1`, password: `dentist123`
- **Patient**: username: `patient1`, password: `patient123`

## API Testing

### 1. Login to get JWT Token
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "admin123"
  }'
```

### 2. Use JWT Token in subsequent requests
```bash
curl -X GET http://localhost:8080/api/patient \
  -H "Authorization: Bearer <your-jwt-token>"
```

## Security Configuration

- **JWT Secret**: Configured in `application.properties`
- **Token Expiration**: 24 hours (86400000 ms)
- **Password Encryption**: BCrypt
- **CORS**: Enabled for all origins (configure as needed for production)

## Project Structure

```
src/main/java/edu/miu/cs/cs489/lesson9/adswebapp/
├── config/          # Configuration classes
├── controller/      # REST controllers
├── dto/            # Data Transfer Objects
├── exception/      # Custom exceptions
├── model/          # JPA entities
├── repository/     # Data repositories
├── security/       # Security-related classes
└── service/        # Business logic services
```

## Technologies Used

- Spring Boot 3.2.0
- Spring Security 6
- Spring Data JPA
- JWT (jjwt 0.12.3)
- MySQL 8.0
- Lombok
- Maven

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## License

This project is part of the CS489 Advanced Software Development course.
