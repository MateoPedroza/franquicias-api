package com.franquicias.repository;

import com.franquicias.model.Franquicia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio para la entidad Franquicia.
 * 
 * Extiende JpaRepository proporcionando métodos CRUD estándar y permite
 * definir métodos de consulta personalizados usando la convención de nombres
 * de Spring Data JPA.
 * 
 * @author Mateo Pedroza Bedoya
 * @version 1.0
 */
@Repository
public interface FranquiciaRepository extends JpaRepository<Franquicia, Long> {
    
    /**
     * Busca una franquicia por su nombre.
     * 
     * Este método es generado automáticamente por Spring Data JPA basándose
     * en la convención de nombres. Equivale a: SELECT * FROM franquicias WHERE nombre = ?
     * 
     * @param nombre Nombre de la franquicia a buscar
     * @return Optional con la franquicia si existe, vacío si no existe
     */
    Optional<Franquicia> findByNombre(String nombre);
}

