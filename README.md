# API de Ejemplo con Swagger (OpenAPI)

Este es un proyecto de ejemplo que muestra cómo documentar una API REST con SpringDoc OpenAPI (anteriormente conocido como Swagger).

## Requisitos

- Java 21 o superior
- Maven 3.6 o superior

## Cómo ejecutar la aplicación

1. Clona el repositorio
2. Navega al directorio del proyecto
3. Ejecuta el siguiente comando:

```bash
mvn spring-boot:run
```

## Documentación de la API

Una vez que la aplicación esté en ejecución, puedes acceder a la documentación interactiva en:

- **Interfaz Swagger UI**: http://localhost:8080/swagger-ui.html
- **Documentación OpenAPI (JSON)**: http://localhost:8080/api-docs

## Endpoints disponibles

- `GET /api/productos` - Obtener todos los productos
- `GET /api/productos/{id}` - Obtener un producto por ID
- `POST /api/productos` - Crear un nuevo producto

## Personalización

Puedes personalizar la documentación modificando las anotaciones en los controladores y modelos. Consulta la [documentación oficial de SpringDoc](https://springdoc.org/) para más detalles.
