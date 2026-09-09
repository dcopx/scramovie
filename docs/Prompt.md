# Documentación Técnica: Movie Content Aggregator & Scraper

## 1. Objetivo del Sistema
Desarrollar una plataforma capaz de extraer metadatos de películas desde fuentes web dinámicas, normalizar dicha información y exponerla a través de una API RESTful consistente, independientemente de los cambios en la estructura o URL de los sitios web de origen.

## 2. Estrategia frente a la Variabilidad (URLs y Estructura)
Para garantizar la resiliencia ante cambios en los sitios web de origen, el sistema implementa:

*   **Patrón Strategy & Adapter:** El sistema no depende de una implementación de scraping fija. Cada fuente de datos tiene un `SourceAdapter` específico. Cuando una URL cambia o el sitio modifica su DOM, solo es necesario actualizar o crear un nuevo adaptador, sin afectar el core de negocio o los endpoints de la API.
*   **Modelo Canónico:** Todos los adaptadores están obligados a mapear los datos extraídos a un `MovieCanonicalModel`. La API siempre expone este modelo canónico, asegurando que los consumidores front-end nunca se vean afectados por cambios en el sitio origen.
*   **Gestión de Fuentes Dinámica:** La configuración de las URLs, selectores CSS/XPath y parámetros de scraping se almacenan en una base de datos, permitiendo actualizaciones en tiempo real sin necesidad de recompilar el código.

## 3. Arquitectura
*   **Hexagonal Architecture:** 
    *   **Core:** Entidades de negocio (`Movie`, `Source`).
    *   **Puertos:** Interfaces de `ScraperEngine` y `MovieRepository`.
    *   **Adaptadores:** Implementaciones de scraping (Jsoup/Playwright), repositorios (JPA) y controladores REST.
*   **Domain-Driven Design (DDD):** Contextos delimitados para la gestión de fuentes y el catálogo de películas.

## 4. API REST (v1)
*   **Base URL:** `/api/v1`
*   **Autenticación:** JWT (Bearer Token) en todos los endpoints.
*   **Endpoints:**
    *   `GET /movies`: Listado paginado (normalizado).
    *   `GET /movies/{id}`: Detalle de película.
    *   `POST /sources`: Registro/Actualización de fuentes dinámicas.
    *   `POST /admin/scraper/trigger`: Disparador de extracción para fuentes configuradas.

## 5. Recomendaciones de Seguridad y DevOps
*   **Resiliencia:** Implementación de Circuit Breaker (Resilience4j) para manejar fallos en la conexión con sitios de origen.
*   **Seguridad:** Validación de JWT, Rate Limiting por cliente, y encriptación de configuraciones de scraping sensibles (credenciales de proxies).
*   **Escalabilidad:** Procesamiento asíncrono de tareas de scraping mediante colas de mensajes para evitar el bloqueo del servicio web.

## 6. Stack Tecnológico
*   Java 21, Spring Boot 4.1.0, JPA/Hibernate, Maven.
