package com.franquicias.service;

import com.franquicias.exception.ResourceNotFoundException;
import com.franquicias.model.Franquicia;
import com.franquicias.model.Sucursal;
import com.franquicias.repository.FranquiciaRepository;
import com.franquicias.repository.SucursalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Servicio que contiene la lógica de negocio para la gestión de Sucursales.
 * 
 * Este servicio maneja todas las operaciones relacionadas con sucursales,
 * que siempre están asociadas a una franquicia. Valida la integridad referencial
 * entre franquicias y sucursales en todas las operaciones.
 * Todas las operaciones están marcadas como transaccionales.
 * 
 * @author Mateo Pedroza Bedoya
 * @version 1.0
 */
@Service
@Transactional
public class SucursalService {
    
    @Autowired
    private SucursalRepository sucursalRepository;
    
    @Autowired
    private FranquiciaRepository franquiciaRepository;
    
    /**
     * Crea una nueva sucursal asociada a una franquicia.
     * 
     * Valida que la franquicia exista antes de crear la sucursal y establece
     * la relación bidireccional entre franquicia y sucursal.
     * 
     * @param franquiciaId ID de la franquicia a la que pertenecerá la sucursal
     * @param sucursal Objeto Sucursal con los datos a persistir
     * @return La sucursal creada y persistida
     * @throws ResourceNotFoundException si la franquicia no existe
     */
    public Sucursal crearSucursal(Long franquiciaId, Sucursal sucursal) {
        // Buscar la franquicia o lanzar excepción si no existe
        Franquicia franquicia = franquiciaRepository.findById(franquiciaId)
                .orElseThrow(() -> new ResourceNotFoundException("Franquicia no encontrada con id: " + franquiciaId));
        
        // Establecer la relación bidireccional usando el método helper de la entidad
        franquicia.agregarSucursal(sucursal);
        
        // Persistir la sucursal (la relación se guarda automáticamente)
        return sucursalRepository.save(sucursal);
    }
    
    /**
     * Obtiene todas las sucursales de una franquicia específica.
     * 
     * @param franquiciaId ID de la franquicia
     * @return Lista de sucursales pertenecientes a la franquicia
     */
    public List<Sucursal> obtenerSucursalesPorFranquicia(Long franquiciaId) {
        return sucursalRepository.findByFranquiciaId(franquiciaId);
    }
    
    /**
     * Busca una sucursal por su ID y valida que pertenezca a la franquicia especificada.
     * 
     * @param id ID de la sucursal
     * @param franquiciaId ID de la franquicia a la que debe pertenecer
     * @return Optional con la sucursal si existe y pertenece a la franquicia, vacío en caso contrario
     */
    public Optional<Sucursal> obtenerSucursalPorId(Long id, Long franquiciaId) {
        // El repositorio valida automáticamente que la sucursal pertenezca a la franquicia
        return sucursalRepository.findByIdAndFranquiciaId(id, franquiciaId);
    }
    
    /**
     * Actualiza el nombre de una sucursal existente.
     * 
     * Valida que la sucursal exista y pertenezca a la franquicia especificada.
     * 
     * @param id ID de la sucursal a actualizar
     * @param franquiciaId ID de la franquicia a la que debe pertenecer
     * @param nuevoNombre Nuevo nombre para la sucursal
     * @return La sucursal actualizada
     * @throws ResourceNotFoundException si la sucursal no existe o no pertenece a la franquicia
     */
    public Sucursal actualizarNombreSucursal(Long id, Long franquiciaId, String nuevoNombre) {
        // Buscar la sucursal validando que pertenezca a la franquicia
        Sucursal sucursal = sucursalRepository.findByIdAndFranquiciaId(id, franquiciaId)
                .orElseThrow(() -> new ResourceNotFoundException("Sucursal no encontrada con id: " + id + " en la franquicia: " + franquiciaId));
        
        // Actualizar el nombre y persistir
        sucursal.setNombre(nuevoNombre);
        return sucursalRepository.save(sucursal);
    }
    
    /**
     * Elimina una sucursal del sistema.
     * 
     * Valida que la sucursal exista y pertenezca a la franquicia especificada.
     * Nota: Esta operación puede fallar si la sucursal tiene productos asociados
     * debido a restricciones de integridad referencial (cascade delete configurado).
     * 
     * @param id ID de la sucursal a eliminar
     * @param franquiciaId ID de la franquicia a la que debe pertenecer
     * @throws ResourceNotFoundException si la sucursal no existe o no pertenece a la franquicia
     */
    public void eliminarSucursal(Long id, Long franquiciaId) {
        // Buscar la sucursal validando que pertenezca a la franquicia
        Sucursal sucursal = sucursalRepository.findByIdAndFranquiciaId(id, franquiciaId)
                .orElseThrow(() -> new ResourceNotFoundException("Sucursal no encontrada con id: " + id + " en la franquicia: " + franquiciaId));
        
        // Eliminar la sucursal (los productos asociados se eliminan en cascada)
        sucursalRepository.delete(sucursal);
    }
}

