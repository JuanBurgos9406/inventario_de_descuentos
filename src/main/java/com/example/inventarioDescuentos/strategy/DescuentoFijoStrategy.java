package com.example.inventarioDescuentos.strategy;

import com.example.inventarioDescuentos.models.Producto;
import org.springframework.stereotype.Component;

@Component
public class DescuentoFijoStrategy implements DescuentoStrategy {

    private static final String NOMBRE_ESTRATEGIA = "Descuento Fijo";


    @Override
    public void aplicarDescuento(Producto producto) {
        //aplicamos un descuento del 10%
        producto.setPrecio(producto.getPrecio() * 0.90);
    }

    @Override
    public String getNombreEstrategia() {
        return NOMBRE_ESTRATEGIA;
    }
}
