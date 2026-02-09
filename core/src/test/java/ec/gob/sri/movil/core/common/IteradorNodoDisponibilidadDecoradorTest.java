package ec.gob.sri.movil.core.common;

import com.google.common.base.Optional;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import static ec.gob.sri.movil.core.common.Sistema.FACTURACION;
import static org.hamcrest.CoreMatchers.is;
import static org.junit.Assert.assertThat;
import static org.mockito.Mockito.*;
import static org.mockito.MockitoAnnotations.initMocks;

public class IteradorNodoDisponibilidadDecoradorTest {

    @SuppressWarnings("PMD.AvoidUsingHardCodedIP")
    private static final Nodo NODO_1 = new Nodo("127.0.0.1", 1000);
    @SuppressWarnings("PMD.AvoidUsingHardCodedIP")
    private static final Nodo NODO_2 = new Nodo("127.0.0.2", 1000);
    private static final int TIMEOUT = 500;
    private static final int LIMITE_ITERACIONES = 8;

    @InjectMocks
    private final DecoradorConcreto iteradorNodoDisponibilidadDecorador = new DecoradorConcreto();
    @Mock
    private NodoIterable nodoIterable;
    @Mock
    private NodoDisponibilidad nodoDisponibilidad;

    @Before
    @SuppressWarnings("unchecked")
    public void init() {
        initMocks(this);
        when(nodoIterable.siguienteNodoPara(FACTURACION)).thenReturn(
                Optional.of(NODO_1), Optional.of(NODO_2), Optional.of(NODO_1), Optional.of(NODO_2));
    }

    @After
    public void after() {
        reset(nodoIterable);
    }

    @Test
    public void debeRetornarElNodoCuandoSiHayConexion() {
        when(nodoDisponibilidad.disponibilidad(NODO_1.getDireccionIp(), NODO_1.getPuerto(), TIMEOUT)).thenReturn(true);

        final Optional<Nodo> nodoOpcional = iteradorNodoDisponibilidadDecorador.siguienteNodoPara(FACTURACION);
        verify(nodoIterable, times(1)).siguienteNodoPara(FACTURACION);
        assertThat(nodoOpcional.get(), is(NODO_1));
    }

    @Test
    public void debeIterarAlSiguienteNodoCuandoNoHayConexion() {
        when(nodoDisponibilidad.disponibilidad(NODO_1.getDireccionIp(), NODO_1.getPuerto(), TIMEOUT)).thenReturn(false);
        when(nodoDisponibilidad.disponibilidad(NODO_2.getDireccionIp(), NODO_2.getPuerto(), TIMEOUT)).thenReturn(true);

        final Optional<Nodo> nodoOpcional = iteradorNodoDisponibilidadDecorador.siguienteNodoPara(FACTURACION);
        verify(nodoIterable, times(2)).siguienteNodoPara(FACTURACION);
        assertThat(nodoOpcional.get(), is(NODO_2));
    }

    @Test
    public void debeRetornarNullCuandoNoHayMasIteraciones() {
        when(nodoDisponibilidad.disponibilidad(NODO_1.getDireccionIp(), NODO_1.getPuerto(), TIMEOUT)).thenReturn(false);
        when(nodoDisponibilidad.disponibilidad(NODO_2.getDireccionIp(), NODO_2.getPuerto(), TIMEOUT)).thenReturn(false);

        final Optional<Nodo> nodoOpcional = iteradorNodoDisponibilidadDecorador.siguienteNodoPara(FACTURACION);
        verify(nodoIterable, times(3)).siguienteNodoPara(FACTURACION);
        assertThat(nodoOpcional.isPresent(), is(false));
    }

    @Test
    @SuppressWarnings("unchecked")
    public void debeRetornarNullCuandoAlcanzaLimiteMaximoIteraciones() {
        when(nodoIterable.siguienteNodoPara(FACTURACION)).thenReturn(
                Optional.of(mock(Nodo.class)), Optional.of(mock(Nodo.class)), Optional.of(mock(Nodo.class)),
                Optional.of(mock(Nodo.class)), Optional.of(mock(Nodo.class)), Optional.of(mock(Nodo.class)),
                Optional.of(mock(Nodo.class)), Optional.of(mock(Nodo.class)), Optional.of(mock(Nodo.class)));

        final Optional<Nodo> nodoOpcional = iteradorNodoDisponibilidadDecorador.siguienteNodoPara(FACTURACION);
        verify(nodoIterable, times(LIMITE_ITERACIONES)).siguienteNodoPara(FACTURACION);
        assertThat(nodoOpcional.isPresent(), is(false));
    }

    class DecoradorConcreto extends IteradorNodoDisponibilidadDecorador {

    }
}
