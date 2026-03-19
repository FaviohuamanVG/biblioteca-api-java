# 📚 Biblioteca API (Backend - Java Spring Boot)

Este es el backend del sistema de biblioteca moderna. Gestiona el catálogo de libros, préstamos y devoluciones.

## 🛠️ Stack Tecnológico
- **Lenguaje:** Java 17
- **Framework:** Spring Boot 3.x
- **Persistencia:** Spring Data JPA
- **Base de Datos:** H2 (In-memory)
- **Utilidades:** Lombok, Maven

## 📋 Endpoints Principales

### Libros (`/api/books`)
*   `GET /api/books`: Obtiene todo el catálogo.
*   `POST /api/books`: Agrega un libro individual.
*   `POST /api/books/bulk`: Agrega una lista de libros.

### Préstamos (`/api/loans`)
*   `POST /api/loans/borrow?userId={id}&bookId={id}`: Registra un préstamo y genera un código BBL.
*   `POST /api/loans/return?returnCode={codigo}`: Procesa la devolución de un libro.

### Usuarios (`/api/users`)
*   `GET /api/users`: Lista de usuarios registrados.
*   `POST /api/users`: Registra un nuevo lector (KID, TEEN, ADULT).

## 🚀 Cómo correr localmente
1. Asegúrate de tener Java 17+ instalado.
2. Ejecuta:
```bash
./mvnw.cmd spring-boot:run
```
3. La consola de H2 está en: `http://localhost:8080/h2-console`
   - **JDBC URL:** `jdbc:h2:mem:bibliotecadb`
   - **User:** `sa`

## 🐳 Docker
```bash
docker build -t biblioteca-backend .
docker run -p 8080:8080 biblioteca-backend
```
