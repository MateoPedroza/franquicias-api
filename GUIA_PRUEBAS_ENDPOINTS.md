# Guía de Pruebas de Endpoints - Paso a Paso

Esta guía te ayudará a probar todos los endpoints de la API de forma ordenada.

## 📋 Prerequisitos

- ✅ La aplicación debe estar corriendo en `http://localhost:8080`
- ✅ Puedes usar  **Postman**

## 🧪 Flujo Completo de Pruebas

Sigue estos pasos en orden para probar todos los endpoints.


## 1️⃣ CREAR UNA FRANQUICIA

**Endpoint:** `POST /api/franquicias`

**Con Postman**
- Método: `POST`
- URL: `http://localhost:8080/api/franquicias`
- Headers: `Content-Type: application/json`
- Body (JSON):
```json
{
  "nombre": "McDonald's"
}
```

**✅ Respuesta esperada (éxito):**
```json
{
  "id": 1,
  "nombre": "McDonald's",
  "sucursales": []
}
```

**📝 IMPORTANTE:** Guarda el `id` de la franquicia (en este caso `1`) para los siguientes pasos.

---

## 2️⃣ AGREGAR UNA SUCURSAL

**Endpoint:** `POST /api/franquicias/{franquiciaId}/sucursales`

**Reemplaza `{franquiciaId}` con el ID que obtuviste en el paso anterior (ejemplo: `1`)**

**Con Postman**
- Método: `POST`
- URL: `http://localhost:8080/api/franquicias/1/sucursales`
- Headers: `Content-Type: application/json`
- Body (JSON):
```json
{
  "nombre": "Sucursal Centro"
}
```

**✅ Respuesta esperada:**
```json
{
  "id": 1,
  "nombre": "Sucursal Centro",
  "franquicia": {
    "id": 1,
    "nombre": "McDonald's"
  },
  "productos": []
}
```

**📝 IMPORTANTE:** Guarda el `id` de la sucursal (en este caso `1`).

---

## 3️⃣ AGREGAR UN PRODUCTO

**Endpoint:** `POST /api/franquicias/{franquiciaId}/sucursales/{sucursalId}/productos`

**Reemplaza:**
- `{franquiciaId}` con el ID de la franquicia (ejemplo: `1`)
- `{sucursalId}` con el ID de la sucursal (ejemplo: `1`)

**Con Postman**
- Método: `POST`
- URL: `http://localhost:8080/api/franquicias/1/sucursales/1/productos`
- Headers: `Content-Type: application/json`
- Body (JSON):
```json
{
  "nombre": "Hamburguesa",
  "stock": 50
}
```

**✅ Respuesta esperada:**
```json
{
  "id": 1,
  "nombre": "Hamburguesa",
  "stock": 50,
  "sucursal": {
    "id": 1,
    "nombre": "Sucursal Centro"
  }
}
```

**📝 IMPORTANTE:** Guarda el `id` del producto (en este caso `1`).

---

## 4️⃣ MODIFICAR EL STOCK DE UN PRODUCTO

**Endpoint:** `PUT /api/franquicias/{franquiciaId}/sucursales/{sucursalId}/productos/{productoId}/stock`

**Con Postman**
- Método: `PUT`
- URL: `http://localhost:8080/api/franquicias/1/sucursales/1/productos/1/stock`
- Headers: `Content-Type: application/json`
- Body (JSON):
```json
{
  "stock": 75
}
```

**✅ Respuesta esperada:**
```json
{
  "id": 1,
  "nombre": "Hamburguesa",
  "stock": 75,
  "sucursal": {
    "id": 1,
    "nombre": "Sucursal Centro"
  }
}
```

**✅ Verificación:** El stock cambió de `50` a `75`.

---

## 5️⃣ ELIMINAR UN PRODUCTO

**Endpoint:** `DELETE /api/franquicias/{franquiciaId}/sucursales/{sucursalId}/productos/{productoId}`

**Primero, crea otro producto para poder eliminarlo:**

**Ahora elimínalo (usa el ID del producto que acabas de crear, probablemente `2`):**

**Con Postman**
- Método: `DELETE`
- URL: `http://localhost:8080/api/franquicias/1/sucursales/1/productos/2`
- No necesita Body

**✅ Respuesta esperada:**
- Status Code: `204 No Content` (éxito)
- O un cuerpo vacío

**✅ Verificación:** Si intentas obtener el producto eliminado, debería retornar `404 Not Found`.

---

## 6️⃣ REPORTE DE PRODUCTOS CON MÁXIMO STOCK

