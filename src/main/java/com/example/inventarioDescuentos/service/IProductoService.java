package com.example.inventarioDescuentos.service;

import com.example.inventarioDescuentos.dtos.ProductoRequestDTO;
import com.example.inventarioDescuentos.dtos.ProductoResponseDTO;
import com.example.inventarioDescuentos.dtos.ProductoSearchCriteria;

import java.util.List;
import java.util.Optional;

public interface IProductoService {

    ProductoResponseDTO guardarProducto(ProductoRequestDTO producto);

    Optional<ProductoResponseDTO> obtenerPorId(Long idProducto);

    List<ProductoResponseDTO> buscarPorCriterios(ProductoSearchCriteria criteria);

    List<ProductoResponseDTO> aplicarDescuentos(ProductoSearchCriteria criteria, String strategyName);
}
