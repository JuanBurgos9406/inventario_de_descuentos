package com.example.inventarioDescuentos.models;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.boot.autoconfigure.web.WebProperties;

@Entity
@Data
public class Producto {

    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY)
    private Long idProducto;

    private String nombre;
    private String categoria;
    private Double precio;
    private Integer stock;

    @Enumerated(EnumType.STRING)
    private ProductoEstado estado;


}
