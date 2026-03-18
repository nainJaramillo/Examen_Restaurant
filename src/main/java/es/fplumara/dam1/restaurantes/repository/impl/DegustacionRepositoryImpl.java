package es.fplumara.dam1.restaurantes.repository.impl;

import es.fplumara.dam1.restaurantes.model.Degustacion;
import es.fplumara.dam1.restaurantes.repository.DegustacionRepository;

import java.util.*;

public class DegustacionRepositoryImpl implements DegustacionRepository {
    private Map<String, Degustacion> datos= new HashMap<>();
    @Override
    public void alta(Degustacion degustacion) {
        datos.put(degustacion.getId(), degustacion);
    }

    @Override
    public boolean yaExiste(String id) {
        return datos.values().stream().anyMatch
                (degustacion -> degustacion.getId().equalsIgnoreCase(id));
    }

    @Override
    public List<Degustacion> obtenerTodas() {
        return new ArrayList<>(datos.values());
    }

    @Override
    public Optional<Degustacion> buscarPorId(String id) {
        return Optional.ofNullable(datos.get(id));
    }

    @Override
    public List<Degustacion> buscarPorMesa(String idMesa) {
        return datos.values().stream().filter(degustacion -> degustacion.getId()
                .equalsIgnoreCase(idMesa)).toList();
    }

    @Override
    public List<Degustacion> buscarPorElemento(String codigoElemento) {
        return datos.values().stream().filter(degustacion -> degustacion.getCodigoElemento().equalsIgnoreCase(codigoElemento)).toList();
    }

    @Override
    public boolean existeDegustacionDeMesaParaElemento(String idMesa, String codigoElemento) {
        return datos.values().stream().anyMatch(degustacion -> degustacion.getIdMesa().equalsIgnoreCase(idMesa)
                && degustacion.getCodigoElemento().equalsIgnoreCase(codigoElemento));
    }
}
