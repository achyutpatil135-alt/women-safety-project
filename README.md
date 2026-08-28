# SafeRoute Emergency Assistance Platform

This repository contains a **full-stack project** built to demonstrate the basic structure of a safety-focused web application that enables women to request emergency assistance and coordinate with nearby volunteers and support teams. It follows the architecture described in the project overview, with a backend built using **Spring Boot** and a frontend built using **React**.

## Backend (Spring Boot)

The backend provides RESTful APIs for user management, emergency incident creation, volunteer actions, and admin controls. It uses Spring Boot 3 with Spring Data JPA for data persistence and is pre-configured to connect to a PostgreSQL database. The core entities include:

- **User**: stores basic user information and roles (WOMAN_USER, VOLUNTEER, ADMIN)
- **UserProfile**: stores additional details like gender, address, and medical notes
- **EmergencyContact**: stores a user’s trusted contacts
- **VolunteerProfile**: represents volunteers and their verification status
- **Incident**: represents SOS incidents created by users
- **IncidentResponse**: tracks volunteers’ responses to incidents

Each entity has a corresponding JPA repository. Controllers provide endpoints to register/login, create incidents, manage volunteer responses, and perform admin tasks like verifying volunteers.

> **Note:** The current implementation is a starting point and does not include full security, validation, or complete business logic. Passwords are stored in plain text and should be hashed in production. Role-based access control should be enforced via Spring Security.

To build and run the backend, ensure you have Maven and Java 17 installed. Configure the PostgreSQL connection in `src/main/resources/application.properties`, then run:

```bash
mvn spring-boot:run
```

## Frontend (React)

The frontend is a simple React application created using Create React App. It provides basic pages to register, log in, and send SOS requests. The navigation bar links to Home, Login, Register, and SOS pages.

- **Home**: Welcome page
- **Login**: Form to authenticate; calls `/api/auth/login` and shows a dummy token
- **Register**: Form to create a new user; posts to `/api/auth/register`
- **SOS**: Form to send an SOS request by specifying user ID and coordinates

> **Note:** This is a minimal implementation for demonstration purposes. In a real application, authentication tokens should be stored securely, and the UI should include location detection, map integration, and proper validation.

To run the frontend:

```bash
cd frontend
npm install
npm start
```

## How to Use

1. Start PostgreSQL and create a database named `safearoute`. Update the database credentials in `application.properties`.
2. In the `backend` directory, run `mvn spring-boot:run` to start the Spring Boot server.
3. In the `frontend` directory, install dependencies with `npm install` and run `npm start` to launch the React app.
4. Use the web interface to register a user and then log in. Use the SOS page to send emergency requests.

This scaffold can serve as a strong starting point for a more comprehensive emergency assistance platform. Extend the code to add authentication, role-based access control, real-time notifications (WebSocket/SSE), map integration, volunteer matching, and admin dashboards.
