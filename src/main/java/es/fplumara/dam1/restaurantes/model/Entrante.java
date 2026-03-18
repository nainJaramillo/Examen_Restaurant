package es.fplumara.dam1.restaurantes.model;

import java.util.Set;

public class Entrante extends PlatoComida implements Alergenico {
    private boolean compartible;
    private Set<Alergeno> alergenos;

    public Entrante(int tiempoPreparacion, boolean compartible, Set<Alergeno> alergenos) {
        super(tiempoPreparacion);
        this.compartible = compartible;
        this.alergenos = alergenos;
    }

    public boolean isCompartible() {
        return compartible;
    }

    public void setCompartible(boolean compartible) {
        this.compartible = compartible;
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
