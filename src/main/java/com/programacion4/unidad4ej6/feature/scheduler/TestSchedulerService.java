package com.programacion4.unidad4ej6.feature.scheduler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.programacion4.unidad4ej6.feature.insumo.services.impl.domain.InsumoUpdateService;



//testear si funciona scheduler 
@Service
public class TestSchedulerService {

    @Autowired
    private InsumoUpdateService insumoUpdateService;

    @Scheduled(fixedRate = 10000)
    public void testScheduler() {

        System.out.println("Ejecutando scheduler...");

        insumoUpdateService.actualizarPrecios();
    }
}
