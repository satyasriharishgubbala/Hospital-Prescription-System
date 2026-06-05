# Hospital Prescription Management System

A complete RESTful API backend application built with **Java 17** and **Spring Boot 3** to manage hospital patients and their prescriptions. The application follows a clean, layered architecture and uses **Spring Data JPA** for database persistence with **MySQL**.

---

## Technical Stack
- **Language**: Java 17
- **Framework**: Spring Boot 3.3.0
- **Build Tool**: Maven
- **Database**: MySQL
- **ORM**: Spring Data JPA / Hibernate
- **Boilerplate Reduction**: Lombok

---

## Project Architecture
The application is structured into the following layers to ensure separation of concerns, maintainability, and clean code:

- **`model`**: Contains the JPA entity classes (`Patient` and `Prescription`) that map directly to MySQL tables.
- **`repository`**: Interfaces extending `JpaRepository` to perform CRUD operations on the database.
- **`service`**: The business logic layer containing interface declarations and implementation classes (`PatientServiceImpl` and `PrescriptionServiceImpl`).
- **`controller`**: REST controllers (`PatientController` and `PrescriptionController`) exposing the API endpoints.
- **`exception`**: Custom exceptions and a global exception handler (`GlobalExceptionHandler`) to intercept errors and return clean, structured JSON error messages.

---

## Getting Started

### 1. Prerequisites
- **Java 17 Development Kit (JDK)** or newer installed.
- **MySQL Server** running locally.
- An API testing client like **Postman**, **Insomnia**, or **curl**.

### 2. Database Setup
1. Open your MySQL client (e.g., MySQL Workbench, Command Line, or DBeaver).
2. Create a new schema named `hospital_db`:
   ```sql
   CREATE DATABASE hospital_db;
   ```

### 3. Application Configuration
Open `src/main/resources/application.properties` and update your database credentials if different:
```properties
spring.datasource.username=root
spring.datasource.password=your_mysql_password
```

### 4. Build and Run
Using the Maven Wrapper provided in the project:

**On Windows (PowerShell):**
```powershell
# Compile and package
.\mvnw clean package -DskipTests

# Run the application
.\mvnw spring-boot:run
```

**On Linux/macOS:**
```bash
# Set execution permissions for the wrapper
chmod +x mvnw

# Compile and package
./mvnw clean package -DskipTests

# Run the application
./mvnw spring-boot:run
```

The server will start on port `8080`.

---

## API Endpoints Reference

### 1. Patient Management

#### Create a Patient
- **Endpoint**: `POST /api/patients`
- **Headers**: `Content-Type: application/json`
- **Request Body**:
  ```json
  {
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "phoneNumber": "123-456-7890",
    "dateOfBirth": "1990-05-15",
    "gender": "Male"
  }
  ```
- **Response**: `201 Created`
  ```json
  {
    "id": 1,
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "phoneNumber": "123-456-7890",
    "dateOfBirth": "1990-05-15",
    "gender": "Male",
    "prescriptions": []
  }
  ```

#### Get All Patients
- **Endpoint**: `GET /api/patients`
- **Response**: `200 OK`
  ```json
  [
    {
      "id": 1,
      "firstName": "John",
      "lastName": "Doe",
      "email": "john.doe@example.com",
      "phoneNumber": "123-456-7890",
      "dateOfBirth": "1990-05-15",
      "gender": "Male",
      "prescriptions": []
    }
  ]
  ```

#### Get Patient by ID
- **Endpoint**: `GET /api/patients/{id}` (e.g., `/api/patients/1`)
- **Response**: `200 OK`

#### Update Patient
- **Endpoint**: `PUT /api/patients/{id}` (e.g., `/api/patients/1`)
- **Request Body**:
  ```json
  {
    "firstName": "John",
    "lastName": "Smith",
    "email": "john.smith@example.com",
    "phoneNumber": "987-654-3210",
    "dateOfBirth": "1990-05-15",
    "gender": "Male"
  }
  ```
- **Response**: `200 OK`

#### Delete Patient
- **Endpoint**: `DELETE /api/patients/{id}` (e.g., `/api/patients/1`)
- **Response**: `204 No Content` (Note: Deleting a patient cascades and automatically deletes all their prescriptions.)

---

### 2. Prescription Management

#### Create a Prescription for a Patient
- **Endpoint**: `POST /api/patients/{patientId}/prescriptions` (e.g., `/api/patients/1/prescriptions`)
- **Headers**: `Content-Type: application/json`
- **Request Body**:
  ```json
  {
    "medicationName": "Amoxicillin",
    "dosage": "500mg",
    "instructions": "Take 1 capsule 3 times daily after meals for 7 days.",
    "issueDate": "2026-06-05",
    "expiryDate": "2026-06-12"
  }
  ```
- **Response**: `201 Created`
  ```json
  {
    "id": 1,
    "medicationName": "Amoxicillin",
    "dosage": "500mg",
    "instructions": "Take 1 capsule 3 times daily after meals for 7 days.",
    "issueDate": "2026-06-05",
    "expiryDate": "2026-06-12"
  }
  ```

#### Get All Prescriptions
- **Endpoint**: `GET /api/prescriptions`
- **Response**: `200 OK`

#### Get Prescriptions by Patient ID
- **Endpoint**: `GET /api/patients/{patientId}/prescriptions` (e.g., `/api/patients/1/prescriptions`)
- **Response**: `200 OK`

#### Get Prescription by ID
- **Endpoint**: `GET /api/prescriptions/{id}` (e.g., `/api/prescriptions/1`)
- **Response**: `200 OK`

#### Update Prescription
- **Endpoint**: `PUT /api/prescriptions/{id}` (e.g., `/api/prescriptions/1`)
- **Request Body**:
  ```json
  {
    "medicationName": "Amoxicillin",
    "dosage": "500mg",
    "instructions": "Take 1 capsule twice daily (every 12 hours) for 10 days.",
    "issueDate": "2026-06-05",
    "expiryDate": "2026-06-15"
  }
  ```
- **Response**: `200 OK`

#### Delete Prescription
- **Endpoint**: `DELETE /api/prescriptions/{id}` (e.g., `/api/prescriptions/1`)
- **Response**: `204 No Content`

---

## Global Error Handling (Sample Exception Response)
If you request a resource that does not exist (e.g., patient ID `999`):
- **Response Status**: `404 Not Found`
- **Response Body**:
  ```json
  {
    "timestamp": "2026-06-05T12:30:45.123456",
    "message": "Patient not found with ID: 999",
    "details": "uri=/api/patients/999"
  }
  ```
