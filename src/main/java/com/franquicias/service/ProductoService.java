package com.franquicias.service;

import com.franquicias.dto.ProductoMaxStockDTO;
import com.franquicias.exception.ResourceNotFoundException;
import com.franquicias.model.Producto;
import com.franquicias.model.Sucursal;
import com.franquicias.repository.ProductoRepository;
import com.franquicias.repository.SucursalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Servicio que contiene la lógica de negocio para la gestión de Productos.
 * 
 * Este servicio maneja todas las operaciones relacionadas con productos,
 * que siempre están asociados a una sucursal y, por ende, a una franquicia.
 * Valida la integridad referencial en todas las operaciones para garantizar
 * que los productos pertenezcan a la sucursal y franquicia correctas.
 * Todas las operaciones están marcadas como transaccionales.
 * 
 * @author Mateo Pedroza Bedoya
 * @version 1.0
 */
@Service
@Transactional
public class ProductoService {
    
    @Autowired
    private ProductoRepository productoRepository;
    
    @Autowired
    private SucursalRepository sucursalRepository;
    
    /**
     * Crea un nuevo producto asociado a una sucursal.
     * 
     * Valida que la sucursal exista y pertenezca a la franquicia especificada
     * antes de crear el producto. Establece la relación bidireccional.
     * 
     * @param sucursalId ID de la sucursal a la que pertenecerá el producto
     * @param franquiciaId ID de la franquicia a la que debe pertenecer la sucursal
     * @param producto Objeto Producto con los datos a persistir (nombre y stock)
     * @return El producto creado y persistido
     * @throws ResourceNotFoundException si la sucursal no existe
     * @throws IllegalArgumentException si la sucursal no pertenece a la franquicia especificada
     */
    public Producto crearProducto(Long sucursalId, Long franquiciaId, Producto producto) {
        // Buscar la sucursal o lanzar excepción si no existe
        Sucursal sucursal = sucursalRepository.findById(sucursalId)
                .orElseThrow(() -> new ResourceNotFoundException("Sucursal no encontrada con id: " + sucursalId));
        
        // Validar que la sucursal pertenezca a la franquicia especificada
        if (!sucursal.getFranquicia().getId().equals(franquiciaId)) {
            throw new IllegalArgumentException("La sucursal con id " + sucursalId + " no pertenece a la franquicia con id " + franquiciaId);
        }
        
        // Establecer la relación bidireccional usando el método helper de la entidad
        sucursal.agregarProducto(producto);
        
        // Persistir el producto (la relación se guarda automáticamente)
        return productoRepository.save(producto);
    }
    
    /**
     * Obtiene todos los productos de una sucursal específica.
     * 
     * Valida que la sucursal pertenezca a la franquicia especificada.
     * 
     * @param sucursalId ID de la sucursal
     * @param franquiciaId ID de la franquicia a la que debe pertenecer la sucursal
     * @return Lista de productos pertenecientes a la sucursal
     * @throws IllegalArgumentException si la sucursal no pertenece a la franquicia especificada
     */
    public List<Producto> obtenerProductosPorSucursal(Long sucursalId, Long franquiciaId) {
        // Obtener todos los productos de la sucursal
        List<Producto> productos = productoRepository.findBySucursalId(sucursalId);
        
        // Validar que la sucursal pertenezca a la franquicia especificada
        // Usamos el primer producto para verificar la relación (si hay productos)
        if (!productos.isEmpty()) {
            Producto primerProducto = productos.get(0);
            if (primerProducto.getSucursal() != null && 
                primerProducto.getSucursal().getFranquicia() != null &&
                !primerProducto.getSucursal().getFranquicia().getId().equals(franquiciaId)) {
                throw new IllegalArgumentException("La sucursal con id " + sucursalId + " no pertenece a la franquicia con id " + franquiciaId);
            }
        }
        
        return productos;
    }
    
    /**
     * Busca un producto por su ID y valida que pertenezca a la sucursal y franquicia especificadas.
     * 
     * @param id ID del producto
     * @param sucursalId ID de la sucursal a la que debe pertenecer
     * @param franquiciaId ID de la franquicia a la que debe pertenecer
     * @return Optional con el producto si existe y pertenece a la sucursal/franquicia, vacío en caso contrario
     * @throws IllegalArgumentException si el producto existe pero no pertenece a la franquicia especificada
     */
    public Optional<Producto> obtenerProductoPorId(Long id, Long sucursalId, Long franquiciaId) {
        // Buscar el producto por ID y sucursal
        Optional<Producto> producto = productoRepository.findByIdAndSucursalId(id, sucursalId);
        
        // Si el producto existe, validar que pertenezca a la franquicia correcta
        if (producto.isPresent()) {
            Producto p = producto.get();
            if (!p.getSucursal().getFranquicia().getId().equals(franquiciaId)) {
                throw new IllegalArgumentException("El producto no pertenece a la franquicia especificada");
            }
        }
        return producto;
    }
    
