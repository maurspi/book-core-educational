# 📚 Book Core - Módulo de Lógica de Negocio (Versión Educativa)

## 📖 Descripción

**Book Core** es el módulo central de la aplicación de gestión de biblioteca. Contiene toda la lógica de negocio, persistencia de datos y administración de estados de los libros.

Este módulo implementa múltiples patrones de diseño (Factory Method, Builder, Singleton, State, Adapter) siguiendo principios SOLID y arquitectura limpia.

**💡 Nota Importante**: Este proyecto utiliza **SQL en Docker** para facilitar la configuración del entorno de desarrollo. No requiere instalación local de PostgreSQL.

---

## 🏗️ Arquitectura

Este módulo sigue una **arquitectura en capas**:

```
┌─────────────────────────────────────┐
│         API Layer                   │
│  (Controllers, Contracts, DTOs)     │
├─────────────────────────────────────┤
│       Business Layer                │
│  (Services, Factory, State)         │
├─────────────────────────────────────┤
│      Persistence Layer              │
│  (Entities, Repositories)           │
├─────────────────────────────────────┤
│      Infrastructure                 │
│  (Mappers, Exceptions, Enums)       │
└─────────────────────────────────────┘
```

---

## 🎯 Patrones de Diseño Implementados

### Patrones de Creación
- **Factory Method**: `ILibroCreator` / `LibroCreator` - Encapsula la creación de libros
- **Builder**: Utilizado en DTOs y entidades vía Lombok `@Builder`
- **Singleton**: Servicios y componentes gestionados por Spring (`@Service`, `@Component`)

### Patrones Estructurales
- **Adapter**: `EstadoLibroConverter` - Adapta entre objetos Estado Java y String en BD

### Patrones de Comportamiento
- **State**: `EstadoLibro`, `DisponibleState`, `PrestadoState` - Maneja estados del libro

---

## 🛠️ Tecnologías

- **Java**: 21
- **Spring Boot**: 3.x
- **Spring Data JPA**: Persistencia
- **PostgreSQL**: Base de datos SQL (ejecutada en contenedor Docker)
- **Docker**: Containerización de PostgreSQL
- **Lombok**: Reducción de boilerplate
- **Maven**: Gestión de dependencias

---

## 📋 Requisitos Previos

- ☕ Java 21 (JDK 21)
- 🐳 Docker y Docker Compose (para PostgreSQL)
- 📦 Maven 3.8+

---

## ⚙️ Configuración

### 1. Base de Datos PostgreSQL con Docker

Este proyecto utiliza **PostgreSQL en un contenedor Docker** para facilitar la configuración.

#### Opción A: Docker Compose (Recomendado)

Crea un archivo `docker-compose.yml` en la raíz del proyecto:

```yaml
version: '3.8'

services:
  postgres:
    image: postgres:14
    container_name: biblioteca-postgres
    environment:
      POSTGRES_DB: biblioteca_db
      POSTGRES_USER: postgres
      POSTGRES_PASSWORD: password
    ports:
      - "5432:5432"
    volumes:
      - postgres_data:/var/lib/postgresql/data
    restart: unless-stopped

volumes:
  postgres_data:
```

Luego ejecuta:

```bash
# Levantar PostgreSQL en Docker
docker-compose up -d

# Verificar que esté corriendo
docker ps

# Ver logs (opcional)
docker-compose logs -f postgres

# Detener PostgreSQL
docker-compose down

# Detener y eliminar datos
docker-compose down -v
```

#### Opción B: Docker Run (Sin Docker Compose)

```bash
# Levantar PostgreSQL
docker run -d \
  --name biblioteca-postgres \
  -e POSTGRES_DB=biblioteca_db \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=password \
  -p 5432:5432 \
  -v postgres_data:/var/lib/postgresql/data \
  postgres:14

# Detener
docker stop biblioteca-postgres

# Iniciar de nuevo
docker start biblioteca-postgres

# Eliminar contenedor
docker rm -f biblioteca-postgres
```

#### Opción C: PostgreSQL Local (Sin Docker)

Si prefieres instalar PostgreSQL localmente:

```bash
# Ubuntu/Debian
sudo apt install postgresql postgresql-contrib

# Mac (con Homebrew)
brew install postgresql@14

# Crear base de datos
sudo -u postgres createdb biblioteca_db
```

