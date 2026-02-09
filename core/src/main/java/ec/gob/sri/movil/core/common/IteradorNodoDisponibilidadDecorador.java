package ec.gob.sri.movil.core.common;

import com.google.common.base.Optional;

import javax.decorator.Decorator;
import javax.decorator.Delegate;
import javax.inject.Inject;
import java.util.logging.Logger;

import static java.lang.String.format;
import static java.util.logging.Level.INFO;
import static java.util.logging.Level.WARNING;

@Decorator
public abstract class IteradorNodoDisponibilidadDecorador implements NodoIterable {

    private static final Logger LOGGER = Logger.getLogger(IteradorNodoDisponibilidadDecorador.class.getName());
    private static final int TIMEOUT = 500;
    private static final int LIMITE_ITERACIONES = 8;

    @Inject
    @Delegate
    private NodoIterable nodoIterable;
    @Inject
    private NodoDisponibilidad nodoDisponibilidad;

    @Override
    public Optional<Nodo> siguienteNodoPara(final Sistema sistema) {
        LOGGER.log(INFO, format("Obteniendo Nodo para '%s'", sistema));
        Optional<Nodo> nodoActualOpcional = nodoIterable.siguienteNodoPara(sistema);
        if (nodoActualOpcional.isPresent()) {
            int secuencia = 1;
            final Optional<Nodo> primerNodo = nodoActualOpcional;
            do {
                LOGGER.log(INFO, format("Validando disponibilidad para Nodo '%s'", nodoActualOpcional.get()));
                if (estaDisponible(nodoActualOpcional.get())) {
                    LOGGER.log(INFO, format("Nodo disponible encontrado [%s]", nodoActualOpcional.get()));
                    return nodoActualOpcional;
                }
                nodoActualOpcional = nodoIterable.siguienteNodoPara(sistema);
                ++secuencia;
            } while (!primerNodo.equals(nodoActualOpcional) && secuencia < LIMITE_ITERACIONES);
            LOGGER.log(WARNING, "No se encontraron Nodos disponibles.");
        }
        return Optional.absent();
    }

    private boolean estaDisponible(final Nodo nodo) {
        return nodoDisponibilidad.disponibilidad(nodo.getDireccionIp(), nodo.getPuerto(), TIMEOUT);
    }
}
