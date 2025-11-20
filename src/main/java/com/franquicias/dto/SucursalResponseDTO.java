package com.franquicias.dto;

import com.franquicias.model.Sucursal;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SucursalResponseDTO {
    private Long id;
    private String nombre;
    private Long franquiciaId;
    private String nombreFranquicia;
    private List<ProductoResponseDTO> productos;

    public static SucursalResponseDTO fromEntity(Sucursal sucursal) {
        return new SucursalResponseDTO(
                sucursal.getId(),
                sucursal.getNombre(),
                sucursal.getFranquicia() != null ? sucursal.getFranquicia().getId() : null,
                sucursal.getFranquicia() != null ? sucursal.getFranquicia().getNombre() : null,
                sucursal.getProductos() != null
                        ? sucursal.getProductos().stream()
                        .map(ProductoResponseDTO::fromEntity)
                        .collect(Collectors.toList())
                        : List.of()
        );
    }
}

