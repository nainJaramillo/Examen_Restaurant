package es.fplumara.dam1.restaurantes.model;

public class Degustacion {
    private String id;
    private String idMesa;
    private String codigoElemento;
    private int unidades;
    private double valoracion;

    public Degustacion(String id, String idMesa, String codigoElemento, int unidades, double valoracion) {
        this.id = id;
        this.idMesa = idMesa;
        this.codigoElemento = codigoElemento;
        this.unidades = unidades;
        this.valoracion = valoracion;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIdMesa() {
        return idMesa;
    }

    public void setIdMesa(String idMesa) {
        this.idMesa = idMesa;
    }

    public String getCodigoElemento() {
        return codigoElemento;
    }

    public void setCodigoElemento(String codigoElemento) {
        this.codigoElemento = codigoElemento;
    }

    public int getUnidades() {
        return unidades;
    }

    public void setUnidades(int unidades) {
        this.unidades = unidades;
    }

    public double getValoracion() {
        return valoracion;
    }

    public void setValoracion(double valoracion) {
        this.valoracion = valoracion;
    }

    public double getPuntuacionBase(){
        return unidades*valoracion;
    }
}
