package com.programacion4.unidad4ej6.feature.insumo.services.impl.domain;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.programacion4.unidad4ej6.feature.dolar.services.DolarApiService;
import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;
import com.programacion4.unidad4ej6.feature.insumo.repositories.IInsumoRepository;

@Service
public class InsumoUpdateService {

    @Autowired
    private IInsumoRepository insumoRepository;

    @Autowired
    private DolarApiService dolarApiService;

    public void actualizarPrecios() {

        Double valorActualDolar =
                dolarApiService.obtenerValorDolar();

        List<Insumo> insumos =
                insumoRepository.findAll();

        for (Insumo insumo : insumos) {

            if (!insumo.getValorDolarReferencia()
                    .equals(valorActualDolar)) {

                insumo.setValorDolarReferencia(valorActualDolar);

                Double nuevoPrecio =
                        insumo.getPrecioEnDolares()
                        * valorActualDolar;

                insumo.setPrecioEnPesos(nuevoPrecio);

                insumoRepository.save(insumo);

                System.out.println(
                        "Actualizado -> "
                        + insumo.getNombre()
                        + " | Nuevo precio: "
                        + nuevoPrecio
                );
            }
        }
    }
}