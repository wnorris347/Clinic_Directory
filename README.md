# CyHealth

> **Note:** This project is no longer functional. The backend was hosted on a university-owned server at Iowa State University, which has since been decommissioned. The database no longer exists and the application cannot be run as originally deployed.

## Overview

CyHealth is a healthcare management application built as a course project for CS 309 at Iowa State University (Fall 2023). It consisted of a Spring Boot REST backend and an Android mobile frontend.

## Backend

The backend is a Java Spring Boot application using JPA/Hibernate for persistence and MySQL (hosted on a university server). It exposes a REST API and two WebSocket endpoints.

### Data Model

The backend uses a single-table inheritance strategy rooted at `UserInfo`, with a discriminator column differentiating user roles:

- **Patient** — has prescriptions, vitals, insurance, a doctor, address, and birthdate
- **Doctor** — has a list of assigned patients and a shift schedule
- **Receptionist** — has a shift schedule
- **Admin** — has a shift schedule

Each role is linked to a `User` account (username/password) via a one-to-one relationship.

### Packages and Functionality

| Package | Description |
|---|---|
| `Users` | User account management (username, password, notifications). CRUD via `/users`. |
| `UsersInfo` | Abstract base for role-specific profile data (name, email, phone, SSN). CRUD via `/userInfo`. |
| `Patients` | Patient profiles and prescription assignment. Endpoints under `/patient`. |
| `Doctors` | Doctor profiles and patient roster management. Endpoints under `/doctor`. |
| `Receptionists` | Receptionist profiles. Endpoints under `/receptionist`. |
| `Administrators` | Admin profiles. Endpoints under `/admin`. |
| `Prescriptions` | Prescription records (drug, dosage, form, dose count, refill status). Endpoints under `/prescription`. |
| `Vitals` | Patient vitals (height, weight, blood pressure). Endpoints under `/vital`. |
| `Insurance` | Patient insurance policies (policy number, provider, dependents). Endpoints under `/insurance`. |
| `Events` | Calendar events with attendees, date/time, location, and approval status (`APPROVED`, `PENDING`, `DENIED`). Endpoints under `/allEvents` and `/event`. |
| `Scheduling` | Employee shift scheduling (start/end time, assigned employee). Managed via WebSocket. |
| `Notifications` | In-app notification messages pushed to users. Managed via WebSocket. |

### REST Endpoints

All controllers follow standard CRUD patterns. Key endpoints:

- `GET/POST /users` — list all users / create user
- `PUT /users/{userId}/userInfo/{userInfoId}` — assign a profile to a user account
- `GET/POST /patient`, `GET/POST /patient/{id}/prescription` — patient and prescription management
- `GET/POST /doctor`, `GET/PUT/DELETE /doctor/{doc_id}/patient/{patient_id}` — doctor and patient roster management
- `GET/POST /prescription`, `PUT/DELETE /prescription/{id}` — prescription CRUD
- `PUT /vital/{vitalID}/{patientID}` — assign vitals to a patient
- `PUT /insurance/{insuranceID}/{patientID}` — assign insurance to a patient
- `GET /allEvents`, `PUT /event/{id}` — event retrieval and update

### WebSocket Endpoints

- `/patient/{id}/events` (`EventSocket`) — sends a user's event list on connect; accepts new events as JSON, saves them, sets appointment status, and pushes notifications to affected patients and receptionists
- `/schedule/{id}` (`ScheduleSocket`) — sends all shifts on connect; accepts new shifts as JSON and assigns them to the appropriate employee
- `/users/{id}/notify` (`Notification`) — sends a user's notification list on connect; also listens for event messages to generate appointment and lab result notifications

### API Documentation

Swagger 2 documentation was served at `/swagger-ui.html` when the application was running.

## Authors

- Will Norris
- Eunchong Oh
- Rae Norman (frontend)
- Em Bradley (frontend)
