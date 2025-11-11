package com.example.inventarioDescuentos.dtos;

import com.example.inventarioDescuentos.models.ProductoEstado;

public record ProductoRequestDTO(
        String nombre,
        String categoria,
        Double precio,
        Integer stock,
        ProductoEstado estado
) {}