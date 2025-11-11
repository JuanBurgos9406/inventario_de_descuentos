package com.example.inventarioDescuentos.service;

import com.example.inventarioDescuentos.dtos.ProductoMapper;
import com.example.inventarioDescuentos.dtos.ProductoRequestDTO;
import com.example.inventarioDescuentos.dtos.ProductoResponseDTO;
import com.example.inventarioDescuentos.dtos.ProductoSearchCriteria;
import com.example.inventarioDescuentos.factory.ProductoSpecificationFactory;
import com.example.inventarioDescuentos.models.Producto;
import com.example.inventarioDescuentos.repository.ProductoRepository;
import com.example.inventarioDescuentos.strategy.DescuentoStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements IProductoService {

    private final ProductoRepository productoRepository;
    private final Map<String, DescuentoStrategy>strategyMap;
    private final ProductoSpecificationFactory specificationFactory;

    @Override
    public ProductoResponseDTO guardarProducto(ProductoRequestDTO productoDto) {
        Producto producto = ProductoMapper.toEntity(productoDto);
        Producto saved = productoRepository.save(producto);
        return ProductoMapper.toDTO(saved);
    }

    @Override
    public Optional<ProductoResponseDTO> obtenerPorId(Long idProducto) {
        return productoRepository.findById(idProducto).map(ProductoMapper::toDTO);
    }

    @Override
    public List<ProductoResponseDTO> buscarPorCriterios(ProductoSearchCriteria criteria) {
        Specification<Producto> spec = specificationFactory.build(criteria);
        List<Producto> productos = productoRepository.findAll(spec);
        return productos.stream().map(ProductoMapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<ProductoResponseDTO> aplicarDescuentos(ProductoSearchCriteria criteria, String strategyName) {
        // 1. SPECIFICATION: Obtener el QUÉ (los productos a afectar)
        Specification<Producto> spec = specificationFactory.build(criteria);
        List<Producto> productosAfectados = productoRepository.findAll(spec);

        // 2. STRATEGY: Obtener el CÓMO (la acción)
        DescuentoStrategy strategy = strategyMap.get(strategyName);
        if (strategy == null) {
            throw new IllegalArgumentException("Estrategia de descuento '" + strategyName + "' no válida.");
        }

        // 3. Ejecución y Guardado
        for (Producto producto : productosAfectados) {
            strategy.aplicarDescuento(producto);
        }
        List<Producto> guardados = productoRepository.saveAll(productosAfectados);
        return guardados.stream().map(ProductoMapper::toDTO).collect(Collectors.toList());
    }
}
