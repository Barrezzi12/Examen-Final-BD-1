package com.examenFinal.examenFinal.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProveedorDTO {
    private Long idProveedor;
    private String nombre;
    private String contacto;
    private String telefono;
    private String email;
    private String pais;
}
