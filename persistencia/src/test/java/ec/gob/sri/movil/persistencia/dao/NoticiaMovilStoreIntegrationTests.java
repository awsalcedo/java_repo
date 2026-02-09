package ec.gob.sri.movil.persistencia.dao;

import ec.gob.sri.movil.api.comun.Imagen;
import ec.gob.sri.movil.api.enumeracion.Estado;
import ec.gob.sri.movil.api.excepcion.EntidadYaExisteException;
import ec.gob.sri.movil.api.excepcion.NoResultadosException;
import ec.gob.sri.movil.api.noticia.Noticia;
import ec.gob.sri.movil.api.noticia.NoticiaResumen;
import ec.gob.sri.movil.persistencia.BaseDatosProducer;
import ec.gob.sri.movil.persistencia.BasePit;
import ec.gob.sri.movil.persistencia.entidad.NoticiaMovil;
import ec.gob.sri.movil.persistencia.entidad.NoticiaMovil_;
import ec.gob.sri.movil.persistencia.entidad.NoticiaPortal;
import ec.gob.sri.movil.persistencia.entidad.NoticiaPortal_;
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
public class NoticiaMovilStoreIntegrationTests {

    private static final Logger LOGGER = Logger.getLogger(NoticiaMovilStoreIntegrationTests.class.getName());

    @Inject
    NoticiaMovilStore noticiaMovilStore;

    @Deployment
    public static WebArchive desplegarAplicacion() {
        final JavaArchive movilServiciosPersistencia = ShrinkWrap.create(JavaArchive.class, "movil-servicios-persistencia.jar")
                .addClasses(
                        BaseDatosProducer.class,
                        BasePit.class,
                        CrudStore.class,
                        BaseCrudStore.class,
                        NoticiaMovilStore.class,
                        NoticiaMovil.class,
                        NoticiaPortal.class,
                        NoticiaMovil_.class,
                        NoticiaPortal_.class)
                .addAsManifestResource("pitpu-persistence.xml", "persistence.xml")
                .addAsManifestResource(EmptyAsset.INSTANCE, "beans.xml");
        final WebArchive movilServiciosWar = ShrinkWrap.create(WebArchive.class, "movil-servicios-persistencia.war")
                .addClasses(
                        Estado.class,
                        Noticia.class,
                        Imagen.class,
                        NoticiaResumen.class,
                        EntidadYaExisteException.class,
                        NoResultadosException.class)
                .addAsLibrary(movilServiciosPersistencia)
                .addAsWebInfResource(EmptyAsset.INSTANCE, "beans.xml")
                .addAsWebInfResource("common-jboss-deployment-structure.xml", "jboss-deployment-structure.xml");
        LOGGER.info(movilServiciosWar.toString(true));
        return movilServiciosWar;
    }

    @Test
    public void debeObtenerNoticiasDestacadas() {
        final List<Noticia> noticiasDestacadas = noticiaMovilStore.obtenerDestacadas();
        LOGGER.info(String.format("Se encontraron %d noticias movil destacadas", noticiasDestacadas.size()));
        Assert.assertEquals(0, noticiasDestacadas.size());

        final List<NoticiaResumen> noticias = noticiaMovilStore.obtenerNoticias(0, 15);
        LOGGER.info(String.format("Se encontraron %d noticias movil", noticias.size()));
        Assert.assertEquals(0, noticias.size());
    }
}
