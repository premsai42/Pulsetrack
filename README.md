# PulseTrack - Real-time Performance Monitoring SaaS

PulseTrack is a lightweight, real-time website monitoring tool built with Spring Boot. It provides live dashboard updates on website health using WebSockets and offers a simple REST API to add new websites for monitoring.

---

## 🚀 Overview

This application allows users to monitor the status (UP or DOWN) of any website in real-time. It features a decoupled architecture with a Spring Boot backend and a simple vanilla JavaScript frontend. Asynchronous health checks are performed to ensure the application remains responsive, and results are pushed instantly to the dashboard via WebSockets. The entire application is containerized with Docker for easy setup and deployment.

---

## ✨ Features

-   **Real-time Monitoring**: Live status updates are pushed to the dashboard using Spring WebSockets (STOMP).
-   **Asynchronous Health Checks**: Non-blocking HTTP requests to check website status, ensuring the application remains scalable.
-   **Decoupled Frontend**: A simple, clean UI built with HTML, Tailwind CSS, and vanilla JavaScript.
-   **REST API**: An API endpoint to programmatically add new websites to monitor.
-   **Containerized**: Comes with a `docker-compose.yml` file to easily run the application and its Redis dependency.

---

## 🛠️ Tech Stack

-   **Backend**: Java 17, Spring Boot
-   **Real-time Communication**: Spring WebSocket
-   **Messaging**: Redis (via Docker)
-   **Frontend**: HTML, Tailwind CSS, JavaScript (with SockJS & Stomp.js)
-   **Build Tool**: Apache Maven
-   **Containerization**: Docker & Docker Compose

---

## 📋 Prerequisites

Before you begin, ensure you have the following installed on your system:

-   [Java Development Kit (JDK) 17+](https://www.oracle.com/java/technologies/downloads/)
-   [Apache Maven](https://maven.apache.org/download.cgi)
-   [Docker](https://www.docker.com/products/docker-desktop/)
-   [Docker Compose](https://docs.docker.com/compose/install/)

---

## ▶️ How to Run

Follow these steps to get the application up and running locally.

### 1. Start the Redis Container

Open a terminal and navigate to the project's root directory. Run the following command to start the Redis service:

```bash
docker-compose up -d

2. Build the Application
Use Maven to compile the source code and package it into a runnable JAR file:

mvn clean install

3. Run the Application
Once the build is successful, start the Spring Boot application:

java -jar target/sdk-0.0.1-SNAPSHOT.jar

4. Access PulseTrack
Open your web browser and navigate to:

http://localhost:8080

You should now see the PulseTrack dashboard. You can add a URL (e.g., google.com) to start monitoring its status.

📁 Project Structure
The project follows a standard Maven layout:

pulsetrack/
├── docker-compose.yml      # Docker configuration for Redis
├── pom.xml                 # Maven build file
└── src/
    ├── main/
        ├── java/com/pulsetrack/sdk/
        │   ├── config/         # WebSocket configuration
        │   ├── controller/     # REST API controllers
        │   ├── model/          # Data models (POJOs)
        │   └── service/        # Business logic
        └── resources/
            ├── static/         # HTML, CSS, JS files
            └── application.properties # Spring Boot configuration
    
🔌 API Endpoint
Add a Website for Monitoring
URL: /api/health/check

Method: POST

Body: text/plain

Description: Triggers a health check for the provided URL.

Example Request (using cURL):

curl -X POST -H "Content-Type: text/plain" --data "[https://www.github.com](https://www.github.com)" http://localhost:8080/api/health/check
