

\# Imfundo



\## Project Overview



Imfundo is an offline-first, multilingual educational platform designed to improve access to quality CAPS-aligned learning resources for South African learners in Grades 8–12.



The platform aims to make education more accessible through digital lessons, learning materials and assessments.



\## Initial Development Scope



The first prototype will focus on:



\- Grade 8 Mathematics

\- Grade 8 Natural Sciences

\- Subject selection

\- A simple lesson viewer

\- Backend API for retrieving lessons



\## Technology Stack



\- Backend: Java and Spring Boot

\- Frontend: Angular

\- Database: PostgreSQL

\- Version Control: Git and GitHub



\## Project Structure



\- `backend/` – Backend application

\- `frontend/` – Frontend application

\- `docs/` – Project documentation



\## Development Approach



Imfundo will be developed incrementally, with a focus on accessibility, offline functionality, multilingual support and educational value.



## Backend Configuration
### Environment Variables
The backend requires the DB_PASSWORD environment variable for PostgreSQL authentication. Never commit actual passwords or credentials to GitHub.
### Spring Boot Profiles
- local: Uses the imfundo development database.
- test: Uses the separate imfundo_test database.

## Backend Setup and Running Instructions

### Prerequisites

- Java Development Kit (JDK) 21
- PostgreSQL
- Git

The project includes a Maven Wrapper, so a separate Maven installation is not required.

### Verify Java and Maven

```powershell
java -version
javac -version
.\backend\mvnw.cmd -version
```

### Run Automated Tests

From the project root directory:

```powershell
.\backend\mvnw.cmd -f .\backend\pom.xml test
```

### Configure the Local Database

The local Spring Boot profile uses the PostgreSQL database named `imfundo`.

Set the database password securely in your PowerShell session:

```powershell
$secure = Read-Host -AsSecureString "Enter PostgreSQL password"
$env:DB_PASSWORD = [System.Net.NetworkCredential]::new("", $secure).Password
```

Never commit database passwords or other credentials to GitHub.

### Start the Backend

```powershell
.\backend\mvnw.cmd -f .\backend\pom.xml spring-boot:run "-Dspring-boot.run.profiles=local"
```

### Verify the Backend

- Custom health endpoint: http://localhost:8080/api/health
- Spring Boot Actuator health: http://localhost:8080/actuator/health

### Stop the Backend

Press `Ctrl + C` in the PowerShell terminal running the application.

