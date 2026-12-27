# 🎓 StudentHub

### A Containerized Student Management System built with Spring Boot, MySQL and Docker

StudentHub is a backend application designed to manage student information using **Java, Spring Boot, and MySQL**. The project is also a hands-on exploration of Docker and container orchestration, demonstrating how to build, containerize, configure, and run a multi-service application using Docker Compose.

The goal is to understand how real-world backend applications are packaged, deployed, networked, and managed using containers.

---

## 🚀 Tech Stack

| Technology | Purpose |
|---|---|
| Java 17 | Backend programming language |
| Spring Boot | Application framework |
| Spring Data JPA / Hibernate | ORM and database operations |
| MySQL 8.0 | Relational database |
| Maven | Dependency management and build |
| Docker | Application containerization |
| Docker Compose | Multi-container orchestration |
| Git & GitHub | Version control |

---

## 🏗️ System Architecture

StudentHub follows a containerized, multi-service architecture.

```mermaid
flowchart TB
    U["👨‍💻 Client / API Consumer"]

    subgraph Docker["Docker Environment"]
        subgraph Compose["Docker Compose Network"]
            APP["Spring Boot Application<br/>Java 17<br/>Port 8080"]
            DB[("MySQL 8.0<br/>Port 3306")]
            PMA["phpMyAdmin<br/>Optional Debug Profile"]

            APP -->|"JDBC / JPA"| DB
            PMA --> DB
        end

        VOL[("Named Volume<br/>student-mysql-data")]
        DB --- VOL
    end

    U -->|"localhost:8082"| APP
    U -.->|"localhost:8085<br/>Debug Profile"| PMA
    U -.->|"localhost:3308<br/>Database Access"| DB
```

### Service Configuration

| Service | Container Port | Host Port | Description |
|---|---:|---:|---|
| Spring Boot | 8080 | 8082 | Student REST API |
| MySQL | 3306 | 3308 | Persistent database |
| phpMyAdmin | 80 | 8085 | Optional database administration |

**Note:** phpMyAdmin is configured under the `debug` Compose profile and is not required for normal application startup.

---

## ✨ Key Features & Implementations

### 1. Student Management Backend
- Spring Boot application with Java 17.
- REST API for student management.
- Spring Data JPA and Hibernate integration.
- MySQL database connectivity.
- Entity relationships between Student and Address.
- Database schema generation using Hibernate.

### 2. Docker Containerization
- Created a custom Docker image for the Spring Boot application.
- Used Eclipse Temurin Java 17 JRE as the runtime image.
- Configured Dockerfile instructions including `FROM`, `WORKDIR`, `COPY`, `EXPOSE`, and `ENTRYPOINT`.
- Used `.dockerignore` to exclude unnecessary build-context files.
- Built and tagged application images.

### 3. Docker Compose Orchestration
- Defined multiple services using Compose YAML.
- Configured application and database environment variables.
- Used service-name-based DNS for container communication.
- Configured service dependencies using `depends_on`.
- Implemented MySQL health checks.
- Configured automatic restart policies.
- Used Compose profiles for optional services.
- Explored service scaling and replicas.

### 4. Persistent Database Storage
- Configured a Docker named volume for MySQL.
- Mounted persistent storage at `/var/lib/mysql`.
- Verified database persistence after removing and recreating containers.
- Demonstrated the difference between container lifecycle and persistent data lifecycle.

### 5. Environment & Configuration Management
- Externalized database credentials using `.env`.
- Added `.env.example` as a safe configuration template.
- Excluded environment secrets from Git using `.gitignore`.
- Separated Docker-specific Spring configuration using the `docker` profile.

---

## 📁 Project Structure

```text
StudentHub/
│
├── .mvn/
│   └── wrapper/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/student/Student/
│   │   │       ├── model/
│   │   │       ├── controller/
│   │   │       ├── service/
│   │   │       └── repository/
│   │   │
│   │   └── resources/
│   │       ├── application.properties
│   │       └── application-docker.properties
│   │
│   └── test/
│
├── .dockerignore
├── .env.example
├── .gitignore
├── Dockerfile
├── compose.yaml
├── compose.override.yaml
├── pom.xml
└── README.md
```

---

## ⚙️ Getting Started

### Prerequisites

Install the following:

