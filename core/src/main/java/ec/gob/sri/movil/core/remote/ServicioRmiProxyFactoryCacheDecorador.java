package ec.gob.sri.movil.core.remote;

import static java.lang.String.format;
import static java.util.logging.Level.FINE;

import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

import javax.decorator.Decorator;
import javax.decorator.Delegate;
import javax.inject.Inject;

import org.springframework.remoting.rmi.RmiProxyFactoryBean;

import ec.gob.sri.movil.core.common.Nodo;

@Decorator
public abstract class ServicioRmiProxyFactoryCacheDecorador<T> implements ServicioRmiProxy<T> {

    private static final Logger LOGGER = Logger.getLogger(ServicioRmiProxyFactoryCacheDecorador.class.getName());
    
    final ConcurrentHashMap<Nodo, RmiProxyFactoryBean> cache = new ConcurrentHashMap<Nodo, RmiProxyFactoryBean>();
    
    @Inject
    @Delegate
    private ServicioRmiProxy<T> servicioRmiProxy;

    @Override
    public RmiProxyFactoryBean nuevo(final Nodo nodo, final Class<T> servicioClass) {
        final RmiProxyFactoryBean rmiProxyFactoryBean = cache.get(nodo);
        if (rmiProxyFactoryBean == null) {
            return agregarProxySiNoExiste(nodo, servicioClass);
        }
        LOGGER.log(FINE, format("{%s} Retornando RmiProxyFactoryBean desde cache ['%s', '%s']", this, nodo, servicioClass));
        return rmiProxyFactoryBean;
    }

    private RmiProxyFactoryBean agregarProxySiNoExiste(final Nodo nodo, final Class<T> servicioClass) {
        synchronized (this) {
            if (cache.containsKey(nodo)) {
                return cache.get(nodo);
            }
            final RmiProxyFactoryBean rmiProxyFactoryBean = servicioRmiProxy.nuevo(nodo, servicioClass);
            LOGGER.log(FINE, format("Agregando RmiProxyFactoryBean a cache ['%s', '%s']", nodo, servicioClass));
            cache.put(nodo, rmiProxyFactoryBean);
            return cache.get(nodo);
        }
    }
}
