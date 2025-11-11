package com.example.inventarioDescuentos.dtos;

import com.example.inventarioDescuentos.models.ProductoEstado;

/** * DTO para encapsular los criterios de búsqueda de productos.
 * Actualmente está vacío, pero puede ser extendido en el futuro
 * para incluir campos como nombre, rango de precio, estado, etc.
 * funciona como un DTORequest para búsquedas avanzadas de productos.
 */
public record ProductoSearchCriteria(String nombre,
                                    Double precio,
                                    String categoria,
                                    ProductoEstado estado) {
}
