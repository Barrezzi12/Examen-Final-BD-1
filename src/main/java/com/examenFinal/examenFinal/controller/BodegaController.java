package com.examenFinal.examenFinal.controller;

import com.examenFinal.examenFinal.dto.BodegaDTO;
import com.examenFinal.examenFinal.service.BodegaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/bodegas")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class BodegaController {

    private final BodegaService bodegaService;

    @GetMapping
    public ResponseEntity<List<BodegaDTO>> listarTodas() {
        return ResponseEntity.ok(bodegaService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BodegaDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(bodegaService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<BodegaDTO> crear(@RequestBody BodegaDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(bodegaService.crear(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BodegaDTO> actualizar(@PathVariable Long id, @RequestBody BodegaDTO dto) {
        return ResponseEntity.ok(bodegaService.actualizar(id, dto));
    }
}
