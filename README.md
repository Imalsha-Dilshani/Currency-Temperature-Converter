# 🌍 Currency & Temperature Converter System

A full-stack **Currency and Temperature Conversion System** developed using **Spring Boot, Node.js, MongoDB, Docker, and REST APIs**.

This project provides real-time currency conversion and temperature conversion services with API key authentication, database logging, and containerized deployment using Docker Compose.

---

# 📌 Table of Contents

- [Project Overview](#project-overview)
- [Features](#features)
- [System Architecture](#system-architecture)
- [Technologies Used](#technologies-used)
- [Project Structure](#project-structure)
- [Application Services](#application-services)
- [Database Design](#database-design)
- [API Documentation](#api-documentation)
- [Authentication](#authentication)
- [Docker Deployment](#docker-deployment)
- [Installation Guide](#installation-guide)
- [Testing](#testing)
- [Environment Configuration](#environment-configuration)
- [CI/CD](#cicd)
- [Future Improvements](#future-improvements)
- [Author](#author)

---

# 📖 Project Overview

The **Currency & Temperature Converter System** is a microservice-based application designed to perform currency and temperature conversions.

The system contains multiple independent services:

- Currency Converter Backend
- Temperature Converter Backend
- Web Client Applications
- API Key Service
- MongoDB Database

The application follows a distributed architecture where frontend applications communicate with backend REST APIs.

---

# ✨ Features

## 💱 Currency Converter

- Convert currencies between different countries.
- Exchange rate API integration.
- API key-based authentication.
- Store conversion history.
- MongoDB database integration.
- RESTful API implementation.


## 🌡️ Temperature Converter

- Convert temperature values:
  - Celsius → Fahrenheit
  - Fahrenheit → Celsius
   

- Store conversion records.
- REST API support.
- MongoDB persistence.


## 🔐 Security Features

- API key authentication.
- Secure environment configuration.
- Protected REST endpoints.


## 🐳 DevOps Features

- Dockerized application.
- Docker Compose multi-container deployment.
- MongoDB container integration.
- CI/CD workflow support.

---
## 🏗️ System Architecture

```mermaid
flowchart TD

    A[User] --> B[Web Browser]

    B --> C[Currency Web Client<br/>Node.js<br/>Port:3002]
    B --> D[Temperature Web Client<br/>Node.js<br/>Port:3001]

    C --> E[Currency Backend<br/>Spring Boot<br/>Port:8081]
    D --> F[Temperature Backend<br/>Spring Boot<br/>Port:8082]

    E --> G[(MongoDB<br/>Port:27017)]
    F --> G

    G --> H[Database: CurrencyConverter]
    H --> I[Collections:<br/>apiKey<br/>currencyLog<br/>temperatureLog]

    E --> J[API Key Service<br/>Authentication]
    F --> J
```
---

# 🛠️ Technologies Used


## Backend Technologies

| Technology | Purpose |
|------------|---------|
| Java | Programming Language |
| Spring Boot | REST API Development |
| Maven | Dependency Management |
| MongoDB | Database |
| REST API | Communication |


## Frontend Technologies

| Technology | Purpose |
|------------|---------|
| Node.js | Web Server |
| HTML | User Interface |
| JavaScript | Client Logic |


## DevOps Technologies

| Technology | Purpose |
|------------|---------|
| Docker | Containerization |
| Docker Compose | Multi-container Deployment |
| GitHub Actions | CI/CD Pipeline |


## Testing Tools

| Tool | Purpose |
|------|---------|
| Postman | API Testing |

---
## 📂 Project Structure

```text
SOC_Project_01
│
├── 📁 .github
│   └── 📁 workflows
│       └── ci-cd.yml
│
├── 📁 CurrencyConverter
│   │
│   ├── 📁 src
│   │   ├── 📁 main
│   │   │   ├── 📁 java
│   │   │   │   └── 📁 com.example.CurrencyConverter
│   │   │   │       │
│   │   │   │       ├── 📁 controller
│   │   │   │       │   ├── CurrencyController.java
│   │   │   │       │   └── HomeController.java
│   │   │   │       │
│   │   │   │       ├── 📁 model
│   │   │   │       │   ├── ApiKey.java
│   │   │   │       │   └── CurrencyLog.java
│   │   │   │       │
│   │   │   │       ├── 📁 repository
│   │   │   │       │   ├── ApiKeyRepository.java
│   │   │   │       │   └── CurrencyRepository.java
│   │   │   │       │
│   │   │   │       ├── 📁 service
│   │   │   │       │   └── CurrencyService.java
│   │   │   │       │
│   │   │   │       └── CurrencyConverterApplication.java
│   │   │   │
│   │   │   └── 📁 resources
│   │   │       └── application.yaml
│   │   │
│   │   └── 📁 test
│   │
│   ├── Dockerfile
│   ├── pom.xml
│   └── mvnw
│
│
├── 📁 tempconverter
│   │
│   ├── 📁 src
│   │   ├── 📁 main
│   │   │   ├── 📁 java
│   │   │   │   └── 📁 com.example.tempconverter
│   │   │   │       │
│   │   │   │       ├── 📁 controller
│   │   │   │       │   ├── HomeController.java
│   │   │   │       │   └── TemperatureController.java
│   │   │   │       │
│   │   │   │       ├── 📁 model
│   │   │   │       │   ├── ApiKey.java
│   │   │   │       │   └── TemperatureLog.java
│   │   │   │       │
│   │   │   │       ├── 📁 repository
│   │   │   │       │   ├── ApiKeyRepository.java
│   │   │   │       │   └── TemperatureRepository.java
│   │   │   │       │
│   │   │   │       ├── 📁 service
│   │   │   │       │   └── TemperatureService.java
│   │   │   │       │
│   │   │   │       └── TempconverterApplication.java
│   │   │   │
│   │   │   └── 📁 resources
│   │   │       └── application.yaml
│   │   │
│   │   └── 📁 test
│   │
│   ├── Dockerfile
│   ├── pom.xml
│   └── mvnw
│
│
├── 📁 currency-web-client
│   │
│   ├── index.html
│   ├── server.js
│   ├── package.json
│   ├── package-lock.json
│   └── Dockerfile
│
│
├── 📁 tempconverter-web-client
│   │
│   ├── index.html
│   ├── server.js
│   ├── package.json
│   ├── package-lock.json
│   ├── temp-web.env
│   └── Dockerfile
│
│
├── 📁 api-key-service
│
│
├── 📄 Docker-compose.yml
├── 📄 package.json
├── 📄 package-lock.json
├── 📄 .gitignore
└── 📄 README.md
```
---

# 🚀 Application Services


| Service | Description | Port |
|-|-|-|
| Currency Backend | Currency conversion REST API | 8081 |
| Temperature Backend | Temperature conversion REST API | 8082 |
| Currency Frontend | Currency UI | 3002 |
| Temperature Frontend | Temperature UI | 3001 |
| MongoDB | Database Service | 27017 |


---

# 🗄️ Database Design

## MongoDB Database


Collections:
 - apiKey
 - currencyLog
 - temperatureLog

## Docker Deployment
Build and Run Containers

Navigate to project folder: cd SOC_Project_01
Build images: docker-compose build
Start application: docker-compose up
Run in background: docker-compose up -d
Check containers: docker ps
Stop containers: docker-compose down

## ⚙️ Installation Guide
Requirements

Install the following:

Java JDK 21+
Maven
Node.js
Docker Desktop
MongoDB
Git

## Clone Repository
git clone https://github.com/Imalsha-Dilshani/Currency-Temperature-Converter.git

## 🧪 Testing

API testing performed using Postman.

Test scenarios:

✅ Valid currency conversion

✅ Invalid currency input

✅ Temperature conversion

✅ Invalid API key

✅ Database logging

✅ REST API response validation

## 🔄 CI/CD Pipeline

GitHub Actions workflow is configured for:

Code checkout
Build verification
Automated workflow execution

## Location:

.github/workflows/ci-cd.yml

## 🚀 Future Improvements
Add user authentication system.
Add currency conversion charts.
Improve UI design.
Add automated unit testing.
Deploy using cloud services.
Add monitoring and logging.


## 👩‍💻 Author

Imalsha Dilshani

Information Technology Undergraduate