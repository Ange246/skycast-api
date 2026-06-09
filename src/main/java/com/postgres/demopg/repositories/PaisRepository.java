	package com.postgres.demopg.repositories;

import com.postgres.demopg.models.Pais;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaisRepository extends JpaRepository<Pais, Long> {
    // Hereda de JPA todas las consultas automáticas a Supabase
}
