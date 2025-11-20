package com.franquicias.controller;

import com.franquicias.dto.SucursalResponseDTO;
import com.franquicias.model.Sucursal;
import com.franquicias.service.SucursalService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Controlador REST para gestionar las operaciones relacionadas con Sucursales.
 * 
 * Este controlador maneja todas las operaciones CRUD sobre sucursales, que siempre
 * están asociadas a una franquicia. Utiliza DTOs para la respuesta y valida
 * la integridad referencial entre franquicias y sucursales.
 * 
 * @author Mateo Pedroza Bedoya
 * @version 1.0
 */
@RestController
@RequestMapping("/api/franquicias/{franquiciaId}/sucursales")
public class SucursalController {
    
    @Autowired
    private SucursalService sucursalService;
    
    /**
     * Crea una nueva sucursal asociada a una franquicia específica.
     * 
     * Valida que la franquicia exista antes de crear la sucursal.
     * 
     * @param franquiciaId ID de la franquicia a la que pertenecerá la sucursal
     * @param sucursal Objeto Sucursal con los datos a crear (debe contener nombre)
     * @return ResponseEntity con el DTO de la sucursal creada y código HTTP 201 (CREATED)
     * @throws ResourceNotFoundException si la franquicia no existe
     */
    @PostMapping
    public ResponseEntity<SucursalResponseDTO> crearSucursal(
            @PathVariable Long franquiciaId,
            @Valid @RequestBody Sucursal sucursal) {
        // Crear la sucursal y asociarla a la franquicia
        Sucursal nuevaSucursal = sucursalService.crearSucursal(franquiciaId, sucursal);
        
        // Convertir la entidad a DTO para la respuesta
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(SucursalResponseDTO.fromEntity(nuevaSucursal));
    }
    
    /**
     * Obtiene todas las sucursales de una franquicia específica.
     * 
     * @param franquiciaId ID de la franquicia de la cual se quieren obtener las sucursales
     * @return ResponseEntity con la lista de DTOs de sucursales y código HTTP 200 (OK)
     */
    @GetMapping
    public ResponseEntity<List<SucursalResponseDTO>> obtenerSucursalesPorFranquicia(@PathVariable Long franquiciaId) {
        // Obtener las sucursales y convertirlas a DTOs
        List<SucursalResponseDTO> sucursales = sucursalService.obtenerSucursalesPorFranquicia(franquiciaId)
                .stream()
                .map(SucursalResponseDTO::fromEntity)  // Convertir cada entidad a DTO
                .collect(Collectors.toList());
        return ResponseEntity.ok(sucursales);
    }
    
    /**
     * Obtiene una sucursal específica por su ID dentro de una franquicia.
     * 
     * Valida que la sucursal pertenezca a la franquicia especificada.
     * 
     * @param franquiciaId ID de la franquicia
     * @param id ID de la sucursal a buscar
     * @return ResponseEntity con el DTO de la sucursal (200 OK) o 404 (NOT FOUND) si no existe
     */
    @GetMapping("/{id}")
    public ResponseEntity<SucursalResponseDTO> obtenerSucursalPorId(
            @PathVariable Long franquiciaId,
            @PathVariable Long id) {
        return sucursalService.obtenerSucursalPorId(id, franquiciaId)
                .map(sucursal -> ResponseEntity.ok(SucursalResponseDTO.fromEntity(sucursal)))
                .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * Actualiza el nombre de una sucursal existente.
     * 
     * Valida que la sucursal exista y pertenezca a la franquicia especificada.
     * 
     * @param franquiciaId ID de la franquicia a la que pertenece la sucursal
     * @param id ID de la sucursal a actualizar
     * @param request Mapa con el nuevo nombre en la clave "nombre"
     * @return ResponseEntity con el DTO de la sucursal actualizada y código HTTP 200 (OK)
     * @throws IllegalArgumentException si el nombre es nulo o vacío
     * @throws ResourceNotFoundException si la sucursal no existe o no pertenece a la franquicia
     */
    @PutMapping("/{id}/nombre")
    public ResponseEntity<SucursalResponseDTO> actualizarNombreSucursal(
            @PathVariable Long franquiciaId,
            @PathVariable Long id,
            @RequestBody Map<String, String> request) {
        // Extraer y validar el nuevo nombre
        String nuevoNombre = request.get("nombre");
        if (nuevoNombre == null || nuevoNombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        
        // Actualizar la sucursal
        Sucursal sucursal = sucursalService.actualizarNombreSucursal(id, franquiciaId, nuevoNombre);
        
        // Convertir a DTO y retornar
        return ResponseEntity.ok(SucursalResponseDTO.fromEntity(sucursal));
    }
}

