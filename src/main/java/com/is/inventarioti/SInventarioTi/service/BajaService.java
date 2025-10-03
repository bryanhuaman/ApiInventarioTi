package com.is.inventarioti.SInventarioTi.service;

import com.is.inventarioti.SInventarioTi.dao.BajaRepository;
import com.is.inventarioti.SInventarioTi.entity.Baja;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
public class BajaService {

    private final BajaRepository bajaRepository;

    public BajaService(BajaRepository bajaRepository) {
        this.bajaRepository = bajaRepository;
    }

    @Transactional
    public Baja registrarBaja(Baja baja){
        return bajaRepository.save(baja);
    }

}