**Endpoint:** `GET /api/franquicias/{franquiciaId}/reportes/productos-max-stock`

**Para probar este endpoint correctamente, necesitas:**
1. Al menos 2 sucursales
2. Varios productos en cada sucursal con diferentes stocks

**Paso 6.1: Obtener el reporte**

**Con Postman**
- Método: `GET`
- URL: `http://localhost:8080/api/franquicias/1/reportes/productos-max-stock`

**✅ Respuesta esperada:**
```json
[
  {
    "productoId": 3,
    "nombreProducto": "Refresco",
    "stock": 100,
    "sucursalId": 1,
    "nombreSucursal": "Sucursal Centro"
  },
  {
    "productoId": 5,
    "nombreProducto": "Hamburguesa Especial",
    "stock": 80,
    "sucursalId": 2,
    "nombreSucursal": "Sucursal Norte"
  }
]
```

**✅ Verificación:** El reporte muestra el producto con mayor stock de cada sucursal.

---

## 7️⃣ ENDPOINTS "PLUS" - ACTUALIZAR NOMBRES

### 7.1 Actualizar Nombre de Franquicia

**Endpoint:** `PUT /api/franquicias/{franquiciaId}/nombre`


**Con Postman**
- Método: `PUT`
- URL: `http://localhost:8080/api/franquicias/1/nombre`
- Headers: `Content-Type: application/json`
- Body (JSON):
```json
{
  "nombre": "McDonald's Actualizado"
}
```

**✅ Respuesta esperada:**
```json
{
  "id": 1,
  "nombre": "McDonald's Actualizado",
  "sucursales": [...]
}
```

---

### 7.2 Actualizar Nombre de Sucursal

**Endpoint:** `PUT /api/franquicias/{franquiciaId}/sucursales/{sucursalId}/nombre`

**Con Postman**
- Método: `PUT`
- URL: `http://localhost:8080/api/franquicias/1/sucursales/1/nombre`
- Headers: `Content-Type: application/json`
- Body (JSON):
```json
{
  "nombre": "Sucursal Centro Actualizada"
}
```

**✅ Respuesta esperada:**
```json
{
  "id": 1,
  "nombre": "Sucursal Centro Actualizada",
  "franquicia": {...},
  "productos": [...]
}
```

### 7.3 Actualizar Nombre de Producto

**Endpoint:** `PUT /api/franquicias/{franquiciaId}/sucursales/{sucursalId}/productos/{productoId}/nombre`

**Con Postman**
- Método: `PUT`
- URL: `http://localhost:8080/api/franquicias/1/sucursales/1/productos/1/nombre`
- Headers: `Content-Type: application/json`
- Body (JSON):
```json
{
  "nombre": "Hamburguesa Especial"
}
```

**✅ Respuesta esperada:**
```json
{
  "id": 1,
  "nombre": "Hamburguesa Especial",
  "stock": 75,
  "sucursal": {...}
}


## 📊 Checklist de Verificación

Marca cada ítem cuando lo pruebes:

- [ ] ✅ Puedes crear una franquicia
- [ ] ✅ Puedes agregar una sucursal
- [ ] ✅ Puedes agregar un producto
- [ ] ✅ Puedes modificar el stock de un producto
- [ ] ✅ Puedes eliminar un producto
- [ ] ✅ El reporte de productos con máximo stock funciona
- [ ] ✅ Puedes actualizar el nombre de una franquicia (Plus)
- [ ] ✅ Puedes actualizar el nombre de una sucursal (Plus)
- [ ] ✅ Puedes actualizar el nombre de un producto (Plus)

## Flujo Completo de Prueba

Para probar el flujo completo, ejecuta estos comandos en orden:

1. Crear franquicia o las que deseen 
2. Crear sucursal 1
3. Crear sucursal 2
4. Agregar productos a sucursal 1 (con diferentes stocks)
5. Agregar productos a sucursal 2 (con diferentes stocks)
6. Consultar el reporte de productos con máximo stock
7. Probar endpoints para actualizar los nombres


## Usando Postman 

1. Importa estos endpoints en Postman
2. Asegúrate de que la aplicación esté corriendo en `http://localhost:8080`
3. Ejecuta los requests en el orden sugerido


## 💡 Tips

1. **Guarda los IDs:** Anota los IDs que obtienes de cada creación para usarlos en los siguientes pasos
2. **Prueba en orden:** Sigue el flujo 1→2→3 para que todo funcione correctamente
3. **Verifica las respuestas:** Cada respuesta debe tener un status code 200 o 201 (éxito)
4. **Usa Postman, este fue el que utilice para las pruebas** 

