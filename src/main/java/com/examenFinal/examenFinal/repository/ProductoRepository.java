package com.examenFinal.examenFinal.repository;

import com.examenFinal.examenFinal.entity.Producto;
import com.examenFinal.examenFinal.entity.Proveedor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    Optional<Producto> findByCodigo(String codigo);
    @Query("SELECT p FROM Producto p WHERE p.stockActual <= p.stockMinimo")
    List<Producto> findProductosStockBajo();
    List<Producto> findByProveedor(Proveedor proveedor);
}
