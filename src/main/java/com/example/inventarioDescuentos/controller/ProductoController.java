package com.example.inventarioDescuentos.controller;

import com.example.inventarioDescuentos.dtos.ProductoRequestDTO;
import com.example.inventarioDescuentos.dtos.ProductoResponseDTO;
import com.example.inventarioDescuentos.dtos.ProductoSearchCriteria;
import com.example.inventarioDescuentos.service.IProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final IProductoService productoService;

    @PostMapping
    public ResponseEntity<ProductoResponseDTO> crearProducto(@RequestBody ProductoRequestDTO productoRequest) {
        ProductoResponseDTO creado = productoService.guardarProducto(productoRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponseDTO> obtenerPorId(@PathVariable Long id) {
        return productoService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/search")
    public ResponseEntity<List<ProductoResponseDTO>> buscarPorCriterios(@RequestBody ProductoSearchCriteria criteria) {
        List<ProductoResponseDTO> resultados = productoService.buscarPorCriterios(criteria);
        return ResponseEntity.ok(resultados);
    }

    @PostMapping("/apply")
    public ResponseEntity<List<ProductoResponseDTO>> aplicarDescuentos(
            @RequestParam("strategy") String strategy,
            @RequestBody ProductoSearchCriteria criteria) {
        List<ProductoResponseDTO> afectados = productoService.aplicarDescuentos(criteria, strategy);
        return ResponseEntity.ok(afectados);
    }

}
