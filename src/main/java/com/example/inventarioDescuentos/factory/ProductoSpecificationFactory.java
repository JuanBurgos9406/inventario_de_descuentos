package com.example.inventarioDescuentos.factory;

import com.example.inventarioDescuentos.dtos.ProductoSearchCriteria;
import com.example.inventarioDescuentos.models.Producto;
import com.example.inventarioDescuentos.models.ProductoSpecifications;
import org.springframework.data.jpa.domain.Specification;

public class ProductoSpecificationFactory {

    public Specification<Producto>build(ProductoSearchCriteria criteria){
                 Specification<Producto> spec = Specification.allOf();
        if (criteria == null) {
            return spec;
        }

        if (criteria.nombre() != null && !criteria.nombre().isEmpty()) {
            spec = spec.and(ProductoSpecifications.nombreContiene(criteria.nombre()));
        }

        if (criteria.precio() != null) {
            spec = spec.and(ProductoSpecifications.precioMayorOIgual(criteria.precio()));
        }

        if (criteria.precio() != null) {
            spec = spec.and(ProductoSpecifications.precioMenorOIgual(criteria.precio()));
        }

        if (criteria.estado() != null) {
            spec = spec.and(ProductoSpecifications.enEstado(criteria.estado()));
        }

        return spec;
    }
}
