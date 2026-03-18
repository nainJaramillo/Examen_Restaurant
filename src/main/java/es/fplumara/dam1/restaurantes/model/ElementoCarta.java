package es.fplumara.dam1.restaurantes.model;

public abstract class ElementoCarta {
   private String codigo;
   private String nombre;
   private String restaurante;
   private double precioBase;

    public ElementoCarta(String codigo, String nombre, String restaurante, double precioBase) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.restaurante = restaurante;
        this.precioBase = precioBase;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRestaurante() {
        return restaurante;
    }

    public void setRestaurante(String restaurante) {
        this.restaurante = restaurante;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    public String getTipo(){
        return "";
    }
}
