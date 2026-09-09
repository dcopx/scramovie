Roadmap del Proyecto: Sistema de Scraping y Gestión de Contenido
Este documento define las etapas necesarias para pasar de la prueba de concepto a una aplicación funcional robusta utilizando Java 21, Spring MVC y Jakarta EE.
Fase 1: Configuración y Modelado de Datos
Configuración del Proyecto: Asegurar dependencias de Spring Boot Starter Web, Data JPA, Lombok y Jsoup en pom.xml.
Definición del Dominio (Modelado): Crear las entidades @Entity y los DTOs correspondientes usando Lombok (@Data, @Builder, @AllArgsConstructor).
Entidades clave: Content (Base), Movie, Series, Actor, Genre.
Configuración de Base de Datos: Configurar el motor de base de datos (ej. PostgreSQL o MySQL) y los perfiles de application.properties.
L8: Fase 2: Desarrollo del Motor de Scraping (Arquitectura Fuente-Agnóstica)
L9: Cliente de Scraping: Implementar un motor de scraping genérico y basado en configuración (definida en la entidad `Source`), eliminando la lógica hardcodeada.
L10: Extractor de Datos Dinámico: Utilizar selectores configurables (`paginationSelector`, `linkExtractorSelector`, `contentUrlPattern`) para la obtención dinámica de datos de múltiples fuentes.
Títulos, URLs, descripciones, años, géneros y lista de actores.
Manejo de Paginación: Implementar la lógica para navegar a través del botón "Cargar más" o iterar las páginas de resultados.
Gestión de Sesiones/Cookies (si es necesario): Asegurar que las peticiones tengan los headers adecuados para evitar bloqueos.
Fase 3: Persistencia y Lógica de Negocio
Repositorios: Implementar interfaces JpaRepository para la gestión de las entidades.
Servicio de Sincronización: Crear un servicio que orqueste la obtención de datos del sitio web y su almacenamiento/actualización en la base de datos (evitar duplicados usando un identificador único, ej. la URL).
Fase 4: API y Presentación
Controladores (Spring MVC): Crear endpoints para consultar la base de datos (ej: /api/peliculas, /api/series/buscar).
Vista (Frontend): Si se requiere, desarrollar las plantillas para mostrar el contenido recolectado.
Fase 5: Automatización y Optimización
Programación de Tareas: Implementar @Scheduled de Spring para que el proceso de scraping se ejecute automáticamente (ej. una vez al día).
Manejo de Errores y Logs: Añadir un sistema de logs robusto (SLF4J) para monitorear fallos en el scraping.
Optimización: Implementar caché o procesamiento asíncrono si el volumen de datos es muy alto.
Fase 6: Despliegue
Dockerización: Crear un Dockerfile para empaquetar la aplicación.
Despliegue: Configurar el despliegue en un entorno de servidor o nube.