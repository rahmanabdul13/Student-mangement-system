# Student Management System

A beginner-friendly Java Spring Boot REST API for the team's DevOps open-ended activity.

## Features

- Add a student
- View all students
- View one student by ID
- Update a student
- Delete a student
- Reject requests with missing required fields
- Prevent duplicate email addresses

## Technology

- Java 17
- Spring Boot 3.5.6
- Maven
- Spring Data JPA
- H2 in-memory database
- JUnit 5
- Docker
- GitHub Actions

## Run locally

Requirements: JDK 17 or newer and Maven 3.6.3 or newer.

```bash
mvn clean test
mvn spring-boot:run
```

The API runs at `http://localhost:8080`.

## API endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/students` | List all students |
| GET | `/api/students/1` | Get student with ID 1 |
| POST | `/api/students` | Add a student |
| PUT | `/api/students/1` | Update student with ID 1 |
| DELETE | `/api/students/1` | Delete student with ID 1 |

### Example POST request

Send JSON to `POST http://localhost:8080/api/students`:

```json
{
  "name": "Asha Kumar",
  "email": "asha@example.com",
  "course": "AIML"
}
```

Use Postman, Insomnia, or another REST client to test the endpoints.

## Run with Docker

```bash
docker build -t student-management-system .
docker run --rm -p 8080:8080 student-management-system
```

Then open `http://localhost:8080/api/students`.

## GitHub Actions and Docker Hub

The workflow is located at `.github/workflows/ci-cd.yml`.

- Pull Requests targeting `main`: compile the application and run tests.
- Pushes to `main`: run tests, then build and push the Docker image.

Before Docker publishing works, create these repository secrets under **Settings → Secrets and variables → Actions → New repository secret**:

- `DOCKERHUB_USERNAME`: your Docker Hub username.
- `DOCKERHUB_TOKEN`: a Docker Hub access token (not your account password).

The image is published as:

`YOUR_DOCKERHUB_USERNAME/student-management-system:latest`

## Suggested four-member contribution plan

1. Team leader: create the shared repository, upload the starter project, protect/review the `main` branch, and merge pull requests.
2. Member 2: improve student input validation and add validation tests on a separate branch.
3. Member 3: add search students by course/name and write tests.
4. Member 4: improve the GitHub Actions workflow, Docker setup, and README.

Each member should create a branch, commit and push their work, open a Pull Request, and wait for review before merging.
