package com.example.inventarioDescuentos.strategy;

import com.example.inventarioDescuentos.models.Producto;

public interface DescuentoStrategy {
    void aplicarDescuento(Producto producto);
    String getNombreEstrategia();
}
