package com.franquicias.dto;

import com.franquicias.model.Producto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductoResponseDTO {
    private Long id;
    private String nombre;
    private Integer stock;
    private Long sucursalId;
    private String nombreSucursal;
    private Long franquiciaId;
    private String nombreFranquicia;

    public static ProductoResponseDTO fromEntity(Producto producto) {
        return new ProductoResponseDTO(
                producto.getId(),
                producto.getNombre(),
                producto.getStock(),
                producto.getSucursal() != null ? producto.getSucursal().getId() : null,
                producto.getSucursal() != null ? producto.getSucursal().getNombre() : null,
                producto.getSucursal() != null && producto.getSucursal().getFranquicia() != null
                        ? producto.getSucursal().getFranquicia().getId()
                        : null,
                producto.getSucursal() != null && producto.getSucursal().getFranquicia() != null
                        ? producto.getSucursal().getFranquicia().getNombre()
                        : null
        );
    }
}

