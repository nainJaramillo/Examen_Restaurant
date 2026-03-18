package es.fplumara.dam1.restaurantes.app;


import es.fplumara.dam1.restaurantes.io.ElementoCartaCsvReader;
import es.fplumara.dam1.restaurantes.io.ElementoCartaCsvRow;
import es.fplumara.dam1.restaurantes.io.PlatoEstrellaCsvRow;
import es.fplumara.dam1.restaurantes.io.PlatoEstrellaCsvWriter;
import es.fplumara.dam1.restaurantes.model.*;
import es.fplumara.dam1.restaurantes.repository.DegustacionRepository;
import es.fplumara.dam1.restaurantes.repository.ElementoCartaRepository;
import es.fplumara.dam1.restaurantes.repository.impl.DegustacionRepositoryImpl;
import es.fplumara.dam1.restaurantes.repository.impl.ElementoCartaRepositoryImpl;
import es.fplumara.dam1.restaurantes.service.MuestraService;
import es.fplumara.dam1.restaurantes.service.MuestraServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Main {

    public static void main(String[] args) throws Exception {

        // ============================================================
        // 0) RUTAS DE ENTRADA/SALIDA (no hace falta menú)
        // ============================================================
        // - Ajusta las rutas si en tu proyecto están en otra carpeta.
        // - Debes tener:
        //   - elementos.csv
        //   - degustaciones.csv
        //   - recomendaciones.csv


        // ============================================================
        // 1) CREAR REPOSITORIOS (implementaciones concretas con Map)
        // ============================================================
        // - Crea aquí las implementaciones concretas de:
        //   - ElementoCartaRepository
        //   - DegustacionRepository
        ElementoCartaRepository elementoCartaRepository= new ElementoCartaRepositoryImpl();
        DegustacionRepository degustacionRepository= new DegustacionRepositoryImpl();

        // ============================================================
        // 2) CREAR EL SERVICE (pasando repositorios en el constructor)
        // ============================================================
        // - Crea aquí la implementación de MuestraService
        // - Debes pasarle los repositorios creados en el paso anterior

        MuestraService muestraService= new MuestraServiceImpl(elementoCartaRepository, degustacionRepository);
        // ============================================================
        // 3) LEER CSV DE ELEMENTOS DE CARTA (te lo damos hecho en el paquete io)
        // ============================================================
        // - El reader devuelve DTOs/records (ElementoCartaCsvRow).
        // - TU TRABAJO AQUÍ: transformar cada fila a tu MODELO de dominio:
        //   - Si tipo = ENTRANTE -> crear Entrante(...)
        //   - Si tipo = PRINCIPAL -> crear Principal(...)
        //   - Si tipo = POSTRE -> crear Postre(...)
        //   - Si tipo = BEBIDA -> crear Bebida(...)
        // - Pista:
        //   - los alérgenos vienen en un String separado por "|"
        //   - tendrás que convertir ese texto a un Set<Alergeno>
        // - Después, dar de alta cada elemento con:
        //   service.altaElemento(...)

        ElementoCartaCsvReader elementoCartaCsvReader= new ElementoCartaCsvReader();
        //List<ElementoCartaCsvRow> elementoCartaCsv= elementoCartaCsvReader.read("data/elemntos.csv");
        //List<Entrante> entranteList= new ArrayList<>();
        //List<Principal> principalList= new ArrayList<>();
        //List<Postre> postreList= new ArrayList<>();
        //List<Bebida> bebidaList= new ArrayList<>();

        // ============================================================
        // 4) LEER CSV DE DEGUSTACIONES
        // ============================================================
        // - El reader devuelve DegustacionCsvRow con:
        //   - unidades ya parseadas a int
        //   - valoracion ya parseada a double
        // - TU TRABAJO AQUÍ: transformar cada fila a tu entidad Degustacion
        //   del dominio
        // - Después, anotar cada degustación con:
        //   service.anotarDegustacion(...)


        // ============================================================
        // 5) MOSTRAR RESULTADOS POR CONSOLA
        // ============================================================

        // 5.1) Set con nombres de restaurantes
        // - Llama al método service.restaurantes()
        // - Muestra por consola el conjunto resultante


        // 5.2) Lista de recomendaciones (platos estrella)
        // - Llama al método service.recomendaciones()
        // - Muestra por consola la lista ordenada de PlatoEstrella

        List<PlatoEstrella> platoEstrellas=new ArrayList<>();
        // 5.3) Consulta de productos con un alérgeno de un restaurante
        // - Llama al método:
        //   service.productosConAlergenoDeRestaurante(...)
        // - Puedes probar, por ejemplo, con un restaurante concreto
        //   y un alérgeno como GLUTEN
        // - Muestra por consola los productos obtenidos


        // ============================================================
        // 6) ESCRIBIR recomendaciones.csv
        // ============================================================
        // - TU TRABAJO AQUÍ: transformar tu lista de PlatoEstrella
        //   a PlatoEstrellaCsvRow
        // - Después, usar PlatoEstrellaCsvWriter para escribirlo a disco
        List<PlatoEstrellaCsvRow> platoEstrellaCsvRows= new ArrayList<>();
        for (PlatoEstrella p: platoEstrellas){
            platoEstrellaCsvRows.add(new PlatoEstrellaCsvRow(p.getRestaurante(),p.getCodigoElemento(),p.getNombreElemento(),p.getTipoElemento(), p.getPopularidad(), p.getMesasDistintas()));
        }
        PlatoEstrellaCsvWriter platoEstrellaCsvWriter= new PlatoEstrellaCsvWriter();
        platoEstrellaCsvWriter.write("data/platoestrella.csv", platoEstrellaCsvRows);
    }
}
