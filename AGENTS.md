# Contexto del Proyecto: API REST Backend Java

## Stack y Comandos Oficiales
- **Lenguaje y Framework:** Java 21 (LTS) + Spring Boot 3.4 + Spring Data JPA
- **Gestor de compilación:** Apache Maven (`./mvnw` obligatorio; no generar archivos de Gradle)
- **Base de datos:** PostgreSQL 16 (migraciones versionadas en `src/main/resources/db/migration`)
- **Levantar servidor local:** `./mvnw spring-boot:run -Dspring-boot.run.profiles=dev`
- **Ejecutar pruebas:** `./mvnw test` (JUnit 5 + Mockito + Testcontainers)

## Arquitectura y Reglas de Código
- **Estructura de paquetes:** Organización por dominio (`com.proyecto.<modulo>.{domain,application,infrastructure}`).
- **Inmutabilidad:** Usa `record` de Java para todos los DTOs de request/response; prohíbe exponer entidades `@Entity` directamente en los `@RestController`.
- **Validación y Errores:** Valida entradas con `jakarta.validation` (`@Valid`) y maneja excepciones globalmente con `@RestControllerAdvice` devolviendo `ProblemDetail` (RFC 7807).
- **Seguridad:** Consultas parametrizadas (JPQL/Criteria), cero credenciales en `application.yml` (usar variables de entorno).

## Orquestación de Agentes ECC
- Implementa cada historia aplicando la skill `springboot-tdd` (test en rojo primero, cobertura mínima 80 %).
- Tras escribir código, audita con `java-reviewer` y `springboot-security`; ante errores de compilación o dependencias, delega a `java-build-resolver`.
