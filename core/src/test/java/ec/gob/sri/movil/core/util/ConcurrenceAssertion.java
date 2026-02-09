package ec.gob.sri.movil.core.util;

import org.junit.Assert;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

import static java.util.logging.Level.FINE;

public final class ConcurrenceAssertion {

    private static final Logger LOGGER = Logger.getLogger(ConcurrenceAssertion.class.getName());

    private ConcurrenceAssertion() {

    }

    @SuppressWarnings({"PMD.AvoidCatchingThrowable", "PMD.DoNotUseThreads","PMD.AvoidInstantiatingObjectsInLoops"})
    public static void assertConcurrent(final List<? extends Runnable> ejecutores, final int segundosMaximoEjecucion)
            throws InterruptedException {

        final int totalHilos = ejecutores.size();
        final List<Throwable> excepciones = Collections.synchronizedList(new ArrayList<Throwable>());
        final ExecutorService pool = Executors.newFixedThreadPool(totalHilos);

        try {
            final CountDownLatch senialPreparado = new CountDownLatch(totalHilos);
            final CountDownLatch senialInicio = new CountDownLatch(1);
            final CountDownLatch senialFinalizado = new CountDownLatch(totalHilos);

            for (final Runnable ejecutor : ejecutores) {
                pool.submit(new Runnable() {
                    @Override
                    public void run() {
                        senialPreparado.countDown();
                        try {
                            senialInicio.await();
                            ejecutor.run();
                        } catch (final Throwable e) {
                            excepciones.add(e);
                        } finally {
                            senialFinalizado.countDown();
                        }
                    }
                });
            }
            Assert.assertTrue(
                    "Timeout al inicializar. Realice las inicializaciones antes de invocar a assertConcurrent",
                    senialPreparado.await(ejecutores.size() * 100, TimeUnit.MILLISECONDS));
            senialInicio.countDown();
            Assert.assertTrue(
                    String.format("Timeout al ejecutar. Los hilos demoraron más de %d seg.", segundosMaximoEjecucion),
                    senialFinalizado.await(segundosMaximoEjecucion, TimeUnit.SECONDS));
        } finally {
            if (LOGGER.isLoggable(FINE)) {
                LOGGER.log(FINE, "shutdownNow = " + pool.shutdownNow().size());
            }
        }
        Assert.assertTrue(String.format("Falló con excepciones: %s", excepciones), excepciones.isEmpty());
    }
}
