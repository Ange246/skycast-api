package com.postgres.demopg.models;

import jakarta.persistence.*;

@Entity
@Table(name = "paises")
public class Pais {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    
    @Column(name = "codigo_pais")
    private String codigoPais;
    
    private Double temperatura;
    private String condicion;
    private Integer humedad;

    // Constructor vacío obligatorio para JPA
    public Pais() {}

    // Constructor completo
    public Pais(String nombre, String codigoPais, Double temperatura, String condicion, Integer humedad) {
        this.nombre = nombre;
        this.codigoPais = codigoPais;
        this.temperatura = temperatura;
        this.condicion = condicion;
        this.humedad = humedad;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getCodigoPais() { return codigoPais; }
    public void setCodigoPais(String codigoPais) { this.codigoPais = codigoPais; }
    
    public Double getTemperatura() { return temperatura; }
    public void setTemperatura(Double temperatura) { this.temperatura = temperatura; }
    
    public String getCondicion() { return condicion; }
    public void setCondicion(String condicion) { this.condicion = condicion; }
    
    public Integer getHumedad() { return humedad; }
    public void setHumedad(Integer humedad) { this.humedad = humedad; }
}
