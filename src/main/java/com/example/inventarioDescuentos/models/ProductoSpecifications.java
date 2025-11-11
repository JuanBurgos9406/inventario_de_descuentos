package com.example.inventarioDescuentos.models;

import org.springframework.data.jpa.domain.Specification;

public class ProductoSpecifications {

   public static Specification<Producto> nombreContiene(String nombre){
       return(root,query,cb)->
               cb.like(cb.lower(root.get("nombre")),"%"+nombre.toLowerCase()+"%");
   }

   public static Specification<Producto> precioMayorOIgual(Double precio){
       return(root,query,cb)->
               cb.greaterThanOrEqualTo(root.get("precio"),precio);
   }
   public static Specification<Producto>precioMenorOIgual(Double precio){
       return(root,query,cb)->
               cb.lessThanOrEqualTo(root.get("precio"),precio);
   }

   public static Specification<Producto> enEstado(ProductoEstado estado){
       return (root,query,cb)->
               cb.equal(root.get("estado"),estado);
   }



}
