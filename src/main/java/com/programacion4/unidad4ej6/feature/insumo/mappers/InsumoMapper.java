package com.programacion4.unidad4ej6.feature.insumo.mappers;

import com.programacion4.unidad4ej6.feature.insumo.dtos.request.InsumoCreateDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoResponseDTO;
import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;

public class InsumoMapper {

    private InsumoMapper() {
    }

    public static Insumo toEntity(InsumoCreateDTO dto) {
        Insumo insumo = new Insumo();
        insumo.setNombre(dto.getNombre());
        insumo.setCodigoInterno(dto.getCodigoInterno());
        insumo.setStockActual(0.0); 
        insumo.changeStatus();
        return insumo;
    }

    public static InsumoResponseDTO toResponseDTO(Insumo insumo) {
        InsumoResponseDTO dto = new InsumoResponseDTO();
        dto.setId(insumo.getId());
        dto.setNombre(insumo.getNombre());
        dto.setCodigoInterno(insumo.getCodigoInterno());
        dto.setStockActual(insumo.getStockActual());
        return dto;
    }
}
