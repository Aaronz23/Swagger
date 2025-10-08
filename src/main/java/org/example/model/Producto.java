package org.example.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Modelo que representa un producto en el sistema")
public class Producto {
    
    @Schema(description = "ID único del producto", example = "1")
    private Long id;
    
    @Schema(description = "Nombre del producto", example = "Laptop Gamer")
    private String nombre;
    
    @Schema(description = "Descripción detallada del producto", example = "Laptop de alto rendimiento para juegos")
    private String descripcion;
    
    @Schema(description = "Precio del producto en dólares", example = "1299.99")
    private Double precio;
    
    @Schema(description = "Cantidad disponible en inventario", example = "15")
    private Integer stock;
}
