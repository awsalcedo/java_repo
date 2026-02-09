package ec.gob.sri.movil.persistencia.dao;

import ec.gob.sri.movil.api.excepcion.EntidadYaExisteException;
import ec.gob.sri.movil.api.excepcion.NoResultadosException;
import ec.gob.sri.movil.api.noticia.NoticiaResumen;
import ec.gob.sri.movil.persistencia.BaseDatosProducer;
import ec.gob.sri.movil.persistencia.BasePit;
import ec.gob.sri.movil.persistencia.entidad.BannerMovil;
import org.jboss.arquillian.container.test.api.Deployment;
import org.jboss.arquillian.junit.Arquillian;
import org.jboss.arquillian.junit.InSequence;
import org.jboss.shrinkwrap.api.ShrinkWrap;
import org.jboss.shrinkwrap.api.asset.EmptyAsset;
import org.jboss.shrinkwrap.api.spec.JavaArchive;
import org.jboss.shrinkwrap.api.spec.WebArchive;
import org.junit.Test;
import org.junit.runner.RunWith;

import javax.inject.Inject;
import java.util.logging.Logger;

@RunWith(Arquillian.class)
public class BannerMovilStoreIntegrationTests {

    private static final Logger LOGGER = Logger.getLogger(BannerMovilStoreIntegrationTests.class.getName());

    @Inject
    BannerMovilStore bannerMovilStore;

    @Deployment
    public static WebArchive desplegarAplicacion() {
        final JavaArchive movilServiciosPersistencia = ShrinkWrap.create(JavaArchive.class, "movil-servicios-persistencia.jar")
                .addClasses(
                        BaseDatosProducer.class,
                        BasePit.class,
                        CrudStore.class,
                        BaseCrudStore.class,
                        BannerMovilStore.class,
                        BannerMovil.class)
                .addAsManifestResource("pitpu-persistence.xml", "persistence.xml")
                .addAsManifestResource(EmptyAsset.INSTANCE, "beans.xml");
        final WebArchive movilServiciosWar = ShrinkWrap.create(WebArchive.class, "movil-servicios-persistencia.war")
                .addClasses(
                        EntidadYaExisteException.class,
                        NoResultadosException.class,
                        NoticiaResumen.class)
                .addAsLibrary(movilServiciosPersistencia)
                .addAsWebInfResource(EmptyAsset.INSTANCE, "beans.xml")
                .addAsWebInfResource("common-jboss-deployment-structure.xml", "jboss-deployment-structure.xml");
        LOGGER.info(movilServiciosWar.toString(true));
        return movilServiciosWar;
    }

    @Test
    @InSequence(value = 0)
    public void debeLanzarExcepcionCuandoNoHayBannerMovil() throws NoResultadosException {
        bannerMovilStore.obtenerBannerVigente();
    }

}
