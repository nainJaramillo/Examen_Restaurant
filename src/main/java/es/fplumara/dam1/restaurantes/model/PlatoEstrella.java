package es.fplumara.dam1.restaurantes.model;

public class PlatoEstrella {
    private String restaurante;
    private String codigoElemento;
    private String nombreElemento;
    private String tipoElemento;
    private double popularidad;
    private int mesasDistintas;

    public PlatoEstrella(String restaurante, String codigoElemento, String nombreElemento, String tipoElemento, double popularidad, int mesasDistintas) {
        this.restaurante = restaurante;
        this.codigoElemento = codigoElemento;
        this.nombreElemento = nombreElemento;
        this.tipoElemento = tipoElemento;
        this.popularidad = popularidad;
        this.mesasDistintas = mesasDistintas;
    }

    public String getRestaurante() {
        return restaurante;
    }

    public void setRestaurante(String restaurante) {
        this.restaurante = restaurante;
    }

    public String getCodigoElemento() {
        return codigoElemento;
    }

    public void setCodigoElemento(String codigoElemento) {
        this.codigoElemento = codigoElemento;
    }

    public String getNombreElemento() {
        return nombreElemento;
    }

    public void setNombreElemento(String nombreElemento) {
        this.nombreElemento = nombreElemento;
    }

    public String getTipoElemento() {
        return tipoElemento;
    }

    public void setTipoElemento(String tipoElemento) {
        this.tipoElemento = tipoElemento;
    }

    public double getPopularidad() {
        return popularidad;
    }

    public void setPopularidad(double popularidad) {
        this.popularidad = popularidad;
    }

    public int getMesasDistintas() {
        return mesasDistintas;
    }

    public void setMesasDistintas(int mesasDistintas) {
        this.mesasDistintas = mesasDistintas;
    }
}
