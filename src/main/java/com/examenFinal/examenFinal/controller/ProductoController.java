package com.examenFinal.examenFinal.controller;

import com.examenFinal.examenFinal.dto.CrearProductoRequest;
import com.examenFinal.examenFinal.dto.ProductoDTO;
import com.examenFinal.examenFinal.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProductoController {

    private final ProductoService productoService;

    @GetMapping
    public ResponseEntity<List<ProductoDTO>> listarTodos() {
        return ResponseEntity.ok(productoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(productoService.obtenerPorId(id));
    }

    @GetMapping("/stock-bajo")
    public ResponseEntity<List<ProductoDTO>> listarStockBajo() {
        return ResponseEntity.ok(productoService.listarStockBajo());
    }

    @PostMapping
    public ResponseEntity<ProductoDTO> crear(@RequestBody CrearProductoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(productoService.crear(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoDTO> actualizar(@PathVariable Long id, @RequestBody CrearProductoRequest request) {
        return ResponseEntity.ok(productoService.actualizar(id, request));
    }
}
