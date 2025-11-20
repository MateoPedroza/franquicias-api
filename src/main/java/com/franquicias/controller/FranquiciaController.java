package com.franquicias.controller;

import com.franquicias.model.Franquicia;
import com.franquicias.service.FranquiciaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Controlador REST para gestionar las operaciones relacionadas con Franquicias.
 * 
 * Este controlador expone endpoints para crear, consultar y actualizar franquicias.
 * Todas las operaciones se realizan a través del servicio FranquiciaService.
 * 
 * @author Mateo Pedroza Bedoya
 * @version 1.0
 */
@RestController
@RequestMapping("/api/franquicias")
public class FranquiciaController {
    
    @Autowired
    private FranquiciaService franquiciaService;
    
    /**
     * Crea una nueva franquicia en el sistema.
     * 
     * Valida que el nombre de la franquicia sea único antes de crearla.
     * 
     * @param franquicia Objeto Franquicia con los datos a crear (debe contener nombre)
     * @return ResponseEntity con la franquicia creada y código HTTP 201 (CREATED)
     * @throws DuplicateResourceException si ya existe una franquicia con el mismo nombre
     */
    @PostMapping
    public ResponseEntity<Franquicia> crearFranquicia(@Valid @RequestBody Franquicia franquicia) {
        // Delegar la creación al servicio, que validará duplicados
        Franquicia nuevaFranquicia = franquiciaService.crearFranquicia(franquicia);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaFranquicia);
    }
    
    /**
     * Obtiene todas las franquicias registradas en el sistema.
     * 
     * @return ResponseEntity con la lista de todas las franquicias y código HTTP 200 (OK)
     */
    @GetMapping
    public ResponseEntity<List<Franquicia>> obtenerTodasLasFranquicias() {
        return ResponseEntity.ok(franquiciaService.obtenerTodasLasFranquicias());
    }
    
    /**
     * Obtiene una franquicia específica por su ID.
     * 
     * @param id Identificador único de la franquicia
     * @return ResponseEntity con la franquicia encontrada (200 OK) o 404 (NOT FOUND) si no existe
     */
    @GetMapping("/{id}")
    public ResponseEntity<Franquicia> obtenerFranquiciaPorId(@PathVariable Long id) {
        return franquiciaService.obtenerFranquiciaPorId(id)
                .map(ResponseEntity::ok)  // Si existe, retorna 200 OK con la franquicia
                .orElse(ResponseEntity.notFound().build());  // Si no existe, retorna 404
    }
    
    /**
     * Actualiza el nombre de una franquicia existente.
     * 
     * Valida que el nuevo nombre no esté en uso por otra franquicia.
     * 
     * @param id Identificador único de la franquicia a actualizar
     * @param request Mapa con el nuevo nombre en la clave "nombre"
     * @return ResponseEntity con la franquicia actualizada y código HTTP 200 (OK)
     * @throws IllegalArgumentException si el nombre es nulo o vacío
     * @throws ResourceNotFoundException si la franquicia no existe
     * @throws DuplicateResourceException si el nuevo nombre ya está en uso
     */
    @PutMapping("/{id}/nombre")
    public ResponseEntity<Franquicia> actualizarNombreFranquicia(
            @PathVariable Long id,
            @RequestBody Map<String, String> request) {
        // Extraer el nuevo nombre del request
        String nuevoNombre = request.get("nombre");
        
        // Validar que el nombre no sea nulo o vacío
        if (nuevoNombre == null || nuevoNombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        
        // Delegar la actualización al servicio
        Franquicia franquicia = franquiciaService.actualizarNombreFranquicia(id, nuevoNombre);
        return ResponseEntity.ok(franquicia);
    }
}

