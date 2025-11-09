package com.examenFinal.examenFinal.service;

import com.examenFinal.examenFinal.dto.CrearMovimientoRequest;
import com.examenFinal.examenFinal.dto.MovimientoDTO;
import com.examenFinal.examenFinal.entity.Bodega;
import com.examenFinal.examenFinal.entity.Movimiento;
import com.examenFinal.examenFinal.entity.Producto;
import com.examenFinal.examenFinal.entity.TipoMovimiento;
import com.examenFinal.examenFinal.repository.BodegaRepository;
import com.examenFinal.examenFinal.repository.MovimientoRepository;
import com.examenFinal.examenFinal.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class MovimientoService {

    private final MovimientoRepository movimientoRepository;
    private final ProductoRepository productoRepository;
    private final BodegaRepository bodegaRepository;

    public List<MovimientoDTO> listarTodos() {
        return movimientoRepository.findAll().stream()
            .map(this::convertirADTO)
            .collect(Collectors.toList());
    }

    public List<MovimientoDTO> listarPorProducto(Long idProducto) {
        Producto producto = productoRepository.findById(idProducto)
            .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        return movimientoRepository.findByProducto(producto).stream()
            .map(this::convertirADTO)
            .collect(Collectors.toList());
    }

    @Transactional
    public MovimientoDTO registrarMovimiento(CrearMovimientoRequest request) {
        Producto producto = productoRepository.findById(request.getIdProducto())
            .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        Bodega bodega = bodegaRepository.findById(request.getIdBodega())
            .orElseThrow(() -> new RuntimeException("Bodega no encontrada"));

        // Validación de stock para salidas
        if ("SALIDA".equals(request.getTipo()) && producto.getStockActual() < request.getCantidad()) {
            throw new RuntimeException("Stock insuficiente. Disponible: " + producto.getStockActual());
        }

        Movimiento movimiento = Movimiento.builder()
            .producto(producto)
            .bodega(bodega)
            .tipo(TipoMovimiento.valueOf(request.getTipo()))
            .cantidad(request.getCantidad())
            .precioUnitario(request.getPrecioUnitario())
            .concepto(request.getConcepto())
            .documento(request.getDocumento())
            .observaciones(request.getObservaciones())
            .build();

        // El trigger de PostgreSQL actualizará el stock automáticamente
        return convertirADTO(movimientoRepository.save(movimiento));
    }

    private MovimientoDTO convertirADTO(Movimiento movimiento) {
        return MovimientoDTO.builder()
            .idMovimiento(movimiento.getIdMovimiento())
            .idProducto(movimiento.getProducto().getIdProducto())
            .codigoProducto(movimiento.getProducto().getCodigo())
            .nombreProducto(movimiento.getProducto().getNombre())
            .idBodega(movimiento.getBodega().getIdBodega())
            .nombreBodega(movimiento.getBodega().getNombre())
            .tipo(movimiento.getTipo().name())
            .cantidad(movimiento.getCantidad())
            .precioUnitario(movimiento.getPrecioUnitario())
            .total(movimiento.getPrecioUnitario().multiply(new java.math.BigDecimal(movimiento.getCantidad())))
            .fecha(movimiento.getFecha())
            .concepto(movimiento.getConcepto())
            .documento(movimiento.getDocumento())
            .observaciones(movimiento.getObservaciones())
            .build();
    }
}
