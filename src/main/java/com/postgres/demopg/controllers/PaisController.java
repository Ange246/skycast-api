package com.postgres.demopg.controllers;

import com.postgres.demopg.models.Pais;
import com.postgres.demopg.services.PaisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/paises")
@CrossOrigin(origins = "*") // Clave para evitar bloqueos de CORS con Flutter Web
public class PaisController {

    @Autowired
    private PaisService examPaisService;

    @GetMapping
    public List<Pais> listarPaises() {
        return examPaisService.obtenerTodosLosPaises();
    }
}