package com.examenFinal.examenFinal.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovimientoDTO {
    private Long idMovimiento;
    private Long idProducto;
    private String codigoProducto;
    private String nombreProducto;
    private Long idBodega;
    private String nombreBodega;
    private String tipo; // ENTRADA o SALIDA
    private Integer cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal total; // Calculado
    private LocalDateTime fecha;
    private String concepto;
    private String documento;
    private String observaciones;
}
