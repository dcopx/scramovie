# Reglas y Convenciones del Proyecto - `scramovie`

Este archivo centraliza las reglas de arquitectura y convenciones de desarrollo identificadas durante el ciclo de vida del proyecto. Úsalo como referencia en nuevos chats para mantener la consistencia.
## 1. Arquitectura y Diseño
- **Separación de Responsabilidades:** Mantener una clara división entre la capa de Infraestructura (Scraping), Dominio (Entidades de Negocio) y Aplicación/Controller (Exposición de APIs).
- **Service Layer Pattern:** Todo acceso a repositorios debe realizarse exclusivamente a través de la capa de Servicios. Los controladores **NUNCA** deben interactuar directamente con los repositorios (`ContentRepository`, `SourceRepository`, etc.).
- **Naming Conventions:**
  - `HomeController`: Maneja endpoints de listado y dashboard (`/api/v1/home`).
  - `ContentController`: Maneja endpoints de detalle de contenido (`/api/v1/content`).
  - Servicios: Nombres descriptivos terminados en `Service` (ej. `HomeService`).
- **DTO Handling:**
  - `ContentDTO` es abstracto; **NUNCA** debe instanciarse ni inyectarse directamente. Utilizar siempre las subclases concretas (`MovieDTO`, `SeriesDTO`).
- **Mappers & Domain:**
  - Las entidades de dominio **NO deben usarse** en la implementación de los Mappers. Todo mapeo debe realizarse exclusivamente entre entidades de dominio y DTOs, asegurando que las entidades nunca se filtren hacia capas superiores.
- **Inyección de Dependencias:** Usar constructores con `@RequiredArgsConstructor` de Lombok.
- **Patrón Strategy:** La lógica de scraping debe ser extensible e independiente de la fuente. Utilizar interfaces (`ContentScraper`) para permitir múltiples implementaciones sin modificar el código que consume los scrapers.


## 2. Scraping
- **Adaptabilidad:** La lógica de scraping debe ser genérica y adaptable a los cambios en la estructura de los sitios (usar selectores configurables en base de datos siempre que sea posible).
- **Distinción de capas:** Separar claramente la lógica de **descubrimiento** (listado de URLs desde la home) de la lógica de **extracción de detalles** (datos del contenido).
- **Resiliencia:** Manejar excepciones de scraping (por ejemplo, errores de conexión o selectores no encontrados) de forma que no detengan el procesamiento de otras fuentes.

## 3. Código y Estilo
- **Lombok:** Uso intensivo de `@Data`, `@Builder`, `@NoArgsConstructor`, `@AllArgsConstructor` y `@SuperBuilder` para reducir el boilerplate.
- **Java:** Uso de características modernas de Java 21.
- **Logging:** Uso de SLF4J para monitoreo de tareas de scraping y errores.
- **Transaccionalidad:** Uso de `@Transactional` en servicios de escritura/sincronización de base de datos.

## 4. API
- **Formato de Respuesta:** Utilizar `ApiResponse<T>` para estandarizar las respuestas del API.
- **Pagimación:** Utilizar `Pageable` para las consultas de listado.
- **Autenticación:** JWT con `Bearer Token`.

## 5. Gestión del Entorno
- La carpeta del proyecto debe marcarse como "confiable" en el entorno de la CLI de Gemini para permitir operaciones de escritura.
- El proyecto utiliza `roadmap.md` y `Prompt.md` como documentación de alto nivel (aunque estén en la lista de ignorados de la CLI).