### 2. Archivo de Configuración ---- AJUSTAR CADA UNO EN SU COMPUTADORA

Edita `src/main/resources/application.yml`:

```yaml
server:
  port: 8081

spring:
  application:
    name: book-core
  
  datasource:
    url: jdbc:postgresql://localhost:5432/biblioteca_db
    username: tu_usuario
    password: tu_contraseña
    driver-class-name: org.postgresql.Driver
  
  jpa:
    hibernate:
      ddl-auto: update  # En producción usar: validate
    show-sql: true
    properties:
      hibernate:
        dialect: org.hibernate.dialect.PostgreSQLDialect
        format_sql: true

logging:
  level:
    com.maurspi.book_core: DEBUG
```

---

## 🚀 Instalación y Ejecución

### Opción 1: Usando Maven

```bash
# 1. Clonar el repositorio (si aplica)
git clone <url-del-repositorio>
cd book-core

# 2. Compilar el proyecto
mvn clean install

# 3. Ejecutar la aplicación
mvn spring-boot:run
```

### Opción 2: Usando IDE (IntelliJ IDEA / Eclipse)

1. Importar proyecto como "Maven Project"
2. Esperar a que descargue dependencias
3. Ejecutar la clase `BookCoreApplication.java`

### Opción 3: Usando JAR

```bash
# 1. Compilar
mvn clean package

# 2. Ejecutar el JAR
java -jar target/book-core-0.0.1-SNAPSHOT.jar
```

---

## 🌐 Endpoints API

Base URL: `http://localhost:8081/api/v1`

### Crear Libro
```http
POST /libros
Content-Type: application/json

{
  "isbn": "978-0-123-45678-9",
  "titulo": "El Principito",
  "autor": "Antoine de Saint-Exupéry",
  "editorial": "Salamandra",
  "categoria": "NOVELA"
}
```

### Carga Masiva (Batch)
```http
POST /libros/batch
Content-Type: application/json

[
  {
    "isbn": "978-0-123",
    "titulo": "El Principito",
    "autor": "Saint-Exupéry",
    "editorial": "Salamandra"
  },
  {
    "isbn": "978-0-456",
    "titulo": "1984",
    "autor": "George Orwell",
    "editorial": "Debolsillo"
  }
]
```

### Prestar Libro
```http
PUT /libros/{isbn}/prestar?amigo=Juan
```

### Devolver Libro
```http
PUT /libros/{isbn}/devolver
```

### Listar Todos los Libros
```http
GET /libros/listar
```

### Eliminar Todos los Libros
```http
DELETE /libros/todos
```

---

## 📊 Modelo de Datos

### LibroEntity

```java
@Entity
@Table(name = "libros")
public class LibroEntity {
    @EmbeddedId
    private LibroId id;              // ISBN
    
    private String titulo;
    private String autor;
    private String editorial;
    
    @Enumerated(EnumType.STRING)
    private Categoria categoria;
    
    @Convert(converter = EstadoLibroConverter.class)
    private EstadoLibro estado;      // DISPONIBLE / PRESTADO
    
    @Embedded
    private DatosPrestamo datosPrestamo;
}
```

### Estados del Libro (Patrón State)

- **DISPONIBLE**: El libro puede ser prestado
- **PRESTADO**: El libro no puede ser prestado hasta que sea devuelto

---

## 🎓 Conceptos Educativos

### Patrón Factory Method

El `LibroCreator` encapsula la lógica de creación:

```java
@Component
public class LibroCreator implements ILibroCreator {
    @Override
    public LibroEntity crearLibro(LibroRequest request) {
        return LibroEntity.builder()
            .id(new LibroId(request.getIsbn()))
            .titulo(request.getTitulo())
            .estado(new DisponibleState())  // Estado inicial
            .build();
    }
}
```

**Beneficio**: Si la lógica de creación cambia, solo modificamos esta clase.

### Patrón State

Los libros cambian su comportamiento según su estado:

```java
// Estado DISPONIBLE permite préstamos
public class DisponibleState implements EstadoLibro {
    public void prestar(LibroEntity libro, String amigo) {
        libro.setEstado(new PrestadoState());
        // ... lógica de préstamo
    }
}

// Estado PRESTADO rechaza préstamos
public class PrestadoState implements EstadoLibro {
    public void prestar(LibroEntity libro, String amigo) {
        throw new LibroErrors(LIBRO_YA_PRESTADO);
    }
}
```

