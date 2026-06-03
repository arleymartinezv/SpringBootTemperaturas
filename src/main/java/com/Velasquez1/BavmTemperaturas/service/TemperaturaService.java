package com.Velasquez1.BavmTemperaturas.service;

import com.Velasquez1.BavmTemperaturas.model.TemperaturaResponse;
import org.springframework.stereotype.Service;

@Service
public class TemperaturaService {

    public TemperaturaResponse convertir(double celsius) {
        double fahrenheit = (celsius * 9.0 / 5.0) + 32;
        return new TemperaturaResponse(celsius, fahrenheit);
    }
}
