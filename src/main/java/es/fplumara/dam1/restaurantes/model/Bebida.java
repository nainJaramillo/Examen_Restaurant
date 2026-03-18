package es.fplumara.dam1.restaurantes.model;

public class Bebida extends ElementoCarta{
    private boolean alcoholica;
    private int volumenMl;

    public Bebida(String codigo, String nombre, String restaurante, double precioBase, boolean alcoholica, int volumenMl) {
        super(codigo, nombre, restaurante, precioBase);
        this.alcoholica = alcoholica;
        this.volumenMl = volumenMl;
    }

    public boolean isAlcoholica() {
        return alcoholica;
    }

    public void setAlcoholica(boolean alcoholica) {
        this.alcoholica = alcoholica;
    }

    public int getVolumenMl() {
        return volumenMl;
    }

    public void setVolumenMl(int volumenMl) {
        this.volumenMl = volumenMl;
    }
}
