package ec.gob.sri.movil.core.common;

import net.javacrumbs.mocksocket.MockSocket;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.MockitoAnnotations;

public class NodoDisponibilidadTest {

    @SuppressWarnings("PMD.AvoidUsingHardCodedIP")
    private static final String DIRECCION_IP = "127.0.0.1";
    private static final int PUERTO = 1234;
    private static final int TIMEOUT = 500;

    @InjectMocks
    private NodoDisponibilidad nodoDisponibilidad;

    @Before
    public void init() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void debeRetornarFalsoCuandoNoHayDisponibilidad() {
        final boolean conexion = nodoDisponibilidad.disponibilidad(DIRECCION_IP, PUERTO, TIMEOUT);
        Assert.assertFalse(conexion);
    }

    @Test
    public void debeRetornarVerdaderoCuandoSiHayDisponibilidad() {
        MockSocket.expectCall().andReturn(MockSocket.data(new byte[]{}));
        final boolean conexion = nodoDisponibilidad.disponibilidad(DIRECCION_IP, PUERTO, TIMEOUT);
        Assert.assertTrue(conexion);
    }
}
