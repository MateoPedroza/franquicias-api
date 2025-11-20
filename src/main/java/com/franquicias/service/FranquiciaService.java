package com.franquicias.service;

import com.franquicias.exception.DuplicateResourceException;
import com.franquicias.exception.ResourceNotFoundException;
import com.franquicias.model.Franquicia;
import com.franquicias.repository.FranquiciaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Servicio que contiene la lógica de negocio para la gestión de Franquicias.
 * 
 * Este servicio maneja todas las operaciones relacionadas con franquicias,
 * incluyendo validaciones de negocio como la unicidad de nombres.
 * Todas las operaciones están marcadas como transaccionales para garantizar
 * la consistencia de los datos.
 * 
 * @author Mateo Pedroza Bedoya
 * @version 1.0
 */
@Service
@Transactional
public class FranquiciaService {
    
    @Autowired
    private FranquiciaRepository franquiciaRepository;
    
    /**
     * Crea una nueva franquicia en el sistema.
     * 
     * Valida que no exista otra franquicia con el mismo nombre antes de crear.
     * 
     * @param franquicia Objeto Franquicia con los datos a persistir
     * @return La franquicia creada y persistida
     * @throws DuplicateResourceException si ya existe una franquicia con el mismo nombre
     */
    public Franquicia crearFranquicia(Franquicia franquicia) {
        // Validar que no exista una franquicia con el mismo nombre
        if (franquiciaRepository.findByNombre(franquicia.getNombre()).isPresent()) {
            throw new DuplicateResourceException("Ya existe una franquicia con el nombre: " + franquicia.getNombre());
        }
        return franquiciaRepository.save(franquicia);
    }
    
    /**
     * Obtiene todas las franquicias registradas en el sistema.
     * 
     * @return Lista de todas las franquicias
     */
    public List<Franquicia> obtenerTodasLasFranquicias() {
        return franquiciaRepository.findAll();
    }
    
    /**
     * Busca una franquicia por su identificador único.
     * 
     * @param id Identificador único de la franquicia
     * @return Optional con la franquicia si existe, vacío si no existe
     */
    public Optional<Franquicia> obtenerFranquiciaPorId(Long id) {
        return franquiciaRepository.findById(id);
    }
    
    /**
     * Actualiza el nombre de una franquicia existente.
     * 
     * Valida que la franquicia exista y que el nuevo nombre no esté en uso
     * por otra franquicia.
     * 
     * @param id Identificador único de la franquicia a actualizar
     * @param nuevoNombre Nuevo nombre para la franquicia
     * @return La franquicia actualizada
     * @throws ResourceNotFoundException si la franquicia no existe
     * @throws DuplicateResourceException si el nuevo nombre ya está en uso por otra franquicia
     */
    public Franquicia actualizarNombreFranquicia(Long id, String nuevoNombre) {
        // Buscar la franquicia o lanzar excepción si no existe
        Franquicia franquicia = franquiciaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Franquicia no encontrada con id: " + id));
        
        // Validar que el nuevo nombre no esté en uso por otra franquicia
        Optional<Franquicia> franquiciaExistente = franquiciaRepository.findByNombre(nuevoNombre);
        if (franquiciaExistente.isPresent() && !franquiciaExistente.get().getId().equals(id)) {
            throw new DuplicateResourceException("Ya existe una franquicia con el nombre: " + nuevoNombre);
        }
        
        // Actualizar el nombre y persistir
        franquicia.setNombre(nuevoNombre);
        return franquiciaRepository.save(franquicia);
    }
    
    /**
     * Elimina una franquicia del sistema.
     * 
     * Nota: Esta operación puede fallar si la franquicia tiene sucursales asociadas
     * debido a restricciones de integridad referencial.
     * 
     * @param id Identificador único de la franquicia a eliminar
     */
    public void eliminarFranquicia(Long id) {
        franquiciaRepository.deleteById(id);
    }
}

