package ec.gob.sri.movil.core.common;

import static java.lang.String.format;
import static java.util.logging.Level.FINE;
import static org.hamcrest.CoreMatchers.is;
import static org.junit.Assert.assertThat;

import java.util.logging.Logger;

import javax.inject.Inject;

import org.jboss.arquillian.container.test.api.Deployment;
import org.jboss.arquillian.junit.Arquillian;
import org.jboss.shrinkwrap.api.ShrinkWrap;
import org.jboss.shrinkwrap.api.asset.EmptyAsset;
import org.jboss.shrinkwrap.api.spec.JavaArchive;
import org.jboss.shrinkwrap.api.spec.WebArchive;
import org.junit.Test;
import org.junit.runner.RunWith;

import ec.gob.sri.movil.core.util.LibreriaResolver;
import ec.gob.sri.movil.core.util.MovilServicosCoreDeployer;

@RunWith(Arquillian.class)
public class IteradorNodoDisponibleDecoradorIntegrationTests {

    private static final Logger LOGGER = Logger.getLogger(IteradorNodoDisponibleDecoradorIntegrationTests.class.getName());

    @Inject
    private NodoIterable nodoIterable;

    @Deployment
    public static WebArchive desplegarAplicacion() {
        final JavaArchive movilServiciosCore = MovilServicosCoreDeployer.balanceo()
                .addAsManifestResource("iterador-beans.xml", "beans.xml");
        final WebArchive movilServiciosWar = ShrinkWrap.create(WebArchive.class, "movil-servicios-core.war")
                .addAsLibrary(movilServiciosCore)
                .addAsLibrary(LibreriaResolver.guava()[0])
                .addAsWebInfResource(EmptyAsset.INSTANCE, "beans.xml")
                .addAsWebInfResource("iterador-jboss-deployment-structure.xml", "jboss-deployment-structure.xml");
        LOGGER.log(FINE, movilServiciosWar.toString(true));
        return movilServiciosWar;
    }

    @Test
    public void debeIterarLosNodosUsandoElDecorador() {
        LOGGER.log(FINE, format("Instancia nodoIterable -> %s", nodoIterable));
        assertThat(nodoIterable.siguienteNodoPara(Sistema.FACTURACION).isPresent(), is(true));
    }
}
