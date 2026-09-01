# 🏢 Sistema de Gestión de la Estructura Organizacional del SENA

> **API RESTful backend y arquitectura cliente-servidor** desarrollada para la administración centralizada de la jerarquía institucional del **Servicio Nacional de Aprendizaje (SENA)** — *Centro de Gestión de Mercados, Logística y Tecnologías de la Información (CGMLTI)*.

---

## 📌 Introducción y Contexto

La estructura organizacional del SENA está conformada por niveles administrativos interrelacionados: una **Regional** agrupa varios **Centros de Formación**, cada Centro opera diferentes **Sedes**, y cada Sede dispone de **Ambientes de Aprendizaje** (aulas y laboratorios técnicos).

Este sistema centraliza la información en una plataforma accesible, evitando la duplicidad de datos, la pérdida de consistencia y facilitando las operaciones CRUD mediante servicios HTTP en una arquitectura desacoplada.

---

## 🎯 Objetivos del Sistema

* **Objetivo General:** Administrar de manera eficiente la jerarquía organizacional del SENA (Regionales, Centros, Sedes y Ambientes) garantizando la integridad referencial y escalabilidad del sistema.
* **Objetivos Específicos:**
  * Implementar servicios RESTful con **Java 17 y Spring Boot**.
  * Aplicar el patrón **DTO (Data Transfer Object)** para desacoplar las entidades JPA de la capa de presentación.
  * Establecer relaciones jerárquicas en **MySQL** (`1:N` entre Regional → Centro, Centro → Sede, Sede → Ambiente).
  * Documentar y validar endpoints con **Swagger / OpenAPI** y colecciones de **Postman**.
  * Consumir la API mediante un frontend desacoplado desarrollado en **Vue.js** e **Axios**.

---

## 🛠️ Stack Tecnológico

| Capa | Tecnología / Herramienta |
| :--- | :--- |
| **Backend** | Java 17, Spring Boot 3.x, Spring Data JPA, Hibernate |
| **Base de Datos** | MySQL 8.x |
| **Frontend** | Vue.js (Módulo desacoplado en `frontend-sena`), Axios |
| **Pruebas & Doc API** | Swagger UI (OpenAPI 3.0), Postman |
| **Build & Tools** | Apache Maven (`.mvn`), Lombok |
| **Control de Versiones** | Git & GitHub |

---

## 📐 Modelo de Datos y Entidades Principales

El sistema modela 4 entidades principales interrelacionadas:

1. **`Regional.java`**: Entidad territorial de mayor nivel (Código único, Nombre).
2. **`Centro.java`**: Centro de formación vinculado a una Regional (`regional_id` FK).
3. **`Sede.java`**: Ubicación física operativa de un Centro (`centro_id` FK).
4. **`Ambiente.java`**: Aula o laboratorio de formación técnica asignado a una Sede (`sede_id` FK).

### 📋 Reglas de Negocio Incorporadas:
* Una Sede pertenece a un único Centro de Formación.
* Un Centro de Formación pertenece a una única Regional.
* No se permite crear un Centro sin asignar una Regional existente.
* No se permite crear una Sede sin asociar un Centro válido.
* Códigos institucionales y nombres de Regionales/Centros son únicos.

---

## 🏗️ Arquitectura del Código Fuente

El proyecto sigue una arquitectura limpia dividida por capas de responsabilidad:

```text
src/main/java/com/Proyecto2/Estructura_Sena/
├── Config/         # Configuración de Seguridad, CORS y Swagger
├── Controller/     # Enrutadores API REST (Endpoints HTTP)
├── DTO/            # Objetos de Transferencia de Datos (Request/Response)
├── Exception/      # Manejo global de excepciones (HTTP 400, 404, 500)
├── Model/          # Entidades JPA mapeadas a tablas MySQL
├── Repository/     # Interfaces Spring Data JPA para consultas BD
└── Service/        # Capa de Lógica de Negocio e implementación

Documentación de la API REST (Endpoints)
🔵 Módulo Regionales (/api/regionales)
GET /api/regionales — Obtiene la lista completa de Regionales (HTTP 200 OK).

GET /api/regionales/{id} — Obtiene el detalle de una Regional por ID (HTTP 200 OK / 404 Not Found).

POST /api/regionales — Crea una nueva Regional (HTTP 201 Created).

PUT /api/regionales/{id} — Actualiza los datos de una Regional (HTTP 200 OK).

DELETE /api/regionales/{id} — Elimina una Regional (HTTP 204 No Content).

🟢 Módulo Centros (/api/centros)
GET /api/centros — Lista todos los Centros con su Regional asociada.

POST /api/centros — Registra un Centro asociado a regional_id.

PUT /api/centros/{id} — Actualiza información del Centro.

🟡 Módulo Sedes (/api/sedes)
GET /api/sedes — Consulta las sedes físicas registradas.

POST /api/sedes — Registra una Sede vinculada a centro_id.

DELETE /api/sedes/{id} — Elimina una Sede física.

**Guía de Instalación y Ejecución Local**
**1. Clonar el repositorio**
**Bash**
git clone [https://github.com/Johan-dev32/Proyecto-Estructura-SENA.git](https://github.com/Johan-dev32/Proyecto-Estructura-SENA.git)
cd Proyecto-Estructura-SENA

**2. Configurar la Base de Datos en MySQL**
Crea la base de datos en tu servidor local de MySQL:

**SQL**
CREATE DATABASE sena_estructura_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

**3. Configurar variables de aplicación**
Edita el archivo src/main/resources/application.properties:

**Properties**
spring.datasource.url=jdbc:mysql://localhost:3306/sena_estructura_db?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=tu_contraseña

# Hibernate & JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

**4. Ejecutar el Servidor Spring Boot**
**Bash**
# Ejecutar en Windows / Linux con Maven Wrapper
./mvnw spring-boot:run
La API estará disponible en http://localhost:8080.

**5. Acceso a Documentación Interactiva (Swagger UI)**
Una vez iniciada la aplicación, accede a la documentación interactiva en:
http://localhost:8080/swagger-ui.html

**Autor**
Johan Andrés Tamara Salas

Tecnólogo en Análisis y Desarrollo de Software (ADSO) — Ficha 3147236

Centro de Gestión de Mercados, Logística y Tecnologías de la Información (CGMLTI) — SENA
