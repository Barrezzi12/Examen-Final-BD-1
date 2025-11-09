package com.examenFinal.examenFinal.repository;

import com.examenFinal.examenFinal.entity.Movimiento;
import com.examenFinal.examenFinal.entity.Producto;
import com.examenFinal.examenFinal.entity.Bodega;
import com.examenFinal.examenFinal.entity.TipoMovimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface MovimientoRepository extends JpaRepository<Movimiento, Long> {
    List<Movimiento> findByProducto(Producto producto);
    List<Movimiento> findByBodega(Bodega bodega);
    List<Movimiento> findByTipo(TipoMovimiento tipo);
    List<Movimiento> findByFechaBetween(LocalDateTime inicio, LocalDateTime fin);
    @Query("SELECT m FROM Movimiento m WHERE m.producto.id = :productoId ORDER BY m.fecha DESC")
    List<Movimiento> findByProductoIdOrderByFechaDesc(Long productoId);
}
