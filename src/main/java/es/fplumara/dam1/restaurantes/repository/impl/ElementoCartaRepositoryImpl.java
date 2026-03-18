package es.fplumara.dam1.restaurantes.repository.impl;

import es.fplumara.dam1.restaurantes.model.ElementoCarta;
import es.fplumara.dam1.restaurantes.repository.ElementoCartaRepository;

import java.util.*;

public class ElementoCartaRepositoryImpl implements ElementoCartaRepository {
    private Map<String, ElementoCarta> datos= new HashMap<>();
    @Override
    public void alta(ElementoCarta elemento) {
        datos.put(elemento.getCodigo(), elemento);
    }

    @Override
    public boolean yaExiste(String codigo) {
        return datos.values().stream().anyMatch
                (elemento -> elemento.getCodigo().equalsIgnoreCase(codigo));
    }

    @Override
    public List<ElementoCarta> obtenerTodos() {

        return new ArrayList<>(datos.values());
    }

    @Override
    public Optional<ElementoCarta> buscarPorCodigo(String codigo) {

        return Optional.ofNullable(datos.get(codigo));
    }

    @Override
    public List<ElementoCarta> buscarPorRestaurante(String restaurante) {
        return datos.values().stream().filter(elementos -> elementos.getRestaurante().equalsIgnoreCase(restaurante)).toList();
    }
}
