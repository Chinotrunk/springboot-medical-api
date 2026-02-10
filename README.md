# 🏥 Medical Consultation API

API REST desarrollada con **Spring Boot** para la gestión de **consultas médicas**, permitiendo registrar médicos, pacientes y reservar consultas de forma segura mediante **JWT**.

Este proyecto fue construido como práctica de backend moderno, aplicando buenas prácticas como arquitectura por capas, validaciones, seguridad y migraciones de base de datos.

---

## 🚀 Funcionalidades

- 🔐 Autenticación con **JWT**
- 👨‍⚕️ Gestión de médicos
- 🧑‍🤝‍🧑 Gestión de pacientes
- 📅 Reserva de consultas médicas
- ✅ Validaciones de negocio (disponibilidad, existencia, estado activo)
- 📄 Documentación automática con **Swagger / OpenAPI**
- 🗄️ Migraciones de base de datos con **Flyway**

---

## 🛠️ Tecnologías utilizadas

### Backend
- **Java 17**
- **Spring Boot 3.3.9
- **Spring Web**
- **Spring Data JPA**
- **Spring Security**
- **Hibernate**

### Base de datos
- **MySQL**
- **Flyway** (versionado y migraciones)

### Seguridad
- **JWT (JSON Web Token)**
- **BCrypt** para encriptación de contraseñas

### Documentación
- **Springdoc OpenAPI**
- **Swagger UI**

### Otras herramientas
- **Maven**
- **Lombok**
- **Postman / Insomnia** (pruebas)

---

## 📐 Arquitectura

El proyecto sigue una arquitectura por capas:

- **Controller**: expone endpoints REST
- **Domain / Service**: contiene la lógica de negocio
- **Repository**: acceso a datos con JPA
- **Infra**: configuración de seguridad y filtros

---

## 🔐 Autenticación

La API utiliza **JWT** para proteger los endpoints.

### Login
```http
POST /login

{
  "login": "admin@correo.com",
  "contrasena": "123456"
}

## Respuesta:

{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}

```

## Usar el token para las requests