**Beneficio**: Evita condicionales `if-else` gigantes y facilita agregar nuevos estados.

### Principios SOLID Aplicados

- **SRP**: Cada clase tiene una única responsabilidad
- **OCP**: Abierto a extensión (nuevos estados), cerrado a modificación
- **DIP**: Dependemos de abstracciones (`EstadoLibro`, `ILibroCreator`)

---

## 🧪 Testing

```bash
# Ejecutar tests
mvn test

# Ejecutar tests con coverage
mvn test jacoco:report
```

---

## 📁 Estructura del Proyecto

```
book-core/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/maurspi/book_core/
│   │   │       ├── api/
│   │   │       │   ├── contracts/      # Interfaces de API
│   │   │       │   ├── controllers/    # REST Controllers
│   │   │       │   ├── request/        # DTOs de entrada
│   │   │       │   └── response/       # DTOs de salida
│   │   │       ├── entities/           # Entidades JPA
│   │   │       ├── repositories/       # Repositorios Spring Data
│   │   │       ├── services/           # Lógica de negocio
│   │   │       ├── factory/            # Patrón Factory
│   │   │       ├── state/              # Patrón State
│   │   │       ├── mappers/            # Transformación de datos
│   │   │       ├── exceptions/         # Manejo de errores
│   │   │       ├── enums/              # Enumeraciones
│   │   │       └── BookCoreApplication.java
│   │   └── resources/
│   │       ├── application.yml
│   │       └── application-prod.yml
│   └── test/                           # Tests unitarios
├── pom.xml
└── README.md
```

---

## 🔒 Manejo de Errores

El Core usa un sistema centralizado de excepciones:

### Códigos de Error

| Código | Descripción |
|--------|-------------|
| `LIB-001` | Libro ya prestado |
| `LIB-002` | Libro no encontrado |
| `LIB-003` | Libro disponible (no puede devolverse) |
| `LIB-004` | Archivo vacío |
| `LIB-005` | Libro ya existente |
| `LIB-006` | Error de integridad en BD |
| `GEN-001` | Error genérico |

### Respuesta de Error

```json
{
  "codigo": "LIB-001",
  "mensaje": "El libro ya se encuentra prestado",
  "localDateTime": "2024-03-15T10:30:00"
}
```

---

## 🚀 Despliegue

### Con Docker Compose (Aplicación + PostgreSQL)

Archivo `docker-compose.yml` completo:

```yaml
version: '3.8'

services:
  # Base de datos PostgreSQL
  postgres:
    image: postgres:14
    container_name: biblioteca-postgres
    environment:
      POSTGRES_DB: biblioteca_db
      POSTGRES_USER: postgres
      POSTGRES_PASSWORD: password
    ports:
      - "5432:5432"
    volumes:
      - postgres_data:/var/lib/postgresql/data
    networks:
      - biblioteca-network
    healthcheck:
      test: ["CMD-SHELL", "pg_isready -U postgres"]
      interval: 10s
      timeout: 5s
      retries: 5

  # Aplicación Core
  book-core:
    build: .
    container_name: book-core-app
    ports:
      - "8081:8081"
    depends_on:
      postgres:
        condition: service_healthy
    environment:
      SPRING_DATASOURCE_URL: jdbc:postgresql://postgres:5432/biblioteca_db
      SPRING_DATASOURCE_USERNAME: postgres
      SPRING_DATASOURCE_PASSWORD: password
    networks:
      - biblioteca-network
    restart: unless-stopped

volumes:
  postgres_data:

networks:
  biblioteca-network:
    driver: bridge
```

### Dockerfile para el Core

Crea un archivo `Dockerfile` en la raíz del proyecto Core:

```dockerfile
FROM openjdk:21-jdk-slim

WORKDIR /app

# Copiar archivos de Maven
COPY target/book-core-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8081

# Variables de entorno por defecto
ENV SPRING_PROFILES_ACTIVE=prod

ENTRYPOINT ["java", "-jar", "app.jar"]
```

### Comandos Docker

