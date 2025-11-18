# 📝 To-Do List API

API REST para gestión de tareas desarrollada con Spring Boot.

## 🚀 Tecnologías utilizadas

- Java 17
- Spring Boot 3.5.7
- Spring Data JPA
- MySQL
- Lombok
- SpringDoc OpenAPI (Swagger)
- Maven

## 📋 Características

- ✅ CRUD completo de tareas
- ✅ Validación de datos
- ✅ Manejo de excepciones personalizado
- ✅ DTOs para Request/Response
- ✅ Documentación con Swagger UI

## ⚙️ Configuración

### Requisitos previos

- JDK 17 o superior
- MySQL 8.0 o superior
- Maven 3.6+

### Base de datos

Crear la base de datos en MySQL:
```sql
CREATE DATABASE todolist_db;
```

### Configuración de aplicación

Editar `src/main/resources/application.yml`:
```yaml
spring:
  datasource:
    username: root
    password: tu_password_aqui  # Configurar tu contraseña de MySQL
```

## 🏃 Ejecutar el proyecto
```bash
mvn spring-boot:run
```

La aplicación estará disponible en: `http://localhost:8080`

## 📚 Documentación API (Swagger)

Acceder a la documentación interactiva:
```
http://localhost:8080/swagger-ui/index.html
```

## 🔗 Endpoints

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | `/api/tasks` | Crear nueva tarea |
| GET | `/api/tasks` | Listar todas las tareas |
| GET | `/api/tasks/{id}` | Obtener tarea por ID |
| PUT | `/api/tasks/{id}` | Actualizar tarea |
| DELETE | `/api/tasks/{id}` | Eliminar tarea |

### Ejemplo de Request (POST/PUT)
```json
{
  "title": "Estudiar Spring Boot",
  "description": "Repasar conceptos de DTOs y Controllers"
}
```

### Ejemplo de Response
```json
{
  "id": 1,
  "title": "Estudiar Spring Boot",
  "description": "Repasar conceptos de DTOs y Controllers",
  "completed": false,
  "createdAt": "2025-11-17"
}
```

## 📁 Estructura del proyecto
```
src/main/java/com/lucasnovello/to_do_list/
├── controller/     # Controladores REST
├── dto/           # Data Transfer Objects
├── exception/     # Manejo de excepciones
├── mapper/        # Conversión entre entidades y DTOs
├── model/         # Entidades JPA
├── repository/    # Repositorios JPA
└── service/       # Lógica de negocio
```

## 👤 Autor

Lucas Novello

## 📄 Licencia

Este proyecto es de código abierto.