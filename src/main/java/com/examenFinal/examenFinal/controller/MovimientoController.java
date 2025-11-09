package com.examenFinal.examenFinal.controller;

import com.examenFinal.examenFinal.dto.CrearMovimientoRequest;
import com.examenFinal.examenFinal.dto.MovimientoDTO;
import com.examenFinal.examenFinal.service.MovimientoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/movimientos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class MovimientoController {

    private final MovimientoService movimientoService;

    @GetMapping
    public ResponseEntity<List<MovimientoDTO>> listarTodos() {
        return ResponseEntity.ok(movimientoService.listarTodos());
    }

    @GetMapping("/producto/{idProducto}")
    public ResponseEntity<List<MovimientoDTO>> listarPorProducto(@PathVariable Long idProducto) {
        return ResponseEntity.ok(movimientoService.listarPorProducto(idProducto));
    }

    @PostMapping
    public ResponseEntity<MovimientoDTO> registrar(@RequestBody CrearMovimientoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(movimientoService.registrarMovimiento(request));
    }
}
