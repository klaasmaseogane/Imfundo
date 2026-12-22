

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

