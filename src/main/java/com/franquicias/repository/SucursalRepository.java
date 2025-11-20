package com.franquicias.repository;

import com.franquicias.model.Sucursal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad Sucursal.
 * 
 * Extiende JpaRepository proporcionando métodos CRUD estándar y permite
 * definir métodos de consulta personalizados para buscar sucursales
 * relacionadas con franquicias.
 * 
 * @author Mateo Pedroza Bedoya
 * @version 1.0
 */
@Repository
public interface SucursalRepository extends JpaRepository<Sucursal, Long> {
    
    /**
     * Busca todas las sucursales que pertenecen a una franquicia específica.
     * 
     * Método generado automáticamente por Spring Data JPA.
     * Equivale a: SELECT * FROM sucursales WHERE franquicia_id = ?
     * 
     * @param franquiciaId ID de la franquicia
     * @return Lista de sucursales pertenecientes a la franquicia
     */
    List<Sucursal> findByFranquiciaId(Long franquiciaId);
    
    /**
     * Busca una sucursal por su ID y valida que pertenezca a una franquicia específica.
     * 
     * Este método es útil para validar la integridad referencial en los endpoints
     * anidados. Equivale a: SELECT * FROM sucursales WHERE id = ? AND franquicia_id = ?
     * 
     * @param id ID de la sucursal
     * @param franquiciaId ID de la franquicia a la que debe pertenecer
     * @return Optional con la sucursal si existe y pertenece a la franquicia, vacío en caso contrario
     */
    Optional<Sucursal> findByIdAndFranquiciaId(Long id, Long franquiciaId);
}

