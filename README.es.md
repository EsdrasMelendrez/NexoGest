# NexoGest

[English](README.md)

Proyecto académico individual de gestión y punto de venta desarrollado durante mis estudios de Ingeniería en Sistemas. Integra aplicaciones de escritorio y Android mediante una API REST y una base de datos relacional. Se enfoca en lógica de programación, reglas de negocio, integración de sistemas y aprendizaje de nuevas tecnologías, con asistencia de IA durante el desarrollo.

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

- `desktop/`: proyecto NetBeans con Ant, código fuente y verificaciones.
- `mobile/`: proyecto Android Studio y Gradle wrapper.
- `backend/`: API REST, scripts y pruebas.
- `database/`: esquema original y migración adicional.
- `docs/`: instrucciones y limitaciones.

## Instalación

Consulta la [guía de ejecución](docs/setup.md). El sistema se ejecuta localmente y no se ha desplegado en producción. Utiliza una base de pruebas nueva y datos ficticios.

## Alcance y limitaciones

Proyecto de aprendizaje, no apto para producción. Las rutas de la API no exigen autenticación de sesión ni autorización; HTTP de depuración y CORS permisivo no son adecuados para despliegues públicos. No expongas la API a Internet. La integración completa y la compilación Android deben verificarse en el entorno de destino.

## Autor

Esdras Melendrez — proyecto académico individual.