    /**
     * Actualiza el stock de un producto existente.
     * 
     * Valida que el producto exista, pertenezca a la sucursal y franquicia especificadas.
     * 
     * @param id ID del producto a actualizar
     * @param sucursalId ID de la sucursal a la que debe pertenecer
     * @param franquiciaId ID de la franquicia a la que debe pertenecer
     * @param nuevoStock Nuevo valor de stock para el producto
     * @return El producto actualizado
     * @throws ResourceNotFoundException si el producto no existe
     * @throws IllegalArgumentException si el producto no pertenece a la sucursal/franquicia especificadas
     */
    public Producto actualizarStockProducto(Long id, Long sucursalId, Long franquiciaId, Integer nuevoStock) {
        // Buscar el producto o lanzar excepción si no existe
        Producto producto = productoRepository.findByIdAndSucursalId(id, sucursalId)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id: " + id + " en la sucursal: " + sucursalId));
        
        // Validar que el producto pertenezca a la franquicia especificada
        if (!producto.getSucursal().getFranquicia().getId().equals(franquiciaId)) {
            throw new IllegalArgumentException("El producto no pertenece a la franquicia especificada");
        }
        
        // Actualizar el stock y persistir
        producto.setStock(nuevoStock);
        return productoRepository.save(producto);
    }
    
    /**
     * Actualiza el nombre de un producto existente.
     * 
     * Valida que el producto exista, pertenezca a la sucursal y franquicia especificadas.
     * 
     * @param id ID del producto a actualizar
     * @param sucursalId ID de la sucursal a la que debe pertenecer
     * @param franquiciaId ID de la franquicia a la que debe pertenecer
     * @param nuevoNombre Nuevo nombre para el producto
     * @return El producto actualizado
     * @throws ResourceNotFoundException si el producto no existe
     * @throws IllegalArgumentException si el producto no pertenece a la sucursal/franquicia especificadas
     */
    public Producto actualizarNombreProducto(Long id, Long sucursalId, Long franquiciaId, String nuevoNombre) {
        // Buscar el producto o lanzar excepción si no existe
        Producto producto = productoRepository.findByIdAndSucursalId(id, sucursalId)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id: " + id + " en la sucursal: " + sucursalId));
        
        // Validar que el producto pertenezca a la franquicia especificada
        if (!producto.getSucursal().getFranquicia().getId().equals(franquiciaId)) {
            throw new IllegalArgumentException("El producto no pertenece a la franquicia especificada");
        }
        
        // Actualizar el nombre y persistir
        producto.setNombre(nuevoNombre);
        return productoRepository.save(producto);
    }
    
    /**
     * Elimina un producto del sistema.
     * 
     * Valida que el producto exista, pertenezca a la sucursal y franquicia especificadas.
     * 
     * @param id ID del producto a eliminar
     * @param sucursalId ID de la sucursal a la que debe pertenecer
     * @param franquiciaId ID de la franquicia a la que debe pertenecer
     * @throws ResourceNotFoundException si el producto no existe
     * @throws IllegalArgumentException si el producto no pertenece a la sucursal/franquicia especificadas
     */
    public void eliminarProducto(Long id, Long sucursalId, Long franquiciaId) {
        // Buscar el producto o lanzar excepción si no existe
        Producto producto = productoRepository.findByIdAndSucursalId(id, sucursalId)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id: " + id + " en la sucursal: " + sucursalId));
        
        // Validar que el producto pertenezca a la franquicia especificada
        if (!producto.getSucursal().getFranquicia().getId().equals(franquiciaId)) {
            throw new IllegalArgumentException("El producto no pertenece a la franquicia especificada");
        }
        
        // Eliminar el producto
        productoRepository.delete(producto);
    }
    
    /**
     * Genera un reporte de productos con máximo stock por sucursal para una franquicia.
     * 
     * Para cada sucursal de la franquicia, identifica el producto (o productos) que tiene
     * el mayor stock. Si hay empate, se incluyen todos los productos con el máximo stock.
     * 
     * La consulta se realiza mediante una query personalizada en el repositorio que
     * utiliza una subconsulta para encontrar el máximo stock por sucursal.
     * 
     * @param franquiciaId ID de la franquicia para la cual se genera el reporte
     * @return Lista de DTOs con la información de productos con máximo stock por sucursal
     */
    public List<ProductoMaxStockDTO> obtenerProductosConMaxStockPorSucursal(Long franquiciaId) {
        // Obtener productos con máximo stock usando query personalizada del repositorio
        List<Producto> productos = productoRepository.findProductosConMaxStockPorSucursal(franquiciaId);
        
        // Convertir las entidades Producto a DTOs ProductoMaxStockDTO
        return productos.stream()
                .map(p -> new ProductoMaxStockDTO(
                        p.getId(),                    // ID del producto
                        p.getNombre(),                // Nombre del producto
                        p.getStock(),                 // Stock del producto
                        p.getSucursal().getId(),      // ID de la sucursal
                        p.getSucursal().getNombre()   // Nombre de la sucursal
                ))
                .collect(Collectors.toList());
    }
}

