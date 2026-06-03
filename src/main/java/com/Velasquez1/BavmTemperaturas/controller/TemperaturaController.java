package com.Velasquez1.BavmTemperaturas.controller;

import com.Velasquez1.BavmTemperaturas.model.TemperaturaResponse;
import com.Velasquez1.BavmTemperaturas.service.TemperaturaService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/temperatura")
public class TemperaturaController {

    private final TemperaturaService temperaturaService;

    public TemperaturaController(TemperaturaService temperaturaService) {
        this.temperaturaService = temperaturaService;
    }

    @GetMapping("/convertir")
    public TemperaturaResponse convertir(@RequestParam double celsius) {
        return temperaturaService.convertir(celsius);
    }
}
