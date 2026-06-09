package com.postgres.demopg.services.impl;

import com.postgres.demopg.models.Pais;
import com.postgres.demopg.repositories.PaisRepository;
import com.postgres.demopg.services.PaisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaisServiceImpl implements PaisService {

    @Autowired
    private PaisRepository examPaisRepository;

    @Override
    public List<Pais> obtenerTodosLosPaises() {
        return examPaisRepository.findAll();
    }
}
