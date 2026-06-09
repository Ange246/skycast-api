package com.postgres.demopg.models;

import java.util.List;

public class ClimaDTO {
    private String ciudad;
    private String pais;
    private int temperatura;
    private String descripcion;
    private String iconoUrl;
    private int humidity; // Clave para que machee con tu frontend de Flutter
    private double viento;
    private String recomendacion;
    private String colorHexadecimal;
    private List<HoraPronostico> pronosticoHoras;
    private List<DiaPronostico> pronosticoDias;

    // --- GETTERS & SETTERS GENERADOS ---
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }

    public int getTemperatura() { return temperatura; }
    public void setTemperatura(int temperatura) { this.temperatura = temperatura; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getIconoUrl() { return iconoUrl; }
    public void setIconoUrl(String iconoUrl) { this.iconoUrl = iconoUrl; }

    public int getHumidity() { return humidity; }
    public void setHumidity(int humidity) { this.humidity = humidity; }

    public double getViento() { return viento; }
    public void setViento(double viento) { this.viento = viento; }

    public String getRecomendacion() { return recomendacion; }
    public void setRecomendacion(String recomendacion) { this.recomendacion = recomendacion; }

    public String getColorHexadecimal() { return colorHexadecimal; }
    public void setColorHexadecimal(String colorHexadecimal) { this.colorHexadecimal = colorHexadecimal; }

    public List<HoraPronostico> getPronosticoHoras() { return pronosticoHoras; }
    public void setPronosticoHoras(List<HoraPronostico> pronosticoHoras) { this.pronosticoHoras = pronosticoHoras; }

    public List<DiaPronostico> getPronosticoDias() { return pronosticoDias; }
    public void setPronosticoDias(List<DiaPronostico> pronosticoDias) { this.pronosticoDias = pronosticoDias; }

    // --- SUBCLASES PARA EL PRONÓSTICO EXTENDIDO ---
    public static class HoraPronostico {
        private String hora;
        private int temp;
        private String iconoUrl;

        public HoraPronostico(String hora, int temp, String iconoUrl) {
            this.hora = hora;
            this.temp = temp;
            this.iconoUrl = iconoUrl;
        }

        public String getHora() { return hora; }
        public int getTemp() { return temp; }
        public String getIconoUrl() { return iconoUrl; }
    }

    public static class DiaPronostico {
        private String dia;
        private int tempMax;
        private String iconoUrl;

        public DiaPronostico(String dia, int tempMax, String iconoUrl) {
            this.dia = dia;
            this.tempMax = tempMax;
            this.iconoUrl = iconoUrl;
        }

        public String getDia() { return dia; }
        public int getTempMax() { return tempMax; }
        public String getIconoUrl() { return iconoUrl; }
    }
}