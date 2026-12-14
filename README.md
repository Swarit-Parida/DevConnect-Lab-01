# DevConnect API — Lab 01

## Group Details
- **Group:** B
- **Project:** DevConnect API
- **Framework:** Spring Boot
- **Language:** Java 17
- **Build Tool:** Maven
- **Database:** PostgreSQL

## Project Overview

This project implements the Developer and Project modules of the DevConnect API using Spring Boot, Spring Data JPA, Hibernate and PostgreSQL.

The application follows a layered architecture:
- **Controller:** Handles HTTP requests and responses.
- **Service:** Contains business logic and DTO mapping.
- **Repository:** Handles database operations.
- **Model:** Contains JPA entities.
- **DTO:** Defines request and response structures.

## Setup Instructions

### Prerequisites
- Java 17
- PostgreSQL
- Maven

### Database Configuration

Create a PostgreSQL database named `devconnectB`.

Configure the database connection in `src/main/resources/application.properties`.

Set your database password using the `DB_PASSWORD` environment variable.

Windows PowerShell:

```powershell
$env:DB_PASSWORD="your_database_password"
```

### Run the Application

Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The application runs at `http://localhost:8080`.

## API Endpoints

### Developer Module

Base URL: `/api/v1/developers`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/developers` | Create developer |
| GET | `/api/v1/developers` | Get all developers |
| GET | `/api/v1/developers/{id}` | Get developer by ID |
| PUT | `/api/v1/developers/{id}` | Fully update developer |
| PATCH | `/api/v1/developers/{id}` | Partially update developer |
| GET | `/api/v1/developers/search?skill=Java` | Search developers by skill |

### Project Module

Base URL: `/api/v1/projects`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/projects` | Create project |
| GET | `/api/v1/projects` | Get all projects |
| GET | `/api/v1/projects/{id}` | Get project by ID |
| PUT | `/api/v1/projects/{id}` | Fully update project |
| PATCH | `/api/v1/projects/{id}` | Partially update project |
| GET | `/api/v1/projects/developer/{developerId}` | Get projects by developer |
| GET | `/api/v1/projects/search?skill=Java` | Search projects by owner's skill |

## DTO Fields

### Developer Request
- name
- email
- phoneNumber
- bio
- city
- yearsOfExperience
- gitHubUrl
- linkedInUrl

### Developer Response
- developerId
- name
- email
- phoneNumber
- bio
- city
- yearsOfExperience
- linkedInURL
- githubInURL
- createdAt
- updatedAt

### Project Request
- title
- description
- status
- ownerId

### Project Response
- projectId
- title
- description
- status
- ownerId
- ownerName
- createdAt
- updatedAt

Generated IDs and timestamps are managed by the server.

## PATCH Behaviour

PATCH updates only the fields supplied in the request.

Omitted fields remain unchanged. Explicit `null` values are also treated as unchanged by the current DTO implementation.

## Testing Performed

The APIs were tested using Postman.

- Developer creation, retrieval and listing.
- Developer PUT and PATCH.
- Developer skill search.
- Project creation, retrieval and listing.
- Project PUT and PATCH.
- Project skill search.
- Projects retrieved by developer ID.
- Unknown developer and project IDs.
- Duplicate developer email conflict.
- Nonmatching skill search.
- Database persistence after application restart.
- Response DTO structure and HTTP status codes.

## Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Postman
- Git and GitHub
