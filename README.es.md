<p align="center"><img src="assets/logo.png" width="100" alt="NexoGest logo"></p>
<h1 align="center">NexoGest</h1>
<p align="center">Sistema de gestión y punto de venta multiplataforma</p>

[English](README.md) · **Español**

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=flat-square) ![Kotlin](https://img.shields.io/badge/Kotlin-Android-7F52FF?style=flat-square) ![Node.js](https://img.shields.io/badge/Node.js-Express-339933?style=flat-square) ![MySQL](https://img.shields.io/badge/MySQL-SQL-4479A1?style=flat-square) ![Architecture](https://img.shields.io/badge/Architecture-MVC-6941C6?style=flat-square) ![API](https://img.shields.io/badge/API-REST-555555?style=flat-square)

Proyecto académico individual de gestión y punto de venta desarrollado durante mis estudios de Ingeniería en Sistemas. Integra aplicaciones de escritorio y Android mediante una API REST y una base de datos relacional. Se enfoca en lógica de programación, reglas de negocio, integración de sistemas y aprendizaje de nuevas tecnologías.

## Demostración del proyecto

Demostración académica de la versión original, grabada en un entorno local.

[![Demostración del proyecto](assets/thumbnail.jpg)](https://youtu.be/UADq3pzT7dM)

[Ver video en YouTube](https://youtu.be/UADq3pzT7dM)

## Capturas de las aplicaciones

### Escritorio

<p align="center"><img src="assets/screenshots/desktop-login.png" width="34%" alt="Desktop login"> <img src="assets/screenshots/desktop-menu.png" width="62%" alt="Desktop menu"></p>

### Aplicación móvil

<p align="center"><img src="assets/screenshots/mobile-login.png" width="28%" alt="Android login"> <img src="assets/screenshots/mobile-menu.png" width="28%" alt="Android menu"></p>

## Funcionalidades

- Inicio de sesión y gestión de clientes, productos, categorías, vendedores y sucursales.
- Registro, historial y detalle de ventas.
- Validación de entradas y reglas de control de duplicados.

## Tecnologías

Java 21, Swing, FlatLaf, Ant, Kotlin, Android, Gradle, Node.js, Express y MySQL.

## Arquitectura

```mermaid
flowchart TD
    D[Escritorio Java Swing - MVC] -->|HTTP JSON| A[API REST Node.js / Express]
    M[Aplicación Android Kotlin] -->|HTTP JSON| A
    A --> B[(MySQL)]
```

## Estructura

- `assets/`: recursos visuales y capturas.

- `desktop/`: proyecto NetBeans con Ant, código fuente y verificaciones.
- `mobile/`: proyecto Android Studio y Gradle wrapper.
- `backend/`: API REST, scripts y pruebas.
- `database/`: esquema original y migración adicional.
- `docs/`: instrucciones y limitaciones.

## Instalación

Consulta la [guía de ejecución](docs/setup.md). El sistema se ejecuta localmente y no se ha desplegado en producción. Utiliza una base de pruebas nueva y datos ficticios.

## Documentación técnica

- [API REST](docs/API.es.md)
- [Base de datos y diagrama entidad-relación](docs/DATABASE.es.md)

## Alcance y limitaciones

Proyecto de aprendizaje, no apto para producción. Las rutas de la API no exigen autenticación de sesión ni autorización; HTTP de depuración y CORS permisivo no son adecuados para despliegues públicos. No expongas la API a Internet. La integración completa y la compilación Android deben verificarse en el entorno de destino.

## Autor

[Esdras Melendrez](https://www.linkedin.com/in/esdrasmelendrez) — proyecto académico individual.
