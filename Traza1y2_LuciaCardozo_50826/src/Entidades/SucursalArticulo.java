package Entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
@ToString(exclude = {"sucursal", "articulo"})
@EqualsAndHashCode(exclude = {"sucursal", "articulo"})

public class SucursalArticulo {

    private Long id;

    // Cantidad disponible de un artículo en una sucursal
    private Integer stock;

    private double precio;

    // Relación con Articulo
    private Articulo articulo;

    // Relación con Sucursal
    private Sucursal sucursal;
}
