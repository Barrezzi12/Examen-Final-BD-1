package com.examenFinal.examenFinal.service;

import com.examenFinal.examenFinal.dto.BodegaDTO;
import com.examenFinal.examenFinal.entity.Bodega;
import com.examenFinal.examenFinal.repository.BodegaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BodegaService {

    private final BodegaRepository bodegaRepository;

    public List<BodegaDTO> listarTodas() {
        return bodegaRepository.findAll().stream()
            .map(this::convertirADTO)
            .collect(Collectors.toList());
    }

    public BodegaDTO obtenerPorId(Long id) {
        Bodega bodega = bodegaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Bodega no encontrada"));
        return convertirADTO(bodega);
    }

    @Transactional
    public BodegaDTO crear(BodegaDTO dto) {
        Bodega bodega = Bodega.builder()
            .nombre(dto.getNombre())
            .ubicacion(dto.getUbicacion())
            .responsable(dto.getResponsable())
            .build();

        return convertirADTO(bodegaRepository.save(bodega));
    }

    @Transactional
    public BodegaDTO actualizar(Long id, BodegaDTO dto) {
        Bodega bodega = bodegaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Bodega no encontrada"));

        bodega.setNombre(dto.getNombre());
        bodega.setUbicacion(dto.getUbicacion());
        bodega.setResponsable(dto.getResponsable());

        return convertirADTO(bodegaRepository.save(bodega));
    }

    private BodegaDTO convertirADTO(Bodega bodega) {
        return BodegaDTO.builder()
            .idBodega(bodega.getIdBodega())
            .nombre(bodega.getNombre())
            .ubicacion(bodega.getUbicacion())
            .responsable(bodega.getResponsable())
            .build();
    }
}
