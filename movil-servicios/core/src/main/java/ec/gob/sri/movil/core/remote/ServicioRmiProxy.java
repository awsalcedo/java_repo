package ec.gob.sri.movil.core.remote;

import ec.gob.sri.movil.core.common.Nodo;
import org.springframework.remoting.rmi.RmiProxyFactoryBean;

public interface ServicioRmiProxy<T> {

    RmiProxyFactoryBean nuevo(Nodo nodo, Class<T> servicioClass);
}
