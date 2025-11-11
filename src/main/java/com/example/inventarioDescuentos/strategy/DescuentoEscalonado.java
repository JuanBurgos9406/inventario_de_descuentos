package com.example.inventarioDescuentos.strategy;

import com.example.inventarioDescuentos.models.Producto;

public class DescuentoEscalonado implements DescuentoStrategy{
    public static final String NOMBRE_ESTRATEGIA = "Descuento Escalonado";

    @Override
    public void aplicarDescuento(Producto producto) {
        double factor = calcularFactorDescuento(producto.getPrecio());
        producto.setPrecio(producto.getPrecio() * factor);
    }

    private double calcularFactorDescuento(double precio) {
        if (precio > 1000) return 0.85;
        if (precio > 500) return 0.90;
        return 0.95;
    }

    @Override
    public String getNombreEstrategia() {
        return NOMBRE_ESTRATEGIA;
    }
}