- [Java 17](https://adoptium.net/)
- [Maven](https://maven.apache.org/)
- [Docker Desktop](https://www.docker.com/products/docker-desktop/)
- [Git](https://git-scm.com/)

### 1. Clone the Repository

```bash
git clone https://github.com/harsh2308-agr/StudentHub.git

cd StudentHub
```

### 2. Configure Environment Variables

Create a `.env` file in the project root using the example:

```powershell
Copy-Item .env.example .env
```

Update `.env` with your own MySQL root password:

```properties
MYSQL_ROOT_PASSWORD=your_password
```

**Important:** Never commit `.env` or expose database credentials in a public repository.

### 3. Build the Application

```bash
./mvnw clean package
```

On Windows PowerShell:

```powershell
.\mvnw.cmd clean package
```

### 4. Start the Application Using Docker Compose

```bash
docker compose up -d --build
```

### 5. Verify Running Containers

```bash
docker compose ps
```

Check application logs:

```bash
docker compose logs -f app
```

Check database logs:

```bash
docker compose logs -f mysql
```

### 6. Access the Application

| Component | URL |
|---|---|
| Spring Boot Application | http://localhost:8082 |
| MySQL | localhost:3308 |
| phpMyAdmin | http://localhost:8085 (debug profile) |

To start phpMyAdmin:

```bash
docker compose --profile debug up -d phpmyadmin
```

---

## 🐳 Useful Docker Commands

| Command | Description |
|---|---|
| `docker compose up -d` | Start services in detached mode |
| `docker compose up -d --build` | Rebuild and start services |
| `docker compose ps` | List Compose containers |
| `docker compose logs -f app` | Follow application logs |
| `docker compose logs -f mysql` | Follow MySQL logs |
| `docker compose exec app sh` | Open application container shell |
| `docker compose exec mysql sh` | Open MySQL container shell |
| `docker compose stop` | Stop services |
| `docker compose start` | Start stopped services |
| `docker compose down` | Remove containers and network |
| `docker compose config` | Validate merged Compose configuration |
| `docker compose up -d --scale app=3` | Run three application replicas |

**Database safety:** The named MySQL volume is retained when running `docker compose down`. Avoid `docker compose down -v` unless you intentionally want to delete the database volume.

---

## 💾 Database Persistence

StudentHub uses a named Docker volume:

```yaml
volumes:
  student-mysql-data:
```

It is mounted inside the MySQL container:

```yaml
volumes:
  - student-mysql-data:/var/lib/mysql
```

This ensures database files survive container removal and recreation.

**Persistence was tested practically:**

1. Inserted a student record into MySQL.
2. Executed `docker compose down`.
3. Recreated containers using `docker compose up -d`.
4. Queried the database again.
5. Verified that the previously inserted student record was still available.

This demonstrates why persistent storage is essential for stateful applications.

---

## 📚 Docker Concepts Explored

This project was also used as a practical learning environment for the following Docker concepts:

- Docker architecture: images, containers and Docker Engine.
- Dockerfile instructions and image building.
- Image tags, layers and build caching.
- Container lifecycle and inspection.
- Docker bridge networking and container DNS.
- Port mapping and container-to-container communication.
- Bind mounts, named volumes and persistent storage.
- Docker Compose services and configuration.
- Environment variables and configuration management.
- Health checks and service dependencies.
- Restart policies.
- Compose profiles and override files.
- Scaling application services.
- Git and GitHub integration.

---

## 🛣️ Future Improvements

- [ ] Complete student CRUD operations and validation.
- [ ] Add centralized exception handling.
- [ ] Implement request validation and DTOs.
- [ ] Add unit and integration tests.
- [ ] Add Spring Security and authentication.
- [ ] Introduce multi-stage Docker builds.
- [ ] Run containers with non-root users.
- [ ] Configure resource limits.
- [ ] Set up a CI/CD pipeline using GitHub Actions.
- [ ] Explore cloud deployment.

---

## 👨‍💻 Author

**Harsh Agrawal**

Software Developer | Full Stack Engineer

[![GitHub](https://img.shields.io/badge/GitHub-harsh2308--agr-181717?style=for-the-badge&logo=github)](https://github.com/harsh2308-agr)

---

⭐ If you find this project useful, feel free to explore the repository and follow its progress.

**Built to learn. Containerized to understand.**
