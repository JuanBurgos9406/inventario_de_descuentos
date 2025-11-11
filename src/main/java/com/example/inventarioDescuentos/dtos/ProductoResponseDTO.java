package com.example.inventarioDescuentos.dtos;

public record ProductoResponseDTO(long idProducto,
                                 String nombre,
                                 String categoria,
                                 Double precio,
                                 Integer stock,
                                 String estado) {
}