```bash
# Compilar la aplicación
mvn clean package -DskipTests

# Levantar todo el stack (PostgreSQL + Core)
docker-compose up -d

# Ver logs
docker-compose logs -f book-core

# Detener todo
docker-compose down

# Reconstruir después de cambios en el código
mvn clean package -DskipTests
docker-compose up -d --build

# Limpiar todo (incluyendo datos)
docker-compose down -v
```

### Solo Contenedor del Core (PostgreSQL en host)

```bash
# Construir imagen
docker build -t book-core:latest .

# Ejecutar contenedor
docker run -p 8081:8081 \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://host.docker.internal:5432/biblioteca_db \
  -e SPRING_DATASOURCE_USERNAME=postgres \
  -e SPRING_DATASOURCE_PASSWORD=password \
  book-core:latest
```

**Nota:** `host.docker.internal` permite que el contenedor acceda a PostgreSQL en el host.

---

## 🤝 Integración con Backend

Este módulo está diseñado para ser consumido por un **Backend** que:
- Procesa archivos CSV
- Valida formatos de entrada
- Transforma datos antes de enviarlos al Core

Ver proyecto relacionado: `book-backend`

---

## 📝 Notas Adicionales

### Categorías Soportadas

- `NOVELA` - Novela y Narrativa
- `TECNOLOGIA` - Tecnología y Programación
- `HISTORIA` - Historia y Política
- `COMIC` - Cómics y Manga
- `FANTASY` - Fantasía
- `GOTICO` - Gótico
- `COCINA` - Gastronomía
- `AUTOAYUDA` - Desarrollo Personal
- `OTRO` - Otros

### Configuración de Producción

Para producción, cambiar `ddl-auto`:

```yaml
spring:
  jpa:
    hibernate:
      ddl-auto: validate  # No modifica la BD automáticamente
```

---

## 👨‍💻 Autor

Desarrollado como proyecto educativo para demostrar patrones de diseño y arquitectura limpia en Spring Boot.

---

## 📄 Licencia

Proyecto educativo - Libre para uso académico

---

## 🆘 Troubleshooting

### Error: "Could not create connection to database server"

**Causa**: PostgreSQL no está corriendo o las credenciales son incorrectas.

**Solución con Docker:**
```bash
# Verificar que el contenedor esté corriendo
docker ps | grep postgres

# Iniciar PostgreSQL si está detenido
docker start biblioteca-postgres

# Ver logs del contenedor
docker logs biblioteca-postgres

# Verificar conectividad desde el host
docker exec -it biblioteca-postgres psql -U postgres -d biblioteca_db
```

**Solución con PostgreSQL Local:**
```bash
# Verificar estado de PostgreSQL
sudo systemctl status postgresql

# Iniciar PostgreSQL
sudo systemctl start postgresql
```

### Error: "Port 8081 is already in use"

**Solución**: Cambia el puerto en `application.yml` o mata el proceso:

```bash
# Linux/Mac
lsof -ti:8081 | xargs kill -9

# Windows
netstat -ano | findstr :8081
taskkill /PID <PID> /F

# Si usas Docker, detén el contenedor
docker stop book-core-app
```

### Error: "Database 'biblioteca_db' does not exist"

**Solución con Docker:**
```bash
# Conectarse al contenedor de PostgreSQL
docker exec -it biblioteca-postgres psql -U postgres

# Crear la base de datos
CREATE DATABASE biblioteca_db;

# Salir
\q
```

### Error: "Docker: Cannot connect to the Docker daemon"

**Causa**: Docker no está corriendo.

**Solución:**
```bash
# Mac
# Abrir Docker Desktop

# Linux
sudo systemctl start docker

# Verificar estado
docker ps
```

### Error: "Container already exists"

**Solución:**
```bash
# Eliminar contenedor existente
docker rm -f biblioteca-postgres

# Volver a crear
docker-compose up -d
```

### Error: "Invalid ISBN format"

**Solución**: Asegúrate de que el ISBN tenga el formato correcto (puede contener guiones o no).

---

## 📚 Recursos Adicionales

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Design Patterns - GoF](https://refactoring.guru/design-patterns)
- [SOLID Principles](https://www.baeldung.com/solid-principles)

---

**¡Gracias por usar Book Core!** 📚✨