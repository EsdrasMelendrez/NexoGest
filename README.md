# NexoGest

[Español](README.es.md)

Individual academic point-of-sale and management system developed during my Systems Engineering studies. The project integrates desktop and Android clients with a shared REST API and relational database. It focuses on programming logic, business rules, system integration and learning new technologies, with AI-assisted development.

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

- `desktop/`: NetBeans Ant project, source and verification code.
- `mobile/`: Android Studio project and Gradle wrapper.
- `backend/`: REST API, scripts and tests.
- `database/`: original schema and additional migration.
- `docs/`: setup instructions and limitations.

## Getting started

See [setup instructions](docs/setup.md). The project runs locally and has not been deployed to production. Use a fresh test database and synthetic data only.

## Scope and limitations

This is a learning project, not a production-ready POS. API routes do not enforce session authentication or authorization; local debug HTTP and permissive CORS are not suitable for public deployment. Do not expose the API to the internet. Full integration and Android builds must be verified in the target environment.

## Author

Esdras Melendrez — individual academic project.
