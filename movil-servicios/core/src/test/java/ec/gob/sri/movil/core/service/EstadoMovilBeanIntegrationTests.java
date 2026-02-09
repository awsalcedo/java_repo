package ec.gob.sri.movil.core.service;

import ec.gob.sri.movil.api.excepcion.EntidadYaExisteException;
import ec.gob.sri.movil.api.excepcion.NoResultadosException;
import ec.gob.sri.movil.api.general.EstadoConsulta;
import ec.gob.sri.movil.api.general.EstadoSistema;
import ec.gob.sri.movil.core.common.Rendimiento;
import ec.gob.sri.movil.core.util.LibreriaResolver;
import ec.gob.sri.movil.persistencia.BaseDatosProducer;
import ec.gob.sri.movil.persistencia.BasePit;
import ec.gob.sri.movil.persistencia.dao.BaseCrudStore;
import ec.gob.sri.movil.persistencia.dao.ConsultaMovilStore;
import ec.gob.sri.movil.persistencia.dao.CrudStore;
import ec.gob.sri.movil.persistencia.dao.EstadoSistemaMovilStore;
import ec.gob.sri.movil.persistencia.entidad.*;
import org.jboss.arquillian.container.test.api.Deployment;
import org.jboss.arquillian.junit.Arquillian;
import org.jboss.shrinkwrap.api.ShrinkWrap;
import org.jboss.shrinkwrap.api.asset.EmptyAsset;
import org.jboss.shrinkwrap.api.spec.JavaArchive;
import org.jboss.shrinkwrap.api.spec.WebArchive;
import org.junit.Test;
import org.junit.runner.RunWith;

import javax.inject.Inject;
import java.util.List;
import java.util.logging.Logger;

import static java.util.logging.Level.FINE;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.junit.Assert.assertThat;

@SuppressWarnings({"PMD.ExcessiveImports", "PMD.CouplingBetweenObjects"})
@RunWith(Arquillian.class)
public class EstadoMovilBeanIntegrationTests {

    private static final Logger LOGGER = Logger.getLogger(EstadoMovilBeanIntegrationTests.class.getName());

    @Inject
    private EstadoMovilBean estadoMovilBean;

    @Deployment
    public static WebArchive desplegarAplicacion() {
        final JavaArchive movilServiciosCore = ShrinkWrap.create(JavaArchive.class, "movil-servicios-core.jar")
                .addClasses(EstadoMovilBean.class,
                        ConsultaMovilStore.class,
                        EstadoSistemaMovilStore.class,
                        BaseDatosProducer.class,
                        BasePit.class,
                        CrudStore.class,
                        BaseCrudStore.class,
                        EstadoSistemaMovil.class,
                        EstadoSistemaMovil_.class,
                        EstadoConsultaMovil.class,
                        EstadoConsultaMovil_.class,
                        ConsultaMovil.class,
                        ConsultaMovil_.class)
                .addClasses(
                        Rendimiento.class
                )
                .addAsManifestResource("pitpu-persistence.xml", "persistence.xml")
                .addAsManifestResource(EmptyAsset.INSTANCE, "beans.xml");
        final WebArchive movilServiciosWar = ShrinkWrap.create(WebArchive.class, "movil-servicios-core.war")
                .addClasses(
                        EstadoSistema.class,
                        EstadoConsulta.class,
                        NoResultadosException.class,
                        EntidadYaExisteException.class)
                .addAsLibrary(movilServiciosCore)
                .addAsLibrary(LibreriaResolver.guava()[0])
                .addAsWebInfResource(EmptyAsset.INSTANCE, "beans.xml")
                .addAsWebInfResource("common-jboss-deployment-structure.xml", "jboss-deployment-structure.xml");
        LOGGER.log(FINE, movilServiciosWar.toString(true));
        return movilServiciosWar;
    }

    @Test
    public void debeObtenerEstadoSistema() {
        final EstadoSistema estadoSistema = estadoMovilBean.obtenerEstadoSistema();
        LOGGER.log(FINE, estadoSistema.toString());
        assertThat(estadoSistema, is(notNullValue()));
    }

    @Test
    public void debeObtenerEstadoConsultas() {
        final List<EstadoConsulta> estadoConsultas = estadoMovilBean.obtenerEstadoConsultas();
        LOGGER.log(FINE, estadoConsultas.toString());
        assertThat(estadoConsultas.size(), is(7));
        assertThat(estadoConsultas.get(0).getMensajeSecundario(),
                is("Aproveche los beneficios de la Ley Orgánica de Remisión.  Pague sus obligaciones vencidas sin intereses, multas y recargos tributarios hasta el 28 de julio. "));
    }
}