package ec.gob.sri.movil.persistencia.dao;

import ec.gob.sri.movil.api.enumeracion.Estado;
import ec.gob.sri.movil.api.excepcion.EntidadYaExisteException;
import ec.gob.sri.movil.api.excepcion.NoResultadosException;
import ec.gob.sri.movil.persistencia.BaseDatosProducer;
import ec.gob.sri.movil.persistencia.BasePit;
import ec.gob.sri.movil.persistencia.entidad.*;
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
import java.util.List;
import java.util.logging.Logger;

@RunWith(Arquillian.class)
public class AgenciaPortalStoreIntegrationTests {

    private static final Logger LOGGER = Logger.getLogger(AgenciaPortalStoreIntegrationTests.class.getName());

    @Inject
    AgenciaPortalStore agenciaPortalStore;

    @Deployment
    public static WebArchive desplegarAplicacion() {
        final JavaArchive movilServiciosPersistencia = ShrinkWrap.create(JavaArchive.class, "movil-servicios-persistencia.jar")
                .addClasses(
                        BaseDatosProducer.class,
                        BasePit.class,
                        CrudStore.class,
                        BaseCrudStore.class,
                        AgenciaPortalStore.class,
                        Estado.class,
                        AgenciaPortal.class,
                        CantonPortal.class,
                        ProvinciaPortal.class,
                        AgenciaPortal_.class,
                        CantonPortal_.class,
                        ProvinciaPortal_.class)
                .addAsManifestResource("pitpu-persistence.xml", "persistence.xml")
                .addAsManifestResource(EmptyAsset.INSTANCE, "beans.xml");
        final WebArchive movilServiciosWar = ShrinkWrap.create(WebArchive.class, "movil-servicios-persistencia.war")
                .addClasses(
                        EntidadYaExisteException.class,
                        NoResultadosException.class)
                .addAsLibrary(movilServiciosPersistencia)
                .addAsWebInfResource(EmptyAsset.INSTANCE, "beans.xml")
                .addAsWebInfResource("common-jboss-deployment-structure.xml", "jboss-deployment-structure.xml");
        LOGGER.info(movilServiciosWar.toString(true));
        return movilServiciosWar;
    }

    @Test
    public void debeObtenerEstadoTributario() {
        List<AgenciaPortal> agencias = agenciaPortalStore.todos();
        LOGGER.info(String.format("Se encontraron %d agencias", agencias.size()));
        Assert.assertEquals(65, agencias.size());
        agencias = agenciaPortalStore.obtenerAgenciasProvincia("LOJA");
        LOGGER.info(String.format("Se encontraron %d agencias", agencias.size()));
        Assert.assertEquals(2, agencias.size());
    }
}
