package es.fplumara.dam1.restaurantes.model;

import java.util.Set;

public class Postre extends ElementoCarta implements Alergenico {
    private boolean servidoFrio;
    private Set<Alergeno> alergenos;

    public Postre(String codigo, String nombre, String restaurante, double precioBase, boolean servidoFrio, Set<Alergeno> alergenos) {
        super(codigo, nombre, restaurante, precioBase);
        this.servidoFrio = servidoFrio;
        this.alergenos = alergenos;
    }

    public boolean isServidoFrio() {
        return servidoFrio;
    }

    public void setServidoFrio(boolean servidoFrio) {
        this.servidoFrio = servidoFrio;
    }

    public Set<Alergeno> getAlergenos() {
        return alergenos;
    }

    @Override
    public boolean contieneAlergeno(Enum alergenos) {
        return false;
    }

    public void setAlergenos(Set<Alergeno> alergenos) {
        this.alergenos = alergenos;
    }
}
