package ec.gob.sri.movil.core.common;

import com.google.common.base.Optional;
import ec.gob.sri.movil.core.util.ConcurrenceAssertion;
import ec.gob.sri.movil.core.util.LibreriaResolver;
import ec.gob.sri.movil.core.util.MovilServicosCoreDeployer;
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
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import static java.util.logging.Level.FINE;

@RunWith(Arquillian.class)
public class IteradorNodoBeanIntegrationTests {

    @SuppressWarnings("PMD.AvoidUsingHardCodedIP")
    private static final Nodo NODO_1 = new Nodo("10.21.51.121", 2099);
    @SuppressWarnings("PMD.AvoidUsingHardCodedIP")
    private static final Nodo NODO_2 = new Nodo("10.21.51.87", 2099);
    private static final Logger LOGGER = Logger.getLogger(IteradorNodoBeanIntegrationTests.class.getName());

    @Inject
    NodoIterable nodoIterable;
    private volatile List<Optional<Nodo>> nodos = new ArrayList<>();

    @Deployment
    public static WebArchive desplegarAplicacion() {
        final JavaArchive movilServiciosCore = MovilServicosCoreDeployer.balanceo()
                .addAsManifestResource(EmptyAsset.INSTANCE, "beans.xml");
        final WebArchive movilServiciosWar = ShrinkWrap.create(WebArchive.class, "movil-servicios-core.war")
                .addAsLibrary(movilServiciosCore)
                .addAsLibrary(LibreriaResolver.guava()[0])
                .addAsWebInfResource(EmptyAsset.INSTANCE, "beans.xml")
                .addAsWebInfResource("iterador-jboss-deployment-structure.xml", "jboss-deployment-structure.xml");
        LOGGER.log(FINE, movilServiciosWar.toString(true));
        return movilServiciosWar;
    }

    @Test
    @SuppressWarnings("PMD.DoNotUseThreads")
    public void debeIterarLosNodosExistentesEntreVariosHilos() throws InterruptedException {
        final List<Runnable> ejecutores = new ArrayList<>();
        final int segundosMaximoEjecucion = 10;
        final Runnable ejecutor = new Runnable() {
            @Override
            public void run() {
                nodos.add(nodoIterable.siguienteNodoPara(Sistema.MATRICULACION));
            }
        };
        while (ejecutores.size() < 10) {
            ejecutores.add(ejecutor);
        }
        ConcurrenceAssertion.assertConcurrent(ejecutores, segundosMaximoEjecucion);
        LOGGER.log(FINE, nodos.toString());
        Assert.assertEquals(10, nodos.size());
        int totalNodos1 = 0, totalNodos2 = 0;
        for (Optional<Nodo> nodoOpcional : nodos) {
            if (nodoOpcional.get().equals(NODO_1)) {
                ++totalNodos1;
            } else if (nodoOpcional.get().equals(NODO_2)) {
                ++totalNodos2;
            }
        }
        Assert.assertEquals(10, totalNodos1);
        Assert.assertEquals(0, totalNodos2);
    }
}
