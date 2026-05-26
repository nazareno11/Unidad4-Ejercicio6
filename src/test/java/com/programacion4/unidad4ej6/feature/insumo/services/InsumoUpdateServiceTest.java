package com.programacion4.unidad4ej6.feature.insumo.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.programacion4.unidad4ej6.feature.dolar.services.DolarApiService;
import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;
import com.programacion4.unidad4ej6.feature.insumo.repositories.IInsumoRepository;
import com.programacion4.unidad4ej6.feature.insumo.services.impl.domain.InsumoUpdateService;

public class InsumoUpdateServiceTest {

        @Mock
        private IInsumoRepository insumoRepository;

        @Mock
        private DolarApiService dolarApiService;

        @InjectMocks
        private InsumoUpdateService insumoUpdateService;

        public InsumoUpdateServiceTest() {
                MockitoAnnotations.openMocks(this);
        }

        @Test
        void deberiaActualizarPreciosCuandoElDolarCambia() {

                Insumo insumo = Insumo.builder()
                                .id(1L)
                                .nombre("Teclado")
                                .codigoInterno("T001")
                                .precioEnDolares(10.0)
                                .valorDolarReferencia(1000.0)
                                .precioEnPesos(10000.0)
                                .activo(true)
                                .stockActual(10L)
                                .build();

                List<Insumo> insumos = List.of(insumo);

                when(insumoRepository.findAll())
                                .thenReturn(insumos);

                when(dolarApiService.obtenerValorDolar())
                                .thenReturn(1200.0);

                insumoUpdateService.actualizarPrecios();

                assertEquals(
                                1200.0,
                                insumo.getValorDolarReferencia());

                assertEquals(
                                12000.0,
                                insumo.getPrecioEnPesos());

                verify(insumoRepository).save(insumo);
        }
}
