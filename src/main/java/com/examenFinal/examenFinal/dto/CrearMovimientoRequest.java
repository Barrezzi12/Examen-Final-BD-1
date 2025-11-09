package com.examenFinal.examenFinal.dto;

import lombok.*;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CrearMovimientoRequest {
    private Long idProducto;
    private Long idBodega;
    private String tipo; // ENTRADA o SALIDA
    private Integer cantidad;
    private BigDecimal precioUnitario;
    private String concepto;
    private String documento;
    private String observaciones;
}
