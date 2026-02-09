package ec.gob.sri.movil.core.remote;

import ec.gob.sri.movil.core.common.Nodo;
import org.springframework.remoting.rmi.RmiProxyFactoryBean;

import javax.enterprise.inject.Instance;
import javax.enterprise.inject.New;
import javax.inject.Inject;

public class ServicioRmiProxyFactory<T> implements ServicioRmiProxy<T> {

    private static final String PROTOCOLO_RMI = "rmi://";
    private static final String SEPARADOR = "/";

    @Inject
    @New
    private Instance<RmiProxyFactoryBean> rmiProxyFactoryBeans;

    @Override
    public RmiProxyFactoryBean nuevo(final Nodo nodo, final Class<T> servicioClass) {
        final RmiProxyFactoryBean rmiProxyFactoryBean = rmiProxyFactoryBeans.get();
        rmiProxyFactoryBean.setServiceUrl(PROTOCOLO_RMI + nodo + SEPARADOR + servicioClass.getSimpleName());
        rmiProxyFactoryBean.setServiceInterface(servicioClass);
        rmiProxyFactoryBean.setRefreshStubOnConnectFailure(true);
        rmiProxyFactoryBean.afterPropertiesSet();
        return rmiProxyFactoryBean;
    }
}
