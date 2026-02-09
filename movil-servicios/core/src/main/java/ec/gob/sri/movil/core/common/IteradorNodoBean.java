package ec.gob.sri.movil.core.common;

import com.google.common.base.Optional;
import com.google.common.collect.Iterables;

import ec.gov.sri.parametroambiente.model.ParametroAmbiente;
import ec.gov.sri.parametroambiente.service.ParametroAmbienteService;

import javax.annotation.PostConstruct;
import javax.ejb.*;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

import static java.lang.String.format;
import static java.util.logging.Level.FINE;
import static java.util.logging.Level.WARNING;

@Singleton
@Startup
@TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
public class IteradorNodoBean implements NodoIterable {

    private static final Logger LOGGER = Logger.getLogger(IteradorNodoBean.class.getName());
    private static final String CODIGO_APLICACION_MOVIL = "MOV";
    private static final String SEPARADOR_IP_PUERTO = ":";

    @EJB(lookup = "java:global/genParametroAmbiente/ParametroAmbienteServiceBean")
    private ParametroAmbienteService parametroAmbienteService;

    final ConcurrentHashMap<Sistema, Iterator<Nodo>> nodosPorSistema = new ConcurrentHashMap<Sistema, Iterator<Nodo>>();

    @PostConstruct
    @Schedule(minute = "*/15", hour = "*", persistent = false)
    void cargarNodos() {
        LOGGER.log(FINE, "Iniciando carga de Nodos...");
        final List<ParametroAmbiente> parametros = parametroAmbienteService.obtenerParametrosAmbientePorAplicacion(CODIGO_APLICACION_MOVIL);
        if (parametros == null || parametros.isEmpty()) {
            LOGGER.log(WARNING, "No se encontraron Nodos.");
            return;
        }
        final Map<Sistema, List<Nodo>> nuevosNodosPorSistema = convertirParametrosEnNodosPorSistema(parametros);
        registrarNodosPorSistema(nuevosNodosPorSistema);
    }

    private Map<Sistema, List<Nodo>> convertirParametrosEnNodosPorSistema(final List<ParametroAmbiente> parametros) {
        final ConcurrentHashMap<Sistema, List<Nodo>> listaNodosPorSistema = new ConcurrentHashMap<Sistema, List<Nodo>>();
        for (final ParametroAmbiente parametroAmbiente : parametros) {
            final String nombreParametro = parametroAmbiente.getNombreParametro();
            for (final Sistema sistema : Sistema.values()) {
                if (nombreParametro.contains(sistema.name())) {
                    final Nodo nodo = crearNodo(parametroAmbiente.getValor());
                    agregarNodoAlSistema(nodo, sistema, listaNodosPorSistema);
                    break;
                }
            }
        }
        return listaNodosPorSistema;
    }

    private Nodo crearNodo(final String valorParametro) {
        final String[] datosConexionNodo = valorParametro.split(SEPARADOR_IP_PUERTO);
        final String direccionIp = datosConexionNodo[0];
        final int puerto = Integer.parseInt(datosConexionNodo[1]);
        return new Nodo(direccionIp, puerto);
    }

    private void agregarNodoAlSistema(final Nodo nodo, final Sistema sistema, final Map<Sistema, List<Nodo>> nodosPorSistema) {
        if (!nodosPorSistema.containsKey(sistema)) {
            nodosPorSistema.put(sistema, new ArrayList<Nodo>());
        }
        final List<Nodo> nodosDelSistema = nodosPorSistema.get(sistema);
        if (!nodosDelSistema.contains(nodo)) {
            nodosDelSistema.add(nodo);
        }
    }

    private void registrarNodosPorSistema(final Map<Sistema, List<Nodo>> nuevosNodosPorSistema) {
        synchronized (this) {
            nodosPorSistema.clear();
            LOGGER.log(FINE, "Creando CACHE de Nodos...");
            for (Map.Entry<Sistema, List<Nodo>> nodosDelSistema : nuevosNodosPorSistema.entrySet()) {
                final Iterable<Nodo> listaCircularDeNodos = Iterables.cycle(nodosDelSistema.getValue());
                nodosPorSistema.put(nodosDelSistema.getKey(), listaCircularDeNodos.iterator());
                LOGGER.log(FINE, format("Se agrego a CACHE[%s] los Nodo: %s", nodosDelSistema.getKey(), nodosDelSistema.getValue()));
            }
        }
    }

    @Override
    public Optional<Nodo> siguienteNodoPara(final Sistema sistema) {
        if (nodosPorSistema.containsKey(sistema)) {
            final Iterator<Nodo> nodosDelSistema = nodosPorSistema.get(sistema);
            if (nodosDelSistema.hasNext()) {
                return Optional.fromNullable(nodosDelSistema.next());
            }
        }
        return Optional.absent();
    }
}
