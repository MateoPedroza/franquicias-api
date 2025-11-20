# Instrucciones Detalladas de Ejecución

## 📋 Pasos para Ejecutar la Aplicación

### Paso 1: Verificar Requisitos

1. **Java 17+**
   ```bash
   java -version
   ```
   Debe mostrar versión 17 o superior.

2. **Maven 3.6+**
   ```bash
   mvn -version
   ```
   Debe mostrar versión 3.6 o superior.

3. **Cuenta en Neon (PostgreSQL en la nube)**
   - Crear cuenta gratuita en: https://neon.tech
   - **No necesitas instalar PostgreSQL localmente**
   - Ver instrucciones detalladas en: `INSTRUCCIONES_NEON.md`

### Paso 2: Configurar Base de Datos en Neon

1. **Crea una cuenta en Neon** (si no la tienes):
   - Ve a https://neon.tech y crea una cuenta gratuita

2. **Crea un nuevo proyecto en Neon:**
   - Crea un proyecto con el nombre que prefieras
   - Anota las credenciales de conexión

3. **Configura las variables de entorno:**
   
   **En Windows (PowerShell):**
   ```powershell
   $env:DATABASE_URL="jdbc:postgresql://tu-host-neon:5432/tu-database?sslmode=require"
   $env:DATABASE_USERNAME="tu-usuario-neon"
   $env:DATABASE_PASSWORD="tu-password-neon"
   ```
   
   **En Linux/Mac:**
   ```bash
   export DATABASE_URL="jdbc:postgresql://tu-host-neon:5432/tu-database?sslmode=require"
   export DATABASE_USERNAME="tu-usuario-neon"
   export DATABASE_PASSWORD="tu-password-neon"
   ```
   
   **O edita directamente** `src/main/resources/application.properties` con tus credenciales.

   📖 **Para instrucciones detalladas paso a paso, consulta:** `INSTRUCCIONES_NEON.md`

### Paso 3: Compilar el Proyecto

Desde el directorio `franquicias-api`:

```bash
mvn clean install
```

Si hay errores:
- Verifica que Java 17 esté instalado
- Verifica que Maven esté configurado correctamente

### Paso 4: Ejecutar la Aplicación

**Opción 1: Usando Maven**
```bash
mvn spring-boot:run
```

### Paso 5: Verificar que la Aplicación Está Corriendo

Abre tu navegador o usa curl:

```bash
curl http://localhost:8080/api/franquicias
```

Deberías recibir una respuesta JSON (probablemente un array vacío `[]` si no hay datos).


## 🐛 Solución de Problemas Comunes

### Error: "Cannot connect to database"

**Solución:**
1. Verifica las credenciales en las variables de entorno o `application.properties`
2. Asegúrate de incluir `?sslmode=require` en la URL de conexión
3. Verifica que tu proyecto en Neon esté activo
4. Consulta `INSTRUCCIONES_NEON.md` para más detalles sobre la configuración

### Error: "Port 8080 already in use"

**Solución:**
1. Cambia el puerto en `application.properties`:
   ```properties
   server.port=8081
   ```
2. O detén el proceso que está usando el puerto 8080

### Error: "Java version mismatch"

**Solución:**
1. Verifica que tengas Java 17 instalado
2. Configura `JAVA_HOME` apuntando a Java 17
3. Verifica con `java -version`

### Error al compilar: "pom.xml has errors"

**Solución:**
1. Verifica que la línea 18 del `pom.xml` tenga `<name>` y no `<n>`
2. Verifica que todas las etiquetas XML estén cerradas correctamente
3. Intenta limpiar y recompilar:
   ```bash
   mvn clean
   mvn install
   ```

## 📝 Notas Adicionales

- La aplicación crea automáticamente las tablas en la base de datos
- Los logs de SQL se muestran en la consola (configurado en `application.properties`)
- Puedes usar Postman, Insomnia o cualquier cliente REST para probar los endpoints
- Consulta `GUIA_PRUEBAS_ENDPOINTS.md` para más ejemplos de uso

## ✅ Checklist de Verificación

Antes de presentar la prueba, verifica:

- [ ] La aplicación compila sin errores
- [ ] La aplicación inicia correctamente
- [ ] Puedes crear una franquicia
- [ ] Puedes agregar una sucursal
- [ ] Puedes agregar un producto
- [ ] Puedes modificar el stock de un producto
- [ ] Puedes eliminar un producto
- [ ] El reporte de productos con máximo stock funciona
- [ ] Los endpoints "plus" (actualizar nombres) funcionan