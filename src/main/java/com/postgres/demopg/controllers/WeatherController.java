package com.postgres.demopg.controllers;

import com.postgres.demopg.models.ClimaDTO;
import com.postgres.demopg.services.impl.WeatherServiceImpl; // Importamos la implementación directa
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/weather")
@CrossOrigin(origins = "*") // Clave para evitar bloqueos de CORS en Flutter
public class WeatherController {

    @Autowired
    private WeatherServiceImpl weatherService; // Cambiado para llamar directo a tu clase sin interfaz externa

    @GetMapping("/{ciudad}")
    public ClimaDTO conseguirClima(@PathVariable String ciudad) {
        return weatherService.obtenerClimaPorCiudad(ciudad);
    }
}