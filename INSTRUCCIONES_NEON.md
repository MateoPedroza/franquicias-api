# 🔗 Instrucciones para Conectar con Neon PostgreSQL

Este documento te guiará paso a paso para conectar tu proyecto de Franquicias API con Neon, un proveedor gratuito de PostgreSQL en la nube.

## 📋 Requisitos Previos

- Cuenta creada en Neon (https://neon.tech)
- Java 17+ instalado
- Maven 3.6+ instalado

## 🚀 Paso 1: Crear Base de Datos en Neon

### 1.1. Acceder a Neon

1. Ve a https://neon.tech
2. Inicia sesión con tu cuenta

### 1.2. Crear un Nuevo Proyecto

1. En el dashboard de Neon, haz clic en **"New Project"** o **"Create Project"**
2. Completa los siguientes campos:
   - **Project Name**: `franquicias-api` (o el nombre que prefieras)
   - **Database Name**: `franquicias_db` (o el nombre que prefieras)
   - **Region**: Selecciona la región más cercana a ti
3. Haz clic en **"Create Project"**

### 1.3. Obtener las Credenciales de Conexión

Una vez creado el proyecto, Neon te mostrará un diálogo de conexión:

1. **En el diálogo "Connect to your database":**
   - Selecciona **"Java"** en el dropdown de lenguajes
   - Asegúrate de que **"Connection pooling"** esté activado (recomendado)
   - Neon generará automáticamente una **cadena de conexión JDBC completa**

2. **La cadena de conexión JDBC que Neon proporciona se ve así:**
   ```
   jdbc:postgresql://ep-xxx-xxx-pooler.region.aws.neon.tech/database?user=usuario&password=contraseña&sslmode=require&channelBinding=require
   ```

3. **Tienes dos opciones para usar esta cadena:**
   - **Opción 1 (Más fácil)**: Usar la cadena completa directamente
   - **Opción 2**: Extraer los componentes individuales (host, usuario, contraseña, etc.)

**⚠️ IMPORTANTE**: HikariCP (el pool de conexiones de Spring Boot) NO acepta usuario y contraseña como parámetros en la URL. Debes extraerlos y configurarlos por separado.

## 🔧 Paso 2: Copiar la Cadena de Conexión de Neon

1. **En el diálogo "Connect to your database" de Neon:**
   - Asegúrate de que esté seleccionado **"Java"** en el dropdown
   - Verifica que **"Connection pooling"** esté activado (toggle verde)
   - Verás una cadena JDBC completa en el área de texto grande

2. **Haz clic en el botón "Copy snippet"** (icono de portapapeles) para copiar la cadena completa

3. **La cadena se verá algo así:**
   ```
   jdbc:postgresql://ep-xxx-xxx-pooler.region.aws.neon.tech/database?user=usuario&password=contraseña&sslmode=require&channelBinding=require
   ```

## 🔧 Paso 3: Configurar la Conexión

### ⚠️ IMPORTANTE: Extraer Componentes de la Cadena JDBC

**HikariCP (pool de conexiones de Spring Boot) NO acepta usuario y contraseña como parámetros en la URL.** Debes extraerlos y configurarlos por separado.

### Opción A: Usar Variables de Entorno (Recomendado)

#### En Windows (PowerShell):

1. **Copia la cadena JDBC completa** del diálogo de Neon (haz clic en "Copy snippet")
2. **Extrae los componentes:**
   - De la cadena: `jdbc:postgresql://host/database?user=usuario&password=contraseña&sslmode=require&channelBinding=require`
   - Extrae la URL sin user y password: `jdbc:postgresql://host/database?sslmode=require&channelBinding=require`
   - Extrae el usuario: `usuario`
   - Extrae la contraseña: `contraseña`

3. **Establece las variables de entorno:**

```powershell
# URL sin usuario y contraseña (solo parámetros SSL)
$env:DATABASE_URL="jdbc:postgresql://ep-snowy-hall-ahea3uho-pooler.c-3.us-east-1.aws.neon.tech/neondb?sslmode=require&channelBinding=require"

# Usuario y contraseña por separado
$env:DATABASE_USERNAME="neondb_owner"
$env:DATABASE_PASSWORD="npg_hzBLCiuwSt48"
```

**Ejemplo completo con tu cadena de Neon:**
```powershell
# Si tu cadena es:
# jdbc:postgresql://ep-snowy-hall-ahea3uho-pooler.c-3.us-east-1.aws.neon.tech/neondb?user=neondb_owner&password=npg_hzBLCiuwSt48&sslmode=require&channelBinding=require

# Configúrala así:
$env:DATABASE_URL="jdbc:postgresql://ep-snowy-hall-ahea3uho-pooler.c-3.us-east-1.aws.neon.tech/neondb?sslmode=require&channelBinding=require"
$env:DATABASE_USERNAME="neondb_owner"
$env:DATABASE_PASSWORD="npg_hzBLCiuwSt48"
```

#### En Windows (CMD):

```cmd
set DATABASE_URL=jdbc:postgresql://ep-xxx-xxx-pooler.region.aws.neon.tech/database?sslmode=require&channelBinding=require
set DATABASE_USERNAME=usuario
set DATABASE_PASSWORD=contraseña
```

#### En Linux/Mac:

```bash
export DATABASE_URL="jdbc:postgresql://ep-xxx-xxx-pooler.region.aws.neon.tech/database?sslmode=require&channelBinding=require"
export DATABASE_USERNAME="usuario"
export DATABASE_PASSWORD="contraseña"
```

### Opción C: Guía para Extraer Componentes de la Cadena JDBC

**Ejemplo de cadena de Neon:**
```
jdbc:postgresql://ep-snowy-hall-ahea3uho-pooler.c-3.us-east-1.aws.neon.tech/neondb?user=neondb_owner&password=npg_hzBLCiuwSt48&sslmode=require&channelBinding=require
```

**Cómo extraer los componentes:**

1. **URL (sin user y password):**
   - Toma la parte antes de `?user=`
   - Agrega los parámetros SSL: `?sslmode=require&channelBinding=require`
   - Resultado: `jdbc:postgresql://ep-snowy-hall-ahea3uho-pooler.c-3.us-east-1.aws.neon.tech/neondb?sslmode=require&channelBinding=require`

2. **Usuario:**
   - Busca `user=` y toma el valor hasta el siguiente `&`
   - Resultado: `neondb_owner`

3. **Contraseña:**
   - Busca `password=` y toma el valor hasta el siguiente `&` o el final
   - Resultado: `npg_hzBLCiuwSt48`

**Configuración final:**

```powershell
# En Windows PowerShell
$env:DATABASE_URL="jdbc:postgresql://ep-snowy-hall-ahea3uho-pooler.c-3.us-east-1.aws.neon.tech/neondb?sslmode=require&channelBinding=require"
$env:DATABASE_USERNAME="neondb_owner"
$env:DATABASE_PASSWORD="npg_hzBLCiuwSt48"
```

**Nota**: Estas variables solo duran mientras la terminal esté abierta. Para hacerlas permanentes, consulta la documentación de tu sistema operativo.

## 📝 Paso 4: Ejemplo de Configuración Completa

### Ejemplo Real con la Cadena JDBC de Neon

Supongamos que Neon te proporciona esta cadena JDBC (similar a la que ves en el diálogo):

```
jdbc:postgresql://ep-snowy-hall-ahea3uho-pooler.c-3.us-east-1.aws.neon.tech/neondb?user=neondb_owner&password=npg_hzBLCiuwSt48&sslmode=require&channelBinding=require
```

### Configuración Correcta (Componentes Separados - REQUERIDO):

**⚠️ IMPORTANTE**: HikariCP requiere componentes separados. NO uses la cadena completa con user y password en la URL.

**En Windows PowerShell:**
```powershell
# URL sin user y password
$env:DATABASE_URL="jdbc:postgresql://ep-snowy-hall-ahea3uho-pooler.c-3.us-east-1.aws.neon.tech/neondb?sslmode=require&channelBinding=require"

# Usuario y contraseña por separado
$env:DATABASE_USERNAME="neondb_owner"
$env:DATABASE_PASSWORD="npg_hzBLCiuwSt48"
```

**💡 Tip**: Siempre separa usuario y contraseña de la URL para evitar errores con HikariCP.

## 🏃 Paso 5: Ejecutar la Aplicación

1. **Compilar el proyecto:**
   ```bash
   mvn clean install
   ```

2. **Ejecutar la aplicación:**
   ```bash
   mvn spring-boot:run
   ```

3. **Verificar la conexión:**
   - Si todo está correcto, verás en los logs que la aplicación se conectó exitosamente
   - Las tablas se crearán automáticamente gracias a `spring.jpa.hibernate.ddl-auto=update`
   - La aplicación estará disponible en `http://localhost:8080`

## ✅ Paso 6: Verificar que Funciona

### 6.1. Verificar desde los Logs de la Aplicación

Cuando ejecutes `mvn spring-boot:run`, busca en la consola estos mensajes que indican conexión exitosa:

**✅ Señales de que está funcionando:**
```
HikariPool-1 - Starting...
HikariPool-1 - Start completed.
Hibernate: create table franquicias ...
Hibernate: create table sucursales ...
Hibernate: create table productos ...
```

**❌ Si ves errores como estos, hay un problema:**
```
Connection refused
Authentication failed
SSL connection required
```

### 6.2. Verificar en el Dashboard de Neon

1. **Accede a tu proyecto en Neon:**
   - Ve a https://console.neon.tech
   - Selecciona tu proyecto

2. **Verificar conexiones activas:**
   - En el dashboard, busca la sección **"Connection activity"** o **"Active connections"**
   - Si tu aplicación está corriendo, deberías ver al menos 1 conexión activa
   - El estado debería mostrar **"Active"** o **"Connected"**

3. **Verificar que las tablas se crearon:**
   - En el dashboard de Neon, busca la opción **"SQL Editor"** o **"Query"**
   - Ejecuta esta consulta para ver las tablas (copia y pega exactamente):
     ```sql
     SELECT table_name 
     FROM information_schema.tables 
     WHERE table_schema = 'public';
     ```
   
   **⚠️ IMPORTANTE**: Asegúrate de escribir exactamente `information_schema` (no "information_sch" ni "información_sch")
   
   **Alternativa más simple** - Si prefieres, puedes usar esta consulta:
     ```sql
     SELECT * FROM pg_tables WHERE schemaname = 'public';
     ```
   
   - Deberías ver estas tablas:
     - `franquicias`
     - `sucursales`
     - `productos`

4. **Verificar datos en Neon:**
   - En el **SQL Editor** de Neon, ejecuta:
     ```sql
     SELECT * FROM franquicias;
     SELECT * FROM sucursales;
     SELECT * FROM productos;
     ```
   - Si has creado datos desde la API, deberías verlos aquí

### 6.3. Verificar desde la API

1. **Probar un endpoint:**
   ```bash
   curl http://localhost:8080/api/franquicias
   ```
   
   Deberías recibir una respuesta JSON (probablemente un array vacío `[]` si no hay datos).

2. **Crear una franquicia de prueba:**
   ```bash
   curl -X POST http://localhost:8080/api/franquicias \
     -H "Content-Type: application/json" \
     -d "{\"nombre\": \"Franquicia de Prueba\"}"
   ```

3. **Verificar que se guardó en Neon:**
   - Vuelve al **SQL Editor** de Neon
   - Ejecuta: `SELECT * FROM franquicias;`
   - Deberías ver la franquicia que acabas de crear

### 6.4. Checklist de Verificación Completa

Marca estos puntos para confirmar que todo funciona:

- [ ] La aplicación inicia sin errores de conexión
- [ ] Los logs muestran "HikariPool-1 - Start completed"
- [ ] Las tablas aparecen en el SQL Editor de Neon
- [ ] Puedes hacer GET a `/api/franquicias` y recibes respuesta
- [ ] Puedes crear una franquicia con POST
- [ ] La franquicia creada aparece en Neon cuando consultas la tabla
- [ ] El dashboard de Neon muestra conexiones activas cuando la app está corriendo

## 🐛 Solución de Problemas

### Error: "Connection refused" o "Connection timeout"

**Posibles causas:**
1. El host o puerto son incorrectos
2. Tu IP no está permitida en Neon (algunos proveedores requieren whitelist)
3. Problemas de firewall

**Solución:**
- Verifica que la URL de conexión sea correcta
- En Neon, verifica si hay configuraciones de firewall o IP whitelist
- Asegúrate de incluir `?sslmode=require` en la URL

### Error: "Authentication failed"

**Posibles causas:**
1. Usuario o contraseña incorrectos
2. El usuario no tiene permisos

**Solución:**
- Verifica las credenciales en el dashboard de Neon
- Asegúrate de copiar correctamente el usuario y contraseña (sin espacios adicionales)

### Error: "Database does not exist"

**Posibles causas:**
1. El nombre de la base de datos es incorrecto
2. La base de datos no se creó correctamente

**Solución:**
- Verifica el nombre de la base de datos en el dashboard de Neon
- Asegúrate de que la base de datos existe en tu proyecto de Neon

### Error: "SSL connection required"

**Solución:**
- Asegúrate de incluir `?sslmode=require` al final de la URL de conexión
- Ejemplo: `jdbc:postgresql://host:port/database?sslmode=require`

### Error: "Driver claims to not accept jdbcUrl" o "HikariCP error"

**Causa:**
- HikariCP no acepta usuario y contraseña como parámetros en la URL JDBC
- Estás usando la cadena completa de Neon con `?user=...&password=...` en la URL

**Solución:**
1. **Extrae los componentes de la cadena JDBC:**
   - Cadena de Neon: `jdbc:postgresql://host/db?user=usuario&password=pass&sslmode=require&channelBinding=require`
   - URL correcta: `jdbc:postgresql://host/db?sslmode=require&channelBinding=require`
   - Usuario: `usuario`
   - Contraseña: `pass`

2. **Configura por separado:**
   ```powershell
   $env:DATABASE_URL="jdbc:postgresql://host/db?sslmode=require&channelBinding=require"
   $env:DATABASE_USERNAME="usuario"
   $env:DATABASE_PASSWORD="pass"
   ```

3. **O en application.properties:**
   ```properties
   spring.datasource.url=jdbc:postgresql://host/db?sslmode=require&channelBinding=require
   spring.datasource.username=usuario
   spring.datasource.password=pass
   ```

## 📚 Recursos Adicionales

- **Documentación de Neon**: https://neon.tech/docs
- **Guía de conexión JDBC con PostgreSQL**: https://jdbc.postgresql.org/documentation/head/connect.html
- **Spring Boot Data Source Configuration**: https://docs.spring.io/spring-boot/docs/current/reference/html/data.html#data.sql.datasource


## 📝 Notas Finales

- La aplicación creará automáticamente las tablas al iniciar por primera vez
- Los datos persistirán en la nube, no necesitas instalar PostgreSQL localmente
- Puedes acceder a tu base de datos desde el dashboard de Neon para ver los datos


---


