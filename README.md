<p align="center"><img src="assets/logo.png" width="100" alt="NexoGest logo"></p>
<h1 align="center">NexoGest</h1>
<p align="center">Multiplatform point-of-sale and management system</p>

**English** · [Español](README.es.md)

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=flat-square) ![Kotlin](https://img.shields.io/badge/Kotlin-Android-7F52FF?style=flat-square) ![Node.js](https://img.shields.io/badge/Node.js-Express-339933?style=flat-square) ![MySQL](https://img.shields.io/badge/MySQL-SQL-4479A1?style=flat-square) ![Architecture](https://img.shields.io/badge/Architecture-MVC-6941C6?style=flat-square) ![API](https://img.shields.io/badge/API-REST-555555?style=flat-square)

Individual academic point-of-sale and management system developed during my Systems Engineering studies. The project integrates desktop and Android clients with a shared REST API and relational database. It focuses on programming logic, business rules, system integration and learning new technologies.

## Project demonstration

Academic demonstration of the original version, recorded in a local environment.

[![Project demonstration](assets/thumbnail.jpg)](https://youtu.be/UADq3pzT7dM)

[Watch on YouTube](https://youtu.be/UADq3pzT7dM)

## Application screenshots

### Desktop

<p align="center"><img src="assets/screenshots/desktop-login.png" width="34%" alt="Desktop login"> <img src="assets/screenshots/desktop-menu.png" width="62%" alt="Desktop menu"></p>

### Mobile application

<p align="center"><img src="assets/screenshots/mobile-login.png" width="28%" alt="Android login"> <img src="assets/screenshots/mobile-menu.png" width="28%" alt="Android menu"></p>

## Features

- Login and catalog management: customers, products, categories, sellers and branches.
- Sales registration, history and detail management.
- Input validation and duplicate-control rules.

## Technologies

Java 21, Swing, FlatLaf, Ant, Kotlin, Android, Gradle, Node.js, Express and MySQL.

## Architecture

```mermaid
flowchart TD
    D[Java Swing desktop - MVC] -->|HTTP JSON| A[Node.js / Express REST API]
    M[Kotlin Android app] -->|HTTP JSON| A
    A --> B[(MySQL)]
```

## Repository structure

- `assets/`: branding and application screenshots.

- `desktop/`: NetBeans Ant project, source and verification code.
- `mobile/`: Android Studio project and Gradle wrapper.
- `backend/`: REST API, scripts and tests.
- `database/`: original schema and additional migration.
- `docs/`: setup instructions and limitations.

## Getting started

See [setup instructions](docs/setup.md). The project runs locally and has not been deployed to production. Use a fresh test database and synthetic data only.

## Technical documentation

- [REST API reference](docs/API.md)
- [Database and entity-relationship diagram](docs/DATABASE.md)

## Scope and limitations

This is a learning project, not a production-ready POS. API routes do not enforce session authentication or authorization; local debug HTTP and permissive CORS are not suitable for public deployment. Do not expose the API to the internet. Full integration and Android builds must be verified in the target environment.

## Author

[Esdras Melendrez](https://www.linkedin.com/in/esdrasmelendrez) — individual academic project.
