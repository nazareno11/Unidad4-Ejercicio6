package com.programacion4.unidad4ej6.feature.insumo.services.impl.domain;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.programacion4.unidad4ej6.feature.insumo.dtos.request.InsumoCreateDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoResponseDTO;
import com.programacion4.unidad4ej6.feature.insumo.mappers.InsumoMapper;
import com.programacion4.unidad4ej6.feature.insumo.models.HistorialPrecio;
import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;
import com.programacion4.unidad4ej6.feature.insumo.repositories.IHistorialPrecioRepository;
import com.programacion4.unidad4ej6.feature.insumo.repositories.IInsumoRepository;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoCreateService;

@Service
public class InsumoCreateServiceImpl implements IInsumoCreateService {

    private final IInsumoRepository insumoRepository;
    private final IHistorialPrecioRepository historialPrecioRepository;

    public InsumoCreateServiceImpl(IInsumoRepository insumoRepository,
                                   IHistorialPrecioRepository historialPrecioRepository) {
        this.insumoRepository = insumoRepository;
        this.historialPrecioRepository = historialPrecioRepository;
    }

    @Override
    public InsumoResponseDTO create(InsumoCreateDTO dto) {

        
        if (insumoRepository.existsByCodigoInterno(dto.getCodigoInterno())) {
            throw new RuntimeException("Ya existe un insumo con ese codigo interno");
        }

       
        Insumo insumo = InsumoMapper.toEntity(dto);
        insumo = insumoRepository.save(insumo);

        
        HistorialPrecio historial = new HistorialPrecio();
        historial.setPrecio(dto.getPrecioInicial());
        historial.setFechaEntradaVigencia(LocalDateTime.now());
        historial.setInsumo(insumo);

        historialPrecioRepository.save(historial);

       
        return InsumoMapper.toResponseDTO(insumo);
    }
}
