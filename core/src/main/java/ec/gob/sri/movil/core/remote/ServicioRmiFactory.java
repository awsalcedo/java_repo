package ec.gob.sri.movil.core.remote;

import com.google.common.base.Optional;
import ec.gob.sri.movil.core.common.Nodo;
import ec.gob.sri.movil.core.common.NodoIterable;
import ec.gob.sri.movil.core.common.Sistema;
import ec.gob.sri.movil.core.exception.NodoNoEspecificadoException;
import ec.gob.sri.movil.core.exception.ServicioRemotoNoDisponibleException;
import org.springframework.remoting.rmi.RmiProxyFactoryBean;

import javax.inject.Inject;
import java.util.logging.Logger;

import static java.lang.String.format;
import static java.util.logging.Level.FINE;

public class ServicioRmiFactory<T> {

    private static final Logger LOGGER = Logger.getLogger(ServicioRmiFactory.class.getName());
    @Inject
    private NodoIterable nodoIterable;
    @Inject
    private ServicioRmiProxy<T> servicioRmiProxy;

    public T crear(final Class<T> claseServicio, final Sistema sistema) {
        final Optional<Nodo> nodoOpcional = nodoIterable.siguienteNodoPara(sistema);
        if (nodoOpcional.isPresent()) {
            final Nodo nodo = nodoOpcional.get();
            LOGGER.log(FINE, format("Usando nodo '%s' para el sistema '%s'", nodo, sistema));
            final RmiProxyFactoryBean rmiProxyFactoryBean = servicioRmiProxy.nuevo(nodo, claseServicio);
            final Object objeto = rmiProxyFactoryBean.getObject();
            if (null == objeto) {
                throw new ServicioRemotoNoDisponibleException(
                        format("No fue posible obtener el servicio %s desde el nodo %s[%s]", claseServicio.getName(), sistema, nodo));
            }
            return claseServicio.cast(objeto);
        } else {
            throw new NodoNoEspecificadoException(format("No se encontro nodo para el sistema %s", sistema));
        }
    }
}
