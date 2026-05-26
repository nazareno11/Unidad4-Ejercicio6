package com.programacion4.unidad4ej6.feature.insumo.controllers.post;


import com.programacion4.unidad4ej6.config.BaseResponse;
import com.programacion4.unidad4ej6.feature.insumo.dtos.request.InsumoCreateDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoResponseDTO;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoCreateService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/insumos")
public class InsumoPostController {

    private final IInsumoCreateService insumoCreateService;

    public InsumoPostController(IInsumoCreateService insumoCreateService) {
        this.insumoCreateService = insumoCreateService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BaseResponse<InsumoResponseDTO> create(@Valid @RequestBody InsumoCreateDTO dto) {

        InsumoResponseDTO responseDTO = insumoCreateService.create(dto);

        return BaseResponse.created(responseDTO);
    }
}
