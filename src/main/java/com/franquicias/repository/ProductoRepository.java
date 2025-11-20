package com.franquicias.repository;

import com.franquicias.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad Producto.
 * 
 * Extiende JpaRepository proporcionando métodos CRUD estándar y permite
 * definir métodos de consulta personalizados, incluyendo una consulta JPQL
 * compleja para el reporte de productos con máximo stock.
 * 
 * @author Mateo Pedroza Bedoya
 * @version 1.0
 */
@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    
    /**
     * Busca todos los productos que pertenecen a una sucursal específica.
     * 
     * Método generado automáticamente por Spring Data JPA.
     * Equivale a: SELECT * FROM productos WHERE sucursal_id = ?
     * 
     * @param sucursalId ID de la sucursal
     * @return Lista de productos pertenecientes a la sucursal
     */
    List<Producto> findBySucursalId(Long sucursalId);
    
    /**
     * Busca un producto por su ID y valida que pertenezca a una sucursal específica.
     * 
     * Este método es útil para validar la integridad referencial en los endpoints
     * anidados. Equivale a: SELECT * FROM productos WHERE id = ? AND sucursal_id = ?
     * 
     * @param id ID del producto
     * @param sucursalId ID de la sucursal a la que debe pertenecer
     * @return Optional con el producto si existe y pertenece a la sucursal, vacío en caso contrario
     */
    Optional<Producto> findByIdAndSucursalId(Long id, Long sucursalId);
    
    /**
     * Consulta personalizada para obtener productos con máximo stock por sucursal.
     * 
     * Para cada sucursal de una franquicia, encuentra el producto (o productos)
     * que tiene el mayor stock. Si hay empate, se incluyen todos los productos
     * con el máximo stock.
     * 
     * La consulta utiliza una subconsulta para calcular el máximo stock por sucursal
     * y luego filtra los productos que tienen ese stock máximo.
     * 
     * @param franquiciaId ID de la franquicia para la cual se genera el reporte
     * @return Lista de productos con máximo stock por sucursal
     */
    @Query("SELECT p FROM Producto p " +
           "WHERE p.sucursal.franquicia.id = :franquiciaId " +
           "AND p.stock = (SELECT MAX(p2.stock) FROM Producto p2 WHERE p2.sucursal.id = p.sucursal.id)")
    List<Producto> findProductosConMaxStockPorSucursal(@Param("franquiciaId") Long franquiciaId);
}

