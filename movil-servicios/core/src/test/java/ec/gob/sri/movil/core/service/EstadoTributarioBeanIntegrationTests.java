package ec.gob.sri.movil.core.service;

import ec.gob.sri.movil.api.facturacion.EstadoTributario;
import ec.gob.sri.movil.api.facturacion.Obligacion;
import ec.gob.sri.movil.core.ServicioRmi;
import ec.gob.sri.movil.core.common.*;
import ec.gob.sri.movil.core.remote.*;
import ec.gob.sri.movil.core.remote.facturacion.ServicioConsultasProducer;
import ec.gob.sri.movil.core.remote.facturacion.ServicioContribuyenteProducer;
import ec.gob.sri.movil.core.util.LibreriaResolver;
import ec.gov.sri.admweb.exception.ExcepcionClaveIncorrecta;
import ec.gov.sri.admweb.exception.ExcepcionElementoNoEncontrado;
import ec.gov.sri.facturacion.comun.servicio.ServicioConsultas;
import ec.gov.sri.facturacion.comun.servicio.ServicioContribuyente;
import ec.gov.sri.ruc.ejb.entity.RucContadorValue;
import ec.gov.sri.ruc.ejb.entity.RucContribuyenteValue;
import ec.gov.sri.ruc.ejb.entity.RucRepresentanteLegalValue;
import ec.gov.sri.seguridad.internet.UsuarioInternet;
import org.jboss.arquillian.container.test.api.Deployment;
import org.jboss.arquillian.junit.Arquillian;
import org.jboss.shrinkwrap.api.ShrinkWrap;
import org.jboss.shrinkwrap.api.asset.EmptyAsset;
import org.jboss.shrinkwrap.api.spec.JavaArchive;
import org.jboss.shrinkwrap.api.spec.WebArchive;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;

import javax.inject.Inject;
import java.util.logging.Logger;

import static java.util.logging.Level.FINE;

@RunWith(Arquillian.class)
@SuppressWarnings("PMD.CouplingBetweenObjects")
public class EstadoTributarioBeanIntegrationTests {

    private static final Logger LOGGER = Logger.getLogger(EstadoTributarioBeanIntegrationTests.class.getName());
    private static final String RUC = "1800789487001";

    @Inject
    private EstadoTributarioBean estadoTributarioBean;

    @Deployment
    public static WebArchive desplegarAplicacion() {
        final JavaArchive movilServiciosCore = ShrinkWrap.create(JavaArchive.class, "movil-servicios-core.jar")
                .addClasses(EstadoTributarioBean.class,
                        EstadoTributario.class,
                        ServicioRmiProxy.class,
                        ServicioRmiProxyFactory.class,
                        ServicioRmiProxyFactoryCacheDecorador.class,
                        ServicioContribuyenteProducer.class,
                        ServicioConsultasProducer.class,
                        ServicioRmiFactory.class,
                        ServicioRmi.class)
                .addClasses(ServicioContribuyente.class,
                        ServicioConsultas.class)
                .addClasses(NodoIterable.class,
                        IteradorNodoBean.class,
                        IteradorNodoDisponibilidadDecorador.class,
                        NodoDisponibilidad.class,
                        Sistema.class,
                        Nodo.class)
                .addClass(Obligacion.class)
                .addAsManifestResource("common-beans.xml", "beans.xml");
        final WebArchive movilServiciosWar = ShrinkWrap.create(WebArchive.class, "movil-servicios-core.war")
                .addClasses(
                        UsuarioInternet.class,
                        RucContribuyenteValue.class,
                        RucContadorValue.class,
                        RucRepresentanteLegalValue.class,
                        ExcepcionElementoNoEncontrado.class,
                        ExcepcionClaveIncorrecta.class)
                .addAsLibrary(movilServiciosCore)
                .addAsLibrary(LibreriaResolver.sriFacturacionServicioClient())
                .addAsLibraries(LibreriaResolver.springContext())
                .addAsLibrary(LibreriaResolver.springRmiCompatibility())
                .addAsLibrary(LibreriaResolver.guava()[0])
                .addAsWebInfResource(EmptyAsset.INSTANCE, "beans.xml")
                .addAsWebInfResource("iterador-jboss-deployment-structure.xml", "jboss-deployment-structure.xml");
        LOGGER.log(FINE, movilServiciosWar.toString(true));
        return movilServiciosWar;
    }

    @Test
    public void debeObtenerEstadoTributario() {
        EstadoTributario estadoTributario = estadoTributarioBean.obtenerEstadoTributario(RUC);
        LOGGER.log(FINE, estadoTributario.toString());
        estadoTributario = estadoTributarioBean.obtenerEstadoTributario(RUC);
        LOGGER.log(FINE, estadoTributario.toString());
        estadoTributario = estadoTributarioBean.obtenerEstadoTributario(RUC);
        LOGGER.log(FINE, estadoTributario.toString());
        estadoTributario = estadoTributarioBean.obtenerEstadoTributario(RUC);
        LOGGER.log(FINE, estadoTributario.toString());
        Assert.assertNotNull(estadoTributario);
    }
}
