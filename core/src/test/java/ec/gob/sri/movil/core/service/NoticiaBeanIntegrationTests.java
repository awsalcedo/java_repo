package ec.gob.sri.movil.core.service;

import com.google.common.base.Optional;
import ec.gob.sri.movil.api.comun.Imagen;
import ec.gob.sri.movil.api.enumeracion.Estado;
import ec.gob.sri.movil.api.excepcion.EntidadYaExisteException;
import ec.gob.sri.movil.api.excepcion.NoResultadosException;
import ec.gob.sri.movil.api.noticia.Noticia;
import ec.gob.sri.movil.api.noticia.NoticiaResumen;
import ec.gob.sri.movil.core.common.Rendimiento;
import ec.gob.sri.movil.core.util.LibreriaResolver;
import ec.gob.sri.movil.persistencia.BaseDatosProducer;
import ec.gob.sri.movil.persistencia.BasePit;
import ec.gob.sri.movil.persistencia.dao.BaseCrudStore;
import ec.gob.sri.movil.persistencia.dao.CrudStore;
import ec.gob.sri.movil.persistencia.dao.NoticiaMovilStore;
import ec.gob.sri.movil.persistencia.dao.NoticiaPortalStore;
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

import static java.util.logging.Level.FINE;

@SuppressWarnings({"PMD.ExcessiveImports", "PMD.CouplingBetweenObjects"})
@RunWith(Arquillian.class)
public class NoticiaBeanIntegrationTests {

    private static final Logger LOGGER = Logger.getLogger(NoticiaBeanIntegrationTests.class.getName());

    @Inject
    NoticiaBean noticiaBean;

    @Deployment
    public static WebArchive desplegarAplicacion() {
        final JavaArchive movilServiciosCore = ShrinkWrap.create(JavaArchive.class, "movil-servicios-core.jar")
                .addClasses(NoticiaBean.class,
                        NoticiaMovilStore.class,
                        NoticiaPortalStore.class,
                        BaseDatosProducer.class,
                        BasePit.class,
                        CrudStore.class,
                        BaseCrudStore.class,
                        NoticiaPortalStore.class,
                        NoticiaPortal.class,
                        NoticiaMovil.class,
                        NoticiaPortal_.class,
                        NoticiaMovil_.class)
                .addClasses(
                        Rendimiento.class
                )
                .addAsManifestResource("pitpu-persistence.xml", "persistence.xml")
                .addAsManifestResource(EmptyAsset.INSTANCE, "beans.xml");
        final WebArchive movilServiciosWar = ShrinkWrap.create(WebArchive.class, "movil-servicios-core.war")
                .addClasses(
                        Estado.class,
                        Noticia.class,
                        NoticiaResumen.class,
                        Imagen.class,
                        EntidadYaExisteException.class,
                        NoResultadosException.class)
                .addAsLibrary(movilServiciosCore)
                .addAsLibrary(LibreriaResolver.commonsCodec())
                .addAsLibrary(LibreriaResolver.guava()[0])
                .addAsWebInfResource(EmptyAsset.INSTANCE, "beans.xml")
                .addAsWebInfResource("common-jboss-deployment-structure.xml", "jboss-deployment-structure.xml");
        LOGGER.log(FINE, movilServiciosWar.toString(true));
        return movilServiciosWar;
    }

    @Test
    public void debeObtenerNoticiasDestacadas() {
        final List<Noticia> noticiasDestacadas = noticiaBean.obtenerNoticiasDestacadas();
        LOGGER.log(FINE, noticiasDestacadas.toString());
        Assert.assertNotNull(noticiasDestacadas);
        Assert.assertEquals(0, noticiasDestacadas.size());

        final List<NoticiaResumen> noticias = noticiaBean.obtenerNoticiasResumen(0, 10);
        LOGGER.log(FINE, noticias.toString());
        Assert.assertNotNull(noticias);

        final Optional<Noticia> noticiaOptional = noticiaBean.obtenerNoticia(-1L);
        Assert.assertFalse(noticiaOptional.isPresent());

        final Optional<Imagen> imagenOptional = noticiaBean.obtenerImagenNoticia(-1L);
        Assert.assertFalse(imagenOptional.isPresent());
    }
}