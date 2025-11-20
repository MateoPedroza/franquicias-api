package com.franquicias.controller;

import com.franquicias.dto.ProductoResponseDTO;
import com.franquicias.model.Producto;
import com.franquicias.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Controlador REST para gestionar las operaciones relacionadas con Productos.
 * 
 * Este controlador maneja todas las operaciones CRUD sobre productos, que siempre
 * están asociados a una sucursal y, por ende, a una franquicia. Valida la integridad
 * referencial en todas las operaciones y utiliza DTOs para las respuestas.
 * 
 * @author Mateo Pedroza Bedoya
 * @version 1.0
 */
@RestController
@RequestMapping("/api/franquicias/{franquiciaId}/sucursales/{sucursalId}/productos")
public class ProductoController {
    
    @Autowired
    private ProductoService productoService;
    
    /**
     * Crea un nuevo producto asociado a una sucursal específica.
     * 
     * Valida que la sucursal exista y pertenezca a la franquicia especificada.
     * 
     * @param franquiciaId ID de la franquicia
     * @param sucursalId ID de la sucursal a la que pertenecerá el producto
     * @param producto Objeto Producto con los datos a crear (debe contener nombre y stock)
     * @return ResponseEntity con el DTO del producto creado y código HTTP 201 (CREATED)
     * @throws ResourceNotFoundException si la sucursal no existe
     * @throws IllegalArgumentException si la sucursal no pertenece a la franquicia
     */
    @PostMapping
    public ResponseEntity<ProductoResponseDTO> crearProducto(
            @PathVariable Long franquiciaId,
            @PathVariable Long sucursalId,
            @Valid @RequestBody Producto producto) {
        // Crear el producto y asociarlo a la sucursal (valida integridad referencial)
        Producto nuevoProducto = productoService.crearProducto(sucursalId, franquiciaId, producto);
        
        // Convertir a DTO y retornar
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ProductoResponseDTO.fromEntity(nuevoProducto));
    }
    
    /**
     * Obtiene todos los productos de una sucursal específica.
     * 
     * Valida que la sucursal pertenezca a la franquicia especificada.
     * 
     * @param franquiciaId ID de la franquicia
     * @param sucursalId ID de la sucursal de la cual se quieren obtener los productos
     * @return ResponseEntity con la lista de DTOs de productos y código HTTP 200 (OK)
     * @throws IllegalArgumentException si la sucursal no pertenece a la franquicia
     */
    @GetMapping
    public ResponseEntity<List<ProductoResponseDTO>> obtenerProductosPorSucursal(
            @PathVariable Long franquiciaId,
            @PathVariable Long sucursalId) {
        // Obtener productos y convertirlos a DTOs
        List<ProductoResponseDTO> productos = productoService.obtenerProductosPorSucursal(sucursalId, franquiciaId)
                .stream()
                .map(ProductoResponseDTO::fromEntity)  // Convertir cada entidad a DTO
                .collect(Collectors.toList());
        return ResponseEntity.ok(productos);
    }
    
    /**
     * Obtiene un producto específico por su ID dentro de una sucursal.
     * 
     * Valida que el producto pertenezca a la sucursal y franquicia especificadas.
     * 
     * @param franquiciaId ID de la franquicia
     * @param sucursalId ID de la sucursal
     * @param id ID del producto a buscar
     * @return ResponseEntity con el DTO del producto (200 OK) o 404 (NOT FOUND) si no existe
     * @throws IllegalArgumentException si el producto no pertenece a la sucursal/franquicia
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponseDTO> obtenerProductoPorId(
            @PathVariable Long franquiciaId,
            @PathVariable Long sucursalId,
            @PathVariable Long id) {
        return productoService.obtenerProductoPorId(id, sucursalId, franquiciaId)
                .map(producto -> ResponseEntity.ok(ProductoResponseDTO.fromEntity(producto)))
                .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * Actualiza el stock de un producto existente.
     * 
     * Valida que el producto exista, pertenezca a la sucursal/franquicia y que el stock sea válido.
     * 
     * @param franquiciaId ID de la franquicia
     * @param sucursalId ID de la sucursal
     * @param id ID del producto a actualizar
     * @param request Mapa con el nuevo stock en la clave "stock"
     * @return ResponseEntity con el DTO del producto actualizado y código HTTP 200 (OK)
     * @throws IllegalArgumentException si el stock es nulo o negativo
     * @throws ResourceNotFoundException si el producto no existe
     */
    @PutMapping("/{id}/stock")
    public ResponseEntity<ProductoResponseDTO> actualizarStockProducto(
            @PathVariable Long franquiciaId,
            @PathVariable Long sucursalId,
            @PathVariable Long id,
            @RequestBody Map<String, Integer> request) {
        // Extraer y validar el nuevo stock
        Integer nuevoStock = request.get("stock");
        if (nuevoStock == null || nuevoStock < 0) {
            throw new IllegalArgumentException("El stock es obligatorio y no puede ser negativo");
        }
        
        // Actualizar el stock del producto
        Producto producto = productoService.actualizarStockProducto(id, sucursalId, franquiciaId, nuevoStock);
        
        // Convertir a DTO y retornar
        return ResponseEntity.ok(ProductoResponseDTO.fromEntity(producto));
    }
    
    /**
     * Actualiza el nombre de un producto existente.
     * 
     * Valida que el producto exista y pertenezca a la sucursal/franquicia especificadas.
     * 
     * @param franquiciaId ID de la franquicia
     * @param sucursalId ID de la sucursal
     * @param id ID del producto a actualizar
     * @param request Mapa con el nuevo nombre en la clave "nombre"
     * @return ResponseEntity con el DTO del producto actualizado y código HTTP 200 (OK)
     * @throws IllegalArgumentException si el nombre es nulo o vacío
     * @throws ResourceNotFoundException si el producto no existe
     */
    @PutMapping("/{id}/nombre")
    public ResponseEntity<ProductoResponseDTO> actualizarNombreProducto(
            @PathVariable Long franquiciaId,
            @PathVariable Long sucursalId,
            @PathVariable Long id,
            @RequestBody Map<String, String> request) {
        // Extraer y validar el nuevo nombre
        String nuevoNombre = request.get("nombre");
        if (nuevoNombre == null || nuevoNombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        
        // Actualizar el nombre del producto
        Producto producto = productoService.actualizarNombreProducto(id, sucursalId, franquiciaId, nuevoNombre);
        
        // Convertir a DTO y retornar
        return ResponseEntity.ok(ProductoResponseDTO.fromEntity(producto));
    }
    
    /**
     * Elimina un producto del sistema.
     * 
     * Valida que el producto exista y pertenezca a la sucursal/franquicia especificadas.
     * 
     * @param franquiciaId ID de la franquicia
     * @param sucursalId ID de la sucursal
     * @param id ID del producto a eliminar
     * @return ResponseEntity vacío con código HTTP 204 (NO CONTENT) si se eliminó correctamente
     * @throws ResourceNotFoundException si el producto no existe
     * @throws IllegalArgumentException si el producto no pertenece a la sucursal/franquicia
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(
            @PathVariable Long franquiciaId,
            @PathVariable Long sucursalId,
            @PathVariable Long id) {
        // Eliminar el producto (valida existencia e integridad referencial)
        productoService.eliminarProducto(id, sucursalId, franquiciaId);
        
        // Retornar 204 No Content (éxito sin cuerpo de respuesta)
        return ResponseEntity.noContent().build();
    }
}

