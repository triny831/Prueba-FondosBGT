# 🚀 BGT Fondos API

API REST para la gestión de fondos de inversión y transacciones, desarrollada con Spring Boot siguiendo principios de arquitectura hexagonal (Ports & Adapters).

---

## 📌 📖 Descripción

BGT Fondos es un sistema backend que permite:

* 📊 Crear y consultar fondos de inversión
* 💰 Registrar transacciones (suscripciones y retiros)
* 🔐 Gestionar autenticación y autorización mediante JWT
* 🧠 Aplicar reglas de negocio y validaciones robustas

El proyecto está diseñado con enfoque en **escalabilidad, mantenibilidad y buenas prácticas de desarrollo backend**.

---

## 🧱 🏗️ Arquitectura

El proyecto implementa **Arquitectura Hexagonal (Ports & Adapters)**:

```
domain/
  model/
  port/
    in/
    out/

application/
  service/

infrastructure/
  controller/
  repository/
  security/
  mapper/

shared/
  exception/
```

### 🎯 Principios aplicados

* Separación de responsabilidades
* Desacoplamiento del dominio
* Inversión de dependencias
* Código testeable

---

## ⚙️ 🛠️ Tecnologías

* ☕ Java 17+
* 🌱 Spring Boot
* 🔐 Spring Security + JWT
* 🍃 MongoDB
* 🧪 JUnit 5 + Mockito
* 🐳 Docker
* 📦 Maven

---

## 🔐 🔑 Seguridad

* Autenticación basada en JWT
* Autorización por roles (`ROLE_USER`, `ROLE_ADMIN`)
* Protección de endpoints con `@PreAuthorize`

### 📌 Ejemplo:

* `ADMIN` → puede crear fondos
* `USER` → puede consultar y realizar transacciones

---

## 📡 🧩 Endpoints principales

### 🔹 Fondos

| Método | Endpoint    | Descripción          | Rol requerido |
| ------ | ----------- | -------------------- | ------------- |
| POST   | /funds      | Crear fondo          | ADMIN         |
| GET    | /funds      | Listar fondos        | USER          |
| GET    | /funds/{id} | Obtener fondo por ID | USER          |

---

### 🔹 Transacciones

| Método | Endpoint                | Descripción       | Rol  |
| ------ | ----------------------- | ----------------- | ---- |
| POST   | /transactions           | Crear transacción | USER |
| GET    | /transactions/fund/{id} | Listar por fondo  | USER |

---

## 📦 📥 Ejemplo Request

### Crear fondo

```json
{
  "name": "Fondo Premium",
  "amount": 1000
}
```

---

### Crear transacción

```json
{
  "fundId": "123",
  "amount": 200,
  "type": "SUBSCRIPTION"
}
```

---

## ⚠️ 🧠 Manejo de errores

La API retorna respuestas estandarizadas:

```json
{
  "timestamp": "2026-01-01T12:00:00",
  "message": "Validation error",
  "code": "VALIDATION_ERROR",
  "details": [
    "amount: must be greater than 0"
  ]
}
```

---

## 🧪 🔬 Testing

Se implementaron pruebas con:

* JUnit 5
* Mockito
* MockMvc

### ✔️ Cobertura incluye:

* Casos exitosos
* Validaciones
* Reglas de negocio
* Manejo de errores

---

## 🐳 🚀 Ejecución con Docker

```bash
docker build -t bgt-fondos .
docker run -p 8080:8080 bgt-fondos
```

---

## ▶️ 🚀 Ejecución local

```bash
mvn clean install
mvn spring-boot:run
```

---

## 🧠 🎯 Decisiones técnicas

* Uso de arquitectura hexagonal para desacoplar lógica de negocio
* Implementación de DTOs para evitar exposición de entidades
* Manejo centralizado de excepciones
* Seguridad basada en roles para control de acceso

---

## 🚀 📈 Mejoras futuras

* Implementación de MapStruct
* Testcontainers para pruebas de integración
* CI/CD pipeline
* Observabilidad (logs + métricas)

---

## 👨‍💻 Autor

Desarrollado por Alejandro Serrano
Backend Developer | Java | Spring Boot | AWS

---

## 💬 🎯 Nota para reclutadores

Este proyecto fue diseñado aplicando buenas prácticas de desarrollo backend, enfocándose en:

* Código limpio
* Arquitectura escalable
* Seguridad
* Testing

---
