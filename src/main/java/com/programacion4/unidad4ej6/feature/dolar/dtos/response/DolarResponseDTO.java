package com.programacion4.unidad4ej6.feature.dolar.dtos.response;

public record DolarResponseDTO(
        String casa,
        Double compra,
        Double venta,
        String fecha
) {
}
