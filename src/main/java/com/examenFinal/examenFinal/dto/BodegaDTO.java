package com.examenFinal.examenFinal.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BodegaDTO {
    private Long idBodega;
    private String nombre;
    private String ubicacion;
    private String responsable;
}
