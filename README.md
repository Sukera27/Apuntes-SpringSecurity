# Autenticacion con Spring Security + JWT

## 📖 Descripción

Este proyecto es una **API REST** desarrollada con **Spring Boot** que implementa un sistema completo de **autenticación y autorización mediante JWT** (JSON Web Tokens).

Incluye:
- Registro de usuarios
- Login con Access y Refresh Token
- Endpoints protegidos
- Roles dinámicos integrados con Spring Security
- Seguridad Stateless (sin sesiones)

---

## 🧱 Arquitectura del proyecto
```
org.vedruna.socialnetwork
├── persistance
│   ├── model
│   │   ├── User.java
│   │   └── Rol.java
│   └── repository
│       ├── UserRepository.java
│       └── RolRepository.java
├── security
│   ├── config
│   │   ├── ApplicationConfig.java
│   │   └── SecurityConfig.java
│   ├── controller
│   │   └── AuthController.java
│   ├── filter
│   │   └── JwtAuthenticationFilter.java
│   └── service
│       ├── AuthService.java
│       └── JWTServiceImpl.java

```
---

## 🔐 Seguridad y JWT

### Access Token
- Duración corta
- Se envía en cada request protegida
- Header:
Authorization: Bearer <ACCESS_TOKEN>

### Refresh Token
- Duración larga
- Permite generar nuevos Access Tokens
- Endpoint: /auth/refresh

---

## 🔁 Flujo de autenticación

1. Registro → POST /auth/register
2. Login → POST /auth/login
3. Acceso protegido → Authorization Bearer
4. Renovación token → POST /auth/refresh

---

## 🛡️ Buenas prácticas

- BCrypt para contraseñas
- Stateless JWT
- Roles dinámicos
- Filtro JWT antes de UsernamePasswordAuthenticationFilter
- Separación clara de capas

