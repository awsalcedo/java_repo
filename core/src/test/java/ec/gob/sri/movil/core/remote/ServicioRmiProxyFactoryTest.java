package ec.gob.sri.movil.core.remote;

import ec.gob.sri.movil.core.common.Nodo;
import ec.gov.sri.facturacion.comun.servicio.ServicioConsultas;
import ec.gov.sri.facturacion.comun.servicio.ServicioContribuyente;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.remoting.rmi.RmiProxyFactoryBean;

import javax.enterprise.inject.Instance;

import static org.mockito.Mockito.when;

public class ServicioRmiProxyFactoryTest {

    @SuppressWarnings("PMD.AvoidUsingHardCodedIP")
    private final static Nodo NODO = new Nodo("127.0.0.2", 2099);
    private final static String URL_SERVICIO_CONTRIBUYENTE = "rmi://" + NODO + "/ServicioContribuyente";
    private final static String URL_SERVICIO_CONSULTAS = "rmi://" + NODO + "/ServicioConsultas";

    @InjectMocks
    private ServicioRmiProxyFactory servicioRmiProxyFactory;
    @Mock
    private Instance<RmiProxyFactoryBean> rmiProxyFactoryBeans;
    @Mock
    private RmiProxyFactoryBean rmiProxyFactoryBean;

    @Before
    public void init() {
        MockitoAnnotations.initMocks(this);
        when(rmiProxyFactoryBeans.get()).thenReturn(rmiProxyFactoryBean);
    }

    @Test
    public void debeCrearUnNuevoRmiProxyParaServicioContribuyente() {
        final RmiProxyFactoryBean rmiProxy = servicioRmiProxyFactory.nuevo(NODO, ServicioContribuyente.class);
        Mockito.verify(rmiProxy, Mockito.times(1)).setServiceUrl(URL_SERVICIO_CONTRIBUYENTE);
        Mockito.verify(rmiProxy, Mockito.times(1)).setServiceInterface(ServicioContribuyente.class);
        Mockito.verify(rmiProxy, Mockito.times(1)).afterPropertiesSet();
    }

    @Test
    public void debeCrearUnNuevoRmiProxyParaServicioConsultas() {
        final RmiProxyFactoryBean rmiProxy = servicioRmiProxyFactory.nuevo(NODO, ServicioConsultas.class);
        Mockito.verify(rmiProxy, Mockito.times(1)).setServiceUrl(URL_SERVICIO_CONSULTAS);
        Mockito.verify(rmiProxy, Mockito.times(1)).setServiceInterface(ServicioConsultas.class);
        Mockito.verify(rmiProxy, Mockito.times(1)).afterPropertiesSet();
    }
}
