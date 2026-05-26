package com.programacion4.unidad4ej6.feature.insumo.dtos.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class InsumoResponseDTO {
    private Long id;
    private String nombre;
    private String codigoInterno;
    private double stockActual;

    public InsumoResponseDTO() {
    }

}
