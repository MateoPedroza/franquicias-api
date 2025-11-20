package com.franquicias.controller;

import com.franquicias.dto.ProductoMaxStockDTO;
import com.franquicias.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para gestionar reportes y consultas especiales.
 * 
 * Este controlador expone endpoints para generar reportes y análisis
 * sobre los datos de franquicias, sucursales y productos.
 * 
 * @author Mateo Pedroza Bedoya
 * @version 1.0
 */
@RestController
@RequestMapping("/api/franquicias/{franquiciaId}/reportes")
public class ReporteController {
    
    @Autowired
    private ProductoService productoService;
    
    /**
     * Obtiene un reporte de los productos con máximo stock por cada sucursal de una franquicia.
     * 
     * Para cada sucursal de la franquicia, identifica el producto (o productos) que tiene
     * el mayor stock. Si hay empate, se incluyen todos los productos con el máximo stock.
     * 
     * Ejemplo: Si una sucursal tiene productos con stocks [10, 50, 30, 50], retornará
     * los dos productos con stock 50.
     * 
     * @param franquiciaId ID de la franquicia para la cual se genera el reporte
     * @return ResponseEntity con la lista de DTOs de productos con máximo stock y código HTTP 200 (OK)
     */
    @GetMapping("/productos-max-stock")
    public ResponseEntity<List<ProductoMaxStockDTO>> obtenerProductosConMaxStockPorSucursal(@PathVariable Long franquiciaId) {
        // Obtener el reporte de productos con máximo stock por sucursal
        List<ProductoMaxStockDTO> productos = productoService.obtenerProductosConMaxStockPorSucursal(franquiciaId);
        return ResponseEntity.ok(productos);
    }
}

