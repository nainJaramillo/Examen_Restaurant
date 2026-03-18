package es.fplumara.dam1.restaurantes.service;

import es.fplumara.dam1.restaurantes.exceptions.ElementoDuplicadoException;
import es.fplumara.dam1.restaurantes.exceptions.ElementoNoDisponibleException;
import es.fplumara.dam1.restaurantes.exceptions.ReglaCartaException;
import es.fplumara.dam1.restaurantes.model.*;
import es.fplumara.dam1.restaurantes.repository.DegustacionRepository;
import es.fplumara.dam1.restaurantes.repository.ElementoCartaRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class MuestraServiceImpl implements MuestraService{
    private final ElementoCartaRepository elementoCartaRepository;
    private final DegustacionRepository degustacionRepository;

    public MuestraServiceImpl(ElementoCartaRepository elementoCartaRepository, DegustacionRepository degustacionRepository) {
        this.elementoCartaRepository = elementoCartaRepository;
        this.degustacionRepository = degustacionRepository;
    }

    @Override
    public void altaElemento(ElementoCarta elemento) {
        if (elemento== null){
            throw new IllegalArgumentException("Null");
        }
        if (elemento.getCodigo()== null|| elemento.getCodigo().isBlank()){
            throw new IllegalArgumentException("Null/Vacio");
        }
        if (elemento.getNombre()== null || elemento.getNombre().isBlank()){
            throw new IllegalArgumentException("Null/Vacio");
        }
        if (elemento.getRestaurante()== null || elemento.getRestaurante().isBlank()){
            throw new IllegalArgumentException("Null/Vacio");
        }
        if (elemento.getPrecioBase() <= 0){
            throw new IllegalArgumentException("Null");
        }
        Optional<ElementoCarta> elementoCarta = elementoCartaRepository.buscarPorCodigo(elemento.getCodigo());
        if (elementoCarta.isPresent()){
            throw new ElementoDuplicadoException("Ya existe");
        }
    }

    @Override
    public void anotarDegustacion(Degustacion degustacion) {
        if (degustacion== null){
            throw new IllegalArgumentException("Null");
        }
        if (degustacion.getId()== null || degustacion.getId().isBlank()
        || degustacion.getIdMesa()== null || degustacion.getIdMesa().isBlank() ||
            degustacion.getCodigoElemento()== null || degustacion.getCodigoElemento().isBlank()){
            throw new IllegalArgumentException("Null/Vacio");
        }
        if (degustacion.getUnidades() <1 || degustacion.getUnidades()> 6){
            throw new IllegalArgumentException("nn");
        }
        if (degustacion.getValoracion() < 1.0 || degustacion.getValoracion() > 5.0){
            throw new IllegalArgumentException("nnn");
        }
        if (degustacionRepository.buscarPorId(degustacion.getId()).isPresent()){
            throw new ElementoDuplicadoException("ya existe");
        }
        if (degustacionRepository.buscarPorElemento(degustacion.getCodigoElemento()).isEmpty()){
            throw new ElementoNoDisponibleException("gfwgwrg");
        }
        if (degustacionRepository.existeDegustacionDeMesaParaElemento(degustacion.getIdMesa(), degustacion.getCodigoElemento())){
            throw new ReglaCartaException("svfswws");
        }
        degustacionRepository.alta(degustacion);
    }

    @Override
    public List<PlatoEstrella> recomendaciones() {
        List<ElementoCarta> elementoCartas= elementoCartaRepository.obtenerTodos();
        List<Degustacion> degustacions= new ArrayList<>();
        for (ElementoCarta d: elementoCartaRepository.obtenerTodos()){
            double puntosBaseTotal= elementoCartaRepository.obtenerTodos().stream().filter(elementoCarta -> elementoCarta.getCodigo().equalsIgnoreCase(elementoCarta.getCodigo())).mapToDouble(ElementoCarta::getPrecioBase).sum();
            if (puntosBaseTotal > 0){

            }
        }
        return List.of();
    }

    @Override
    public Set<String> restaurantes() {
        return elementoCartaRepository.obtenerTodos().stream().map(ElementoCarta::getRestaurante).collect(Collectors.toSet());

    }
    @Override
    public List<ElementoCarta> productosConAlergenoDeRestaurante(String restaurante, Alergeno alergeno) {
        return List.of();
    }
}
