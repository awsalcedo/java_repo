package ec.gob.sri.movil.persistencia.dao;

import ec.gob.sri.movil.api.excepcion.NoResultadosException;
import ec.gob.sri.movil.persistencia.entidad.EstadoSistemaMovil;
import org.junit.Assert;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;

import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import static org.mockito.Matchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

public class EstadoSistemaMovilStoreTest extends AbstractCrudStore<EstadoSistemaMovil> {

    private static final EstadoSistemaMovil ESTADO_SISTEMA_MOVIL = new EstadoSistemaMovil();
    @Rule
    public ExpectedException excepcionEsperada = ExpectedException.none();
    @InjectMocks
    protected EstadoSistemaMovilStore estadoSistemaMovilStore;
    @Mock
    private Root<EstadoSistemaMovil> rootEstadoSistemaMovil;

    @Override
    protected void inicializarOtrosMocks() {
        configurarCriteria();
        Mockito.when(consulta.getSingleResult()).thenReturn(ESTADO_SISTEMA_MOVIL);
    }

    private void configurarCriteria() {
        Mockito.when(criteria.from(EstadoSistemaMovil.class)).thenReturn(rootEstadoSistemaMovil);
        Mockito.when(criteria.select(rootEstadoSistemaMovil)).thenReturn(criteria);
    }

    @Test
    public void debeTenerElGestorEntidadesInicializado() {
        Assert.assertEquals(gestorEntidades, estadoSistemaMovilStore.getGestorEntidades());
    }

    @Test
    public void debeIndicarElTipoEntidad() {
        Assert.assertEquals(EstadoSistemaMovil.class, estadoSistemaMovilStore.getTipoEntidad());
    }

    @Test
    public void debeObtenerElEstadoSistemaMovil() throws NoResultadosException {
        EstadoSistemaMovil estadoSistemaMovil = estadoSistemaMovilStore.obtenerEstadoSistemaActual();
        verify(consulta, times(1)).getSingleResult();
        verify(criteria, times(0)).where();
        verify(criteria, times(0)).where(any(Predicate.class));
        Assert.assertEquals(ESTADO_SISTEMA_MOVIL, estadoSistemaMovil);
    }

    @Test
    public void debeLanzarExcepcionCuandoHayVariosResultados() throws NoResultadosException {
        Mockito.when(consulta.getSingleResult()).thenThrow(mock(NonUniqueResultException.class));
        excepcionEsperada.expect(NoResultadosException.class);
        excepcionEsperada.expectMessage("Existe más de un registro en la BDD del estado del sistema");
        estadoSistemaMovilStore.obtenerEstadoSistemaActual();
    }

    @Test
    public void debeLanzarExcepcionCuandoNoHayResultados() throws NoResultadosException {
        Mockito.when(consulta.getSingleResult()).thenThrow(mock(NoResultException.class));
        excepcionEsperada.expect(NoResultadosException.class);
        excepcionEsperada.expectMessage("No existen registros en la BDD del estado del sistema");
        estadoSistemaMovilStore.obtenerEstadoSistemaActual();
    }
}