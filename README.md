# 📚 Book Core - Módulo de Lógica de Negocio

[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)
[![Educational](https://img.shields.io/badge/Purpose-Educational-blue.svg)](LICENSE)
[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://openjdk.java.net/projects/jdk/21/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-green.svg)](https://spring.io/projects/spring-boot)

> **📚 Versión Educativa**: Este repositorio contiene código con fines académicos y de aprendizaje.
> Ver [LICENSE](LICENSE) para más detalles sobre el uso educativo.

## 📖 Descripción

**Book Core** es el módulo central de la aplicación de gestión de biblioteca. Contiene toda la lógica de negocio, persistencia de datos y administración de estados de los libros.

Este módulo implementa múltiples patrones de diseño (Factory Method, Builder, Singleton, State, Adapter) siguiendo principios SOLID y arquitectura limpia.

**💡 Nota Importante**: Este proyecto utiliza **PostgreSQL en Docker** para facilitar la configuración del entorno de desarrollo. No requiere instalación local de PostgreSQL.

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

### 2. Archivo de Configuración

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
# 1. Clonar el repositorio
git clone https://github.com/maurspi/book-core.git
cd book-core

# 2. Compilar el proyecto
mvn clean install

# 3. Ejecutar la aplicación
mvn spring-boot:run
```

### Opción 2: Usando Visual Studio Code (Recomendado)

#### Paso 1: Instalar Extensiones Necesarias

En VS Code, instala las siguientes extensiones:

1. **Extension Pack for Java** (Microsoft)
   - Incluye: Language Support, Debugger, Test Runner, Maven, Project Manager
   - ID: `vscjava.vscode-java-pack`

2. **Spring Boot Extension Pack** (VMware)
   - Incluye: Spring Boot Tools, Spring Initializr, Spring Boot Dashboard
   - ID: `vmware.vscode-boot-dev-pack`

3. **Docker** (Microsoft) - Opcional pero recomendado
   - ID: `ms-azuretools.vscode-docker`

**Instalación rápida:**
```bash
# Desde la terminal de VS Code (Ctrl + `)
code --install-extension vscjava.vscode-java-pack
code --install-extension vmware.vscode-boot-dev-pack
code --install-extension ms-azuretools.vscode-docker
```

O busca "Extension Pack for Java" en la pestaña de extensiones (Ctrl + Shift + X).

#### Paso 2: Abrir el Proyecto

```bash
# Opción A: Desde la terminal
cd /ruta/a/book-core
code .

# Opción B: Desde VS Code
# File → Open Folder → Seleccionar carpeta book-core
```

#### Paso 3: Configurar Java 21

VS Code detectará automáticamente el proyecto Maven. Asegúrate de tener Java 21:

```bash
# Verificar versión de Java
java -version
# Debe mostrar: openjdk version "21.x.x"
```

Si no tienes Java 21:
- **Windows**: Descargar de [Adoptium](https://adoptium.net/)
- **Mac**: `brew install openjdk@21`
- **Linux**: `sudo apt install openjdk-21-jdk`

En VS Code, presiona `Ctrl + Shift + P` y busca:
```
Java: Configure Java Runtime
```
Selecciona Java 21 como versión del proyecto.

#### Paso 4: Configurar PostgreSQL con Docker

##### Opción A: Usando Docker Compose desde VS Code

1. Crea `docker-compose.yml` en la raíz del proyecto (si no existe)
2. Click derecho en el archivo → **Compose Up**
3. O desde terminal integrada (Ctrl + `):

```bash
docker-compose up -d
```

##### Opción B: Usando la Extensión Docker

1. Abrir panel Docker (ícono de ballena en barra lateral)
2. Click en **Containers** → Click derecho → **Run**
3. O ejecutar desde terminal:

```bash
docker run -d \
  --name biblioteca-postgres \
  -e POSTGRES_DB=biblioteca_db \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=password \
  -p 5432:5432 \
  postgres:14
```

#### Paso 5: Configurar `application.yml`

Abre `src/main/resources/application.yml` y ajusta:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/biblioteca_db
    username: postgres
    password: password
```

#### Paso 6: Ejecutar la Aplicación

##### Opción A: Usando Spring Boot Dashboard

1. Abrir **Spring Boot Dashboard** (ícono de Spring en barra lateral)
2. Verás `book-core` listado
3. Click en el botón **▶️ (Play)** o **🐛 (Debug)**

##### Opción B: Desde el Código

1. Abrir `src/main/java/com/maurspi/book_core/BookCoreApplication.java`
2. Verás botones `Run | Debug` arriba del método `main`
3. Click en **Run** o **Debug**

##### Opción C: Desde la Terminal Integrada

```bash
# Terminal integrada (Ctrl + `)
mvn spring-boot:run
```

#### Paso 7: Verificar que Funciona

Deberías ver en la consola:

```
Started BookCoreApplication in X.XXX seconds
```

Abre el navegador en: `http://localhost:8081/api/v1/libros/listar`

#### 🎯 Atajos Útiles en VS Code

| Atajo | Acción |
|-------|--------|
| `Ctrl + Shift + P` | Paleta de comandos |
| ``Ctrl + ` `` | Terminal integrada |
| `F5` | Iniciar debug |
| `Shift + F5` | Detener debug |
| `Ctrl + Shift + D` | Panel de debug |
| `Ctrl + Shift + E` | Explorador de archivos |
| `Ctrl + P` | Búsqueda rápida de archivos |

#### 🐛 Debugging en VS Code

1. Pon un **breakpoint** (click en el margen izquierdo del código)
2. Click en **Debug** arriba del método `main`
3. Usa los controles de debug:
   - **Continue** (F5): Continuar ejecución
   - **Step Over** (F10): Siguiente línea
   - **Step Into** (F11): Entrar en método
   - **Step Out** (Shift + F11): Salir de método

#### 📝 Tareas Comunes

##### Limpiar y Compilar

```bash
# En terminal integrada
mvn clean install
```

##### Ejecutar Tests

```bash
mvn test
```

O usa la vista de **Testing** (ícono de matraz en barra lateral).

##### Ver Logs de Docker

```bash
# Ver logs de PostgreSQL
docker logs -f biblioteca-postgres

# O desde la extensión Docker:
# Click derecho en contenedor → View Logs
```

#### 🔧 Configuración Recomendada de VS Code

Crea `.vscode/settings.json` en la raíz del proyecto:

```json
{
  "java.configuration.updateBuildConfiguration": "automatic",
  "java.compile.nullAnalysis.mode": "automatic",
  "spring-boot.ls.problem.application-properties.PROP_UNKNOWN_PROPERTY": "WARNING",
  "files.exclude": {
    "**/.git": true,
    "**/.DS_Store": true,
    "**/target": true
  },
  "java.saveActions.organizeImports": true,
  "editor.formatOnSave": true,
  "[java]": {
    "editor.defaultFormatter": "redhat.java"
  }
}
```

Crea `.vscode/launch.json` para configuración de debug:

```json
{
  "version": "0.2.0",
  "configurations": [
    {
      "type": "java",
      "name": "Spring Boot-BookCoreApplication",
      "request": "launch",
      "cwd": "${workspaceFolder}",
      "mainClass": "com.maurspi.book_core.BookCoreApplication",
      "projectName": "book-core",
      "args": "",
      "envFile": "${workspaceFolder}/.env"
    }
  ]
}
```

#### 🆘 Troubleshooting en VS Code

##### Error: "Java runtime could not be located"

**Solución:**
```
Ctrl + Shift + P → Java: Configure Java Runtime
```
Selecciona Java 21 instalado.

##### Error: "Cannot resolve dependencies"

**Solución:**
```
Ctrl + Shift + P → Java: Clean Java Language Server Workspace
```
Luego reinicia VS Code.

##### Error: "Port 8081 already in use"

**Solución:**
```bash
# Ver qué proceso usa el puerto
lsof -i :8081  # Mac/Linux
netstat -ano | findstr :8081  # Windows

# Matar proceso (reemplaza PID)
kill -9 PID  # Mac/Linux
taskkill /PID PID /F  # Windows
```

##### PostgreSQL no conecta

**Solución:**
1. Abrir extensión Docker en VS Code
2. Verificar que contenedor `biblioteca-postgres` esté corriendo (verde)
3. Si está rojo, click derecho → Start
4. Ver logs: Click derecho → View Logs

---

### Opción 3: Usando IntelliJ IDEA / Eclipse

1. Importar proyecto como "Maven Project"
2. Esperar a que descargue dependencias
3. Ejecutar la clase `BookCoreApplication.java`

### Opción 4: Usando JAR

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

**Mauricio Spirilis**
- GitHub: [@maurspi](https://github.com/maurspi)
- Proyecto: Sistema de Gestión de Biblioteca con Patrones de Diseño

---

## 📄 Licencia

Este proyecto está bajo la **MIT License - Versión Educativa**.

**Propósito Educativo**: Este código fue desarrollado específicamente para:
- ✅ Aprendizaje de patrones de diseño (GoF)
- ✅ Estudio de arquitectura de microservicios
- ✅ Referencia en cursos de Spring Boot y Java
- ✅ Proyectos académicos y de investigación
- ✅ Portfolios de estudiantes y desarrolladores

Ver el archivo [LICENSE](LICENSE) para más detalles.

Copyright (c) 2024 Mauricio Spina

---

## 🙏 Reconocimientos

Este proyecto fue desarrollado como trabajo académico para demostrar la
implementación de patrones de diseño en arquitecturas de microservicios con
Spring Boot.

**Si utilizas este código en tus proyectos educativos, se agradece la atribución
mencionando al autor original.**

---

## ⚖️ Uso Educativo

Este código está disponible públicamente para que:
- Profesores lo utilicen como material de enseñanza
- Estudiantes lo estudien y aprendan de él
- Desarrolladores lo usen como referencia
- Sea base para proyectos académicos

**Ejemplos de uso permitido:**
- "Inspirado en el proyecto book-core de Mauricio Spina"
- "Basado en la arquitectura de [link al repo]"
- Incluirlo en presentaciones con atribución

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
