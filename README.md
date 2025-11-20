# 🏢 API de Gestión de Franquicias

API REST desarrollada en Spring Boot para la gestión completa de franquicias, sucursales y productos con persistencia en PostgreSQL (Neon).

## 📋 Tabla de Contenidos

- [Descripción](#-descripción)
- [Características](#-características)
- [Tecnologías](#️-tecnologías-utilizadas)
- [Requisitos Previos](#-requisitos-previos)
- [Instalación y Configuración](#-instalación-y-configuración)
- [Documentación de API](#-documentación-de-api)
- [Estructura del Proyecto](#-estructura-del-proyecto)
- [Manejo de Errores](#-manejo-de-errores)
- [Criterios de Aceptación](#-criterios-de-aceptación)
- [Guías Adicionales](#-guías-adicionales)

## 📖 Descripción

Esta API permite gestionar una estructura jerárquica completa de:

- **Franquicias**: Entidades principales que contienen múltiples sucursales
- **Sucursales**: Pertenecen a una franquicia y contienen múltiples productos
- **Productos**: Pertenecen a una sucursal y tienen un stock asociado

La API implementa validaciones, manejo centralizado de errores, y sigue las mejores prácticas de desarrollo Spring Boot.

## ✨ Características

- ✅ **RESTful API** con endpoints bien estructurados
- ✅ **Validaciones** de datos de entrada
- ✅ **Manejo centralizado de excepciones** con respuestas consistentes
- ✅ **DTOs** para separar la capa de presentación de la de dominio
- ✅ **Validación de integridad** entre franquicias, sucursales y productos
- ✅ **Prevención de duplicados** (nombres únicos de franquicias)
- ✅ **Base de datos en la nube** (PostgreSQL en Neon) - No requiere instalación local
- ✅ **Código limpio** siguiendo principios SOLID
- ✅ **Transacciones** para garantizar consistencia de datos

## 🛠️ Tecnologías Utilizadas

- **Spring Boot 3.2.0** - Framework principal
- **Java 17** - Lenguaje de programación
- **PostgreSQL** - Base de datos (hosteada en Neon)
- **Spring Data JPA** - Persistencia de datos
- **Hibernate** - ORM
- **Maven** - Gestión de dependencias
- **Lombok** - Reducción de código boilerplate
- **Spring Validation** - Validación de datos

## 📦 Requisitos Previos

### Software Necesario

1. **Java 17** o superior
   ```bash
   java -version
   ```

2. **Maven 3.6+**
   ```bash
   mvn -version
   ```

3. **Cuenta en Neon** (PostgreSQL en la nube)
   - Crear cuenta gratuita en: https://neon.tech
   - **No necesitas instalar PostgreSQL localmente**
   - Ver instrucciones detalladas en: [`INSTRUCCIONES_NEON.md`](INSTRUCCIONES_NEON.md)

## 🚀 Instalación y Configuración

### Paso 1: Clonar el Repositorio

```bash
git clone <https://github.com/MateoPedroza/franquicias-api.git>
cd franquicias-api
```

### Paso 2: Configurar Base de Datos en Neon

1. **Crea una cuenta en Neon** (si no la tienes):
   - Ve a https://neon.tech y crea una cuenta gratuita

2. **Crea un nuevo proyecto en Neon:**
   - Crea un proyecto con el nombre que prefieras
   - Copia la cadena JDBC de conexión

3. **Configura las variables de entorno:**

   **En Windows (PowerShell):**
   ```powershell
   # Extrae los componentes de la cadena JDBC de Neon
   $env:DATABASE_URL="jdbc:postgresql://tu-host-neon:5432/tu-database?sslmode=require&channelBinding=require"
   $env:DATABASE_USERNAME="tu-usuario-neon"
   $env:DATABASE_PASSWORD="tu-password-neon"
   ```

   **En Linux/Mac:**
   ```bash
   export DATABASE_URL="jdbc:postgresql://tu-host-neon:5432/tu-database?sslmode=require&channelBinding=require"
   export DATABASE_USERNAME="tu-usuario-neon"
   export DATABASE_PASSWORD="tu-password-neon"
   ```

   📖 **Para instrucciones detalladas paso a paso, consulta:** [`INSTRUCCIONES_NEON.md`](INSTRUCCIONES_NEON.md)

### Paso 3: Compilar el Proyecto

```bash
mvn clean install
```

### Paso 4: Ejecutar la Aplicación

```bash
mvn spring-boot:run
```

La aplicación estará disponible en: **`http://localhost:8080`**

## 📚 Documentación de API

### Base URL

```
http://localhost:8080/api
```

### Endpoints Disponibles

#### Franquicias

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| `POST` | `/franquicias` | Crear una nueva franquicia |
| `GET` | `/franquicias` | Obtener todas las franquicias |
| `GET` | `/franquicias/{id}` | Obtener una franquicia por ID |
| `PUT` | `/franquicias/{id}/nombre` | Actualizar nombre de franquicia |

#### Sucursales

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| `POST` | `/franquicias/{franquiciaId}/sucursales` | Agregar sucursal a una franquicia |
| `GET` | `/franquicias/{franquiciaId}/sucursales` | Obtener todas las sucursales de una franquicia |
| `GET` | `/franquicias/{franquiciaId}/sucursales/{id}` | Obtener una sucursal por ID |
| `PUT` | `/franquicias/{franquiciaId}/sucursales/{id}/nombre` | Actualizar nombre de sucursal |

#### Productos

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| `POST` | `/franquicias/{franquiciaId}/sucursales/{sucursalId}/productos` | Agregar producto a una sucursal |
| `GET` | `/franquicias/{franquiciaId}/sucursales/{sucursalId}/productos` | Obtener todos los productos de una sucursal |
| `GET` | `/franquicias/{franquiciaId}/sucursales/{sucursalId}/productos/{id}` | Obtener un producto por ID |
| `PUT` | `/franquicias/{franquiciaId}/sucursales/{sucursalId}/productos/{id}/stock` | Modificar stock de un producto |
| `PUT` | `/franquicias/{franquiciaId}/sucursales/{sucursalId}/productos/{id}/nombre` | Actualizar nombre de producto |
| `DELETE` | `/franquicias/{franquiciaId}/sucursales/{sucursalId}/productos/{id}` | Eliminar un producto |

#### Reportes

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| `GET` | `/franquicias/{franquiciaId}/reportes/productos-max-stock` | Obtener productos con máximo stock por sucursal |

### Ejemplos de Uso

Para ver ejemplos detallados de uso de cada endpoint, consulta: [`GUIA_PRUEBAS_ENDPOINTS.md`](GUIA_PRUEBAS_ENDPOINTS.md)

## 📁 Estructura del Proyecto

```
franquicias-api/
├── src/
│   ├── main/
│   │   ├── java/com/franquicias/
│   │   │   ├── controller/          # Controladores REST
│   │   │   │   ├── FranquiciaController.java
│   │   │   │   ├── SucursalController.java
│   │   │   │   ├── ProductoController.java
│   │   │   │   └── ReporteController.java
│   │   │   ├── service/            # Lógica de negocio
│   │   │   │   ├── FranquiciaService.java
│   │   │   │   ├── SucursalService.java
│   │   │   │   └── ProductoService.java
│   │   │   ├── repository/         # Repositorios JPA
│   │   │   │   ├── FranquiciaRepository.java
│   │   │   │   ├── SucursalRepository.java
│   │   │   │   └── ProductoRepository.java
│   │   │   ├── model/              # Entidades JPA
│   │   │   │   ├── Franquicia.java
│   │   │   │   ├── Sucursal.java
│   │   │   │   └── Producto.java
│   │   │   ├── dto/                # Objetos de transferencia de datos
│   │   │   │   ├── SucursalResponseDTO.java
│   │   │   │   ├── ProductoResponseDTO.java
│   │   │   │   └── ProductoMaxStockDTO.java
│   │   │   ├── exception/          # Manejo de excepciones
│   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   ├── ResourceNotFoundException.java
│   │   │   │   └── DuplicateResourceException.java
│   │   │   └── FranquiciasApiApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
├── README.md
├── INSTRUCCIONES_NEON.md
├── INSTRUCCIONES_EJECUCION.md
└── GUIA_PRUEBAS_ENDPOINTS.md
```

## 🔧 Manejo de Errores

La API implementa un manejo centralizado de excepciones que proporciona respuestas consistentes:

### Códigos de Estado HTTP

- `200 OK` - Operación exitosa
- `201 Created` - Recurso creado exitosamente
- `204 No Content` - Recurso eliminado exitosamente
- `400 Bad Request` - Error de validación o solicitud inválida
- `404 Not Found` - Recurso no encontrado
- `409 Conflict` - Conflicto (ej: nombre duplicado)
- `500 Internal Server Error` - Error interno del servidor

### Formato de Respuesta de Error

```json
{
  "status": 404,
  "message": "Franquicia no encontrada con id: 1",
  "timestamp": "2024-01-15T10:30:00"
}
```

### Errores de Validación

```json
{
  "status": 400,
  "message": "Error de validación",
  "errors": {
    "nombre": "El nombre de la franquicia es obligatorio",
    "stock": "El stock no puede ser negativo"
  },
  "timestamp": "2024-01-15T10:30:00"
}
```

## 🗄️ Estructura de la Base de Datos

La aplicación utiliza JPA/Hibernate para crear automáticamente las tablas:

### Tabla: `franquicias`
- `id` (BIGINT, PRIMARY KEY, AUTO_INCREMENT)
- `nombre` (VARCHAR, NOT NULL, UNIQUE)

### Tabla: `sucursales`
- `id` (BIGINT, PRIMARY KEY, AUTO_INCREMENT)
- `nombre` (VARCHAR, NOT NULL)
- `franquicia_id` (BIGINT, FOREIGN KEY → franquicias.id)

### Tabla: `productos`
- `id` (BIGINT, PRIMARY KEY, AUTO_INCREMENT)
- `nombre` (VARCHAR, NOT NULL)
- `stock` (INTEGER, NOT NULL)
- `sucursal_id` (BIGINT, FOREIGN KEY → sucursales.id)

## ✅ Criterios de Aceptación Cumplidos

- ✅ Proyecto desarrollado en Spring Boot 3.2.0
- ✅ Endpoint para agregar franquicia
- ✅ Endpoint para agregar sucursal a franquicia
- ✅ Endpoint para agregar producto a sucursal
- ✅ Endpoint para eliminar producto de sucursal
- ✅ Endpoint para modificar stock de producto
- ✅ Endpoint para obtener productos con máximo stock por sucursal
- ✅ Sistema de persistencia PostgreSQL (Neon - en la nube)
- ✅ Endpoint para actualizar nombre de franquicia (Plus)
- ✅ Endpoint para actualizar nombre de sucursal (Plus)
- ✅ Endpoint para actualizar nombre de producto (Plus)
- ✅ Validaciones de datos
- ✅ Manejo de errores profesional
- ✅ Código limpio y bien estructurado

## 📖 Guías Adicionales

- **[INSTRUCCIONES_NEON.md](INSTRUCCIONES_NEON.md)** - Guía completa para configurar y conectar con Neon PostgreSQL
- **[INSTRUCCIONES_EJECUCION.md](INSTRUCCIONES_EJECUCION.md)** - Instrucciones detalladas paso a paso para ejecutar el proyecto
- **[GUIA_PRUEBAS_ENDPOINTS.md](GUIA_PRUEBAS_ENDPOINTS.md)** - Guía completa con ejemplos para probar todos los endpoints



## 🐛 Solución de Problemas

### Error de Conexión a PostgreSQL (Neon)

- Verifica las credenciales en las variables de entorno o `application.properties`
- Asegúrate de incluir `?sslmode=require&channelBinding=require` en la URL de conexión
- Verifica que tu proyecto en Neon esté activo
- Consulta [`INSTRUCCIONES_NEON.md`](INSTRUCCIONES_NEON.md) para más detalles

### Error de Puerto en Uso

Si el puerto 8080 está ocupado, cambia el puerto en `application.properties`:

```properties
server.port=8081
```

### Error: "Driver claims to not accept jdbcUrl"

Este error ocurre cuando intentas usar la cadena JDBC completa de Neon con usuario y contraseña incluidos. Debes separar los componentes. Consulta [`INSTRUCCIONES_NEON.md`](INSTRUCCIONES_NEON.md) para la solución.

## 📝 Notas Importantes

- **No necesitas instalar PostgreSQL localmente** - La base de datos está en la nube (Neon)
- Las tablas se crean automáticamente al iniciar la aplicación (`spring.jpa.hibernate.ddl-auto=update`)
- Las credenciales se pueden configurar mediante variables de entorno o directamente en `application.properties`
- La API valida que los IDs de franquicia y sucursal coincidan en los endpoints anidados
- Los nombres de franquicias deben ser únicos

## 👤 Autor

**Mateo Pedroza Bedoya**

Desarrollado como prueba técnica para Backend Developer

---