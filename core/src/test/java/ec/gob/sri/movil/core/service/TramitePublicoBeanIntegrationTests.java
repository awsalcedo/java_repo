package ec.gob.sri.movil.core.service;

import com.google.common.base.Optional;
import ec.gob.sri.movil.api.tramites.TramitePublico;
import ec.gob.sri.movil.core.util.LibreriaResolver;
import ec.gob.sri.movil.core.util.MovilServicosCoreDeployer;
import org.jboss.arquillian.container.test.api.Deployment;
import org.jboss.arquillian.junit.Arquillian;
import org.jboss.shrinkwrap.api.ShrinkWrap;
import org.jboss.shrinkwrap.api.asset.EmptyAsset;
import org.jboss.shrinkwrap.api.spec.JavaArchive;
import org.jboss.shrinkwrap.api.spec.WebArchive;
import org.junit.Test;
import org.junit.runner.RunWith;

import javax.inject.Inject;
import java.util.logging.Logger;

import static java.util.logging.Level.FINE;
import static org.hamcrest.CoreMatchers.is;
import static org.junit.Assert.assertThat;

@RunWith(Arquillian.class)
public class TramitePublicoBeanIntegrationTests {

    private static final Logger LOGGER = Logger.getLogger(TramitePublicoBeanIntegrationTests.class.getName());
    private static final String NUMERO_TRAMITE = "917012014000348";

    @Inject
    private TramitePublicoBean tramitePublicoBean;

    @Deployment
    public static WebArchive desplegarAplicacion() {
        final JavaArchive movilServiciosCore = MovilServicosCoreDeployer.tramitePublico()
                .addAsManifestResource(EmptyAsset.INSTANCE, "beans.xml");
        final WebArchive movilServiciosWar = ShrinkWrap.create(WebArchive.class, "movil-servicios-core.war")
                .addAsLibrary(movilServiciosCore)
                .addAsLibrary(LibreriaResolver.seguimientoTramitesApiClient())
                .addAsLibrary(LibreriaResolver.guava()[0])
                .addAsLibrary(LibreriaResolver.jodaTime())
                .addAsWebInfResource(EmptyAsset.INSTANCE, "beans.xml")
                .addAsWebInfResource("jndi-jboss-ejb-client.xml", "jboss-ejb-client.xml");
        LOGGER.log(FINE, movilServiciosWar.toString(true));
        return movilServiciosWar;
    }

    @Test
    public void debeObtenerElTramite() {
        final Optional<TramitePublico> tramitePublicoOpcional = tramitePublicoBean.obtenerTramite(NUMERO_TRAMITE);
        LOGGER.log(FINE, tramitePublicoOpcional.toString());
        assertThat(tramitePublicoOpcional.isPresent(), is(true));
    }
}
