package com.programacion4.unidad4ej6.feature.dolar.services;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.programacion4.unidad4ej6.feature.dolar.dtos.response.DolarResponseDTO;

@Service
public class DolarApiService {

    private final RestTemplate restTemplate = new RestTemplate();

    private final String URL =
            "https://api.argentinadatos.com/v1/cotizaciones/dolares/oficial";

    public Double obtenerValorDolar() {

        DolarResponseDTO[] response = restTemplate.getForObject(
                URL,
                DolarResponseDTO[].class
        );

        if (response != null && response.length > 0) {

            DolarResponseDTO ultimoValor =
                    response[response.length - 1];

            return ultimoValor.venta();
        }

        throw new RuntimeException("No se pudo obtener el valor del dólar");
    }
}
