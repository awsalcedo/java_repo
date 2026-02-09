package ec.gob.sri.movil.persistencia.dao;

import ec.gob.sri.movil.api.excepcion.EntidadYaExisteException;
import ec.gob.sri.movil.api.excepcion.NoResultadosException;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.runners.MockitoJUnitRunner;

import javax.persistence.EntityExistsException;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.List;

@RunWith(MockitoJUnitRunner.class)
public class BaseCrudStoreTest {

    private static final Object ENTIDAD = new Object();
    private static final String LLAVE_PRIMARIA = "Llave primaria";
    private static final Class<Object> TIPO_ENTIDAD = Object.class;

    @Mock
    private BaseCrudStore<Object, String> baseCrudStore;
    @Mock
    private EntityManager gestorEntidades;
    @Mock
    private CriteriaBuilder builder;
    @Mock
    private TypedQuery<Object> ejecutor;
    @Mock
    private CriteriaQuery query;
    @Mock
    private Root<Object> from;

    @Before
    public void init() {
        Mockito.when(baseCrudStore.getGestorEntidades()).thenReturn(gestorEntidades);
        Mockito.when(baseCrudStore.getTipoEntidad()).thenReturn(TIPO_ENTIDAD);
    }

    @Test
    public void debeGuardarLaEntidadPorMedioDelGestorEntidades() throws EntidadYaExisteException {
        Mockito.doCallRealMethod().when(baseCrudStore).guardar(ENTIDAD);

        baseCrudStore.guardar(ENTIDAD);
        Mockito.verify(gestorEntidades, Mockito.times(1)).persist(ENTIDAD);
    }

    @Test(expected = EntidadYaExisteException.class)
    public void debeLanzarExcepcionCuandoLaEntidadExistePreviamente() throws EntidadYaExisteException {
        final EntityExistsException entityExistsException = Mockito.mock(EntityExistsException.class);
        Mockito.doThrow(entityExistsException).when(gestorEntidades).persist(ENTIDAD);
        Mockito.doCallRealMethod().when(baseCrudStore).guardar(ENTIDAD);

        baseCrudStore.guardar(ENTIDAD);
        Mockito.verify(gestorEntidades, Mockito.times(1)).persist(ENTIDAD);
    }

    @Test
    public void debeActualizarLaEntidadPorMedioDelGestorEntidades() {
        Mockito.when(baseCrudStore.actualizar(ENTIDAD)).thenCallRealMethod();
        Mockito.when(gestorEntidades.merge(ENTIDAD)).thenReturn(ENTIDAD);

        final Object entidadActualizada = baseCrudStore.actualizar(ENTIDAD);
        Mockito.verify(gestorEntidades, Mockito.times(1)).merge(ENTIDAD);
        Assert.assertEquals(ENTIDAD, entidadActualizada);
    }

    @Test
    public void debeEliminarLaEntidadPorMedioDelGestorEntidades() {
        Mockito.doCallRealMethod().when(baseCrudStore).eliminar(ENTIDAD);

        baseCrudStore.eliminar(ENTIDAD);
        Mockito.verify(gestorEntidades, Mockito.times(1)).remove(ENTIDAD);
    }

    @Test
    public void debeBuscarLaEntidadPorLlavePrimaria() throws NoResultadosException {
        Mockito.doCallRealMethod().when(baseCrudStore).porCodigo(LLAVE_PRIMARIA);
        Mockito.when(gestorEntidades.find(TIPO_ENTIDAD, LLAVE_PRIMARIA)).thenReturn(ENTIDAD);

        baseCrudStore.porCodigo(LLAVE_PRIMARIA);
        Mockito.verify(gestorEntidades, Mockito.times(1)).find(TIPO_ENTIDAD, LLAVE_PRIMARIA);
    }

    @Test(expected = NoResultadosException.class)
    public void debeLanzarExcepcionCuandoLaEntidadNoExiste() throws NoResultadosException {
        Mockito.doCallRealMethod().when(baseCrudStore).porCodigo(LLAVE_PRIMARIA);
        Mockito.when(gestorEntidades.find(TIPO_ENTIDAD, LLAVE_PRIMARIA)).thenReturn(null);

        baseCrudStore.porCodigo(LLAVE_PRIMARIA);
        Mockito.verify(gestorEntidades, Mockito.times(1)).find(TIPO_ENTIDAD, LLAVE_PRIMARIA);
    }

    @Test
    public void debeEncontrarTodasLasEntidades() {
        final ArrayList<Object> resultados = new ArrayList<>();
        Mockito.doCallRealMethod().when(baseCrudStore).todos();
        Mockito.when(gestorEntidades.getCriteriaBuilder()).thenReturn(builder);
        Mockito.when(builder.createQuery(ENTIDAD.getClass())).thenReturn(query);
        Mockito.when(gestorEntidades.createQuery(Mockito.any(CriteriaQuery.class))).thenReturn(ejecutor);
        Mockito.when(query.from(ENTIDAD.getClass())).thenReturn(from);
        Mockito.when(ejecutor.getResultList()).thenReturn(resultados);

        final List<Object> todos = baseCrudStore.todos();

        Assert.assertEquals(resultados, todos);
    }
}