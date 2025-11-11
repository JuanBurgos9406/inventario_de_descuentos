package com.example.inventarioDescuentos.dtos;

import com.example.inventarioDescuentos.models.Producto;

public class ProductoMapper {

    public static ProductoResponseDTO toDTO(Producto producto){
        return new ProductoResponseDTO(
                producto.getIdProducto(),
                producto.getNombre(),
                producto.getCategoria(),
                producto.getPrecio(),
                producto.getStock(),
                producto.getEstado().name()
        );
    }
    public static Producto toEntity(ProductoRequestDTO dto){
        Producto producto = new Producto();
        producto.setNombre(dto.nombre());
        producto.setCategoria(dto.categoria());
        producto.setPrecio(dto.precio());
        producto.setStock(dto.stock());
        producto.setEstado(dto.estado());
        return producto;
    }

}
