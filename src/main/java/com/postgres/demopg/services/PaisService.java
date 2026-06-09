package com.postgres.demopg.services;

import com.postgres.demopg.models.Pais;
import java.util.List;

public interface PaisService {
    List<Pais> obtenerTodosLosPaises();
}