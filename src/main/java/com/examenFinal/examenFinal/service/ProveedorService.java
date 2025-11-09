package com.examenFinal.examenFinal.service;

import com.examenFinal.examenFinal.dto.ProveedorDTO;
import com.examenFinal.examenFinal.entity.Proveedor;
import com.examenFinal.examenFinal.repository.ProveedorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProveedorService {

    private final ProveedorRepository proveedorRepository;

    public List<ProveedorDTO> listarTodos() {
        return proveedorRepository.findAll().stream()
            .map(this::convertirADTO)
            .collect(Collectors.toList());
    }

    public ProveedorDTO obtenerPorId(Long id) {
        Proveedor proveedor = proveedorRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));
        return convertirADTO(proveedor);
    }

    @Transactional
    public ProveedorDTO crear(ProveedorDTO dto) {
        Proveedor proveedor = Proveedor.builder()
            .nombre(dto.getNombre())
            .contacto(dto.getContacto())
            .telefono(dto.getTelefono())
            .email(dto.getEmail())
            .pais(dto.getPais())
            .build();

        return convertirADTO(proveedorRepository.save(proveedor));
    }

    @Transactional
    public ProveedorDTO actualizar(Long id, ProveedorDTO dto) {
        Proveedor proveedor = proveedorRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));

        proveedor.setNombre(dto.getNombre());
        proveedor.setContacto(dto.getContacto());
        proveedor.setTelefono(dto.getTelefono());
        proveedor.setEmail(dto.getEmail());
        proveedor.setPais(dto.getPais());

        return convertirADTO(proveedorRepository.save(proveedor));
    }

    @Transactional
    public void eliminar(Long id) {
        proveedorRepository.deleteById(id);
    }

    private ProveedorDTO convertirADTO(Proveedor proveedor) {
        return ProveedorDTO.builder()
            .idProveedor(proveedor.getIdProveedor())
            .nombre(proveedor.getNombre())
            .contacto(proveedor.getContacto())
            .telefono(proveedor.getTelefono())
            .email(proveedor.getEmail())
            .pais(proveedor.getPais())
            .build();
    }
}
