package es.fplumara.dam1.restaurantes.model;

import java.util.Set;

public class Principal extends PlatoComida implements Alergenico {
    private String guarnicion;
    private Set<Alergeno> alergenos;

    public Principal(int tiempoPreparacion, String guarnicion, Set<Alergeno> alergenos) {
        super(tiempoPreparacion);
        this.guarnicion = guarnicion;
        this.alergenos = alergenos;
    }

    public String getGuarnicion() {
        return guarnicion;
    }

    public void setGuarnicion(String guarnicion) {
        this.guarnicion = guarnicion;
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
