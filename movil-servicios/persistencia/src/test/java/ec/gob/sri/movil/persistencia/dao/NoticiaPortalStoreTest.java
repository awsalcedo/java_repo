package ec.gob.sri.movil.persistencia.dao;

import ec.gob.sri.movil.api.enumeracion.Estado;
import ec.gob.sri.movil.api.noticia.Noticia;
import ec.gob.sri.movil.api.noticia.NoticiaResumen;
import ec.gob.sri.movil.persistencia.entidad.NoticiaPortal;
import ec.gob.sri.movil.persistencia.entidad.NoticiaPortal_;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.persistence.criteria.*;
import javax.persistence.metamodel.SingularAttribute;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.sameInstance;
import static org.junit.Assert.assertThat;
import static org.mockito.Mockito.*;

public class NoticiaPortalStoreTest extends AbstractCrudStore<NoticiaPortal> {

    private static final List<NoticiaPortal> RESULTADO_NOTICIAS_PORTAL = new ArrayList<>();
    private static final List<NoticiaResumen> RESULTADO_NOTICIAS = new ArrayList<>();
    private static final List<Long> IDS_NOTICIAS_DESTACADAS = Collections.singletonList(1L);
    private static final int MAXIMO_DESTACADAS = 4;

    @InjectMocks
    protected NoticiaPortalStore noticiaPortalStore;
    @Mock
    private Root<NoticiaPortal> rootNoticia;
    @Mock
    private Path<Long> ids;
    @Mock
    private Predicate filtroEstado;
    @Mock
    private Predicate filtroOrdenMarquesinaMayorCero;
    @Mock
    private Predicate filtroEsNoticiasDestacadas;
    @Mock
    private Predicate filtroNoEsNoticiasDestacadas;
    @Mock
    private Order ordenarFechaIncioPublicacionDesc;

    @Override
    protected void inicializarOtrosMocks() {
        inicializarMetamodelo();
        configurarCriteriaBuilder();
        configurarCriteria();
        when(consulta.getResultList()).thenReturn(RESULTADO_NOTICIAS_PORTAL);
        when(rootNoticia.get(NoticiaPortal_.identificador)).thenReturn(ids);
        when(ids.in(IDS_NOTICIAS_DESTACADAS)).thenReturn(filtroEsNoticiasDestacadas);
        when(filtroEsNoticiasDestacadas.not()).thenReturn(filtroNoEsNoticiasDestacadas);
    }

    @SuppressWarnings("unchecked")
    private void inicializarMetamodelo() {
        NoticiaPortal_.estado = mock(SingularAttribute.class);
        NoticiaPortal_.ordenMarquesina = mock(SingularAttribute.class);
        NoticiaPortal_.fechaIncioPublicacion = mock(SingularAttribute.class);
        NoticiaPortal_.identificador = mock(SingularAttribute.class);
    }

    private void configurarCriteriaBuilder() {
        when(builder.equal(rootNoticia.get(NoticiaPortal_.estado), Estado.ACT.CODIGO)).thenReturn(filtroEstado);
        when(builder.gt(rootNoticia.get(NoticiaPortal_.ordenMarquesina), 0)).thenReturn(filtroOrdenMarquesinaMayorCero);
        when(builder.desc(rootNoticia.get(NoticiaPortal_.fechaIncioPublicacion))).thenReturn(ordenarFechaIncioPublicacionDesc);
    }

    private void configurarCriteria() {
        when(criteria.from(NoticiaPortal.class)).thenReturn(rootNoticia);
        when(criteria.select(rootNoticia)).thenReturn(criteria);
        when(criteria.multiselect(any(Selection.class), any(Selection.class), any(Selection.class), any(Selection.class),
                any(Selection.class), any(Selection.class))).thenReturn(criteria);
        when(criteria.multiselect(any(Selection.class), any(Selection.class), any(Selection.class))).thenReturn(criteria);
        when(criteria.orderBy(ordenarFechaIncioPublicacionDesc)).thenReturn(criteria);
    }

    @Test
    public void debeTenerElGestorEntidadesInicializado() {
        assertThat(noticiaPortalStore.getGestorEntidades(), is(gestorEntidades));
    }

    @Test
    public void debeIndicarElTipoEntidad() {
        assertThat(noticiaPortalStore.getTipoEntidad(), sameInstance(NoticiaPortal.class));
    }

    @Test
    public void debeAnotarLosMetodosDeConsultaComoNoTransaccionales() throws NoSuchMethodException {
        Class<NoticiaPortalStore> noticiaPortalStoreClass = NoticiaPortalStore.class;
        assertThat(noticiaPortalStoreClass.getDeclaredMethod("obtenerDestacadas", int.class)
                .getAnnotation(TransactionAttribute.class).value(), is(TransactionAttributeType.NOT_SUPPORTED));
        assertThat(noticiaPortalStoreClass.getDeclaredMethod("obtenerIdsDestacadas", int.class)
                .getAnnotation(TransactionAttribute.class).value(), is(TransactionAttributeType.NOT_SUPPORTED));
        assertThat(noticiaPortalStoreClass.getDeclaredMethod("obtenerNoticiasExcluyendoLaLista", List.class, int.class, int.class)
                .getAnnotation(TransactionAttribute.class).value(), is(TransactionAttributeType.NOT_SUPPORTED));
        assertThat(noticiaPortalStoreClass.getDeclaredMethod("obtenerImagen", Long.class)
                .getAnnotation(TransactionAttribute.class).value(), is(TransactionAttributeType.NOT_SUPPORTED));
        assertThat(noticiaPortalStoreClass.getDeclaredMethod("obtenerNoticia", Long.class)
                .getAnnotation(TransactionAttribute.class).value(), is(TransactionAttributeType.NOT_SUPPORTED));
    }

    @Test
    public void debeObtenerLasNoticiasActivasDestacadas() {
        final List<Noticia> noticiasDestacadas = noticiaPortalStore.obtenerDestacadas(MAXIMO_DESTACADAS);
        verify(criteria, times(1)).orderBy(ordenarFechaIncioPublicacionDesc);
        verify(consulta, times(1)).setMaxResults(MAXIMO_DESTACADAS);

        assertThat(filtro.getExpressions().size(), is(2));
        assertThat(filtro.getExpressions().get(0), is((Expression) filtroEstado));
        assertThat(filtro.getExpressions().get(1), is((Expression) filtroOrdenMarquesinaMayorCero));
        assertThat(noticiasDestacadas.size(), is(RESULTADO_NOTICIAS_PORTAL.size()));
    }

    @Test
    public void debeObtenerLasNoticiasActivasSinLasPrimerasDestacadas() {
        final List<NoticiaResumen> noticias = noticiaPortalStore.obtenerNoticiasExcluyendoLaLista(IDS_NOTICIAS_DESTACADAS, 0, 4);
        verify(criteria, times(1)).orderBy(ordenarFechaIncioPublicacionDesc);
        verify(consulta, times(1)).setFirstResult(0);
        verify(consulta, times(1)).setMaxResults(4);
        verify(filtroEsNoticiasDestacadas, times(1)).not();

        assertThat(filtro.getExpressions().size(), is(2));
        assertThat(filtro.getExpressions().get(0), is((Expression) filtroEstado));
        assertThat(filtro.getExpressions().get(1), is((Expression) filtroNoEsNoticiasDestacadas));
        assertThat(noticias, is(RESULTADO_NOTICIAS));
    }
}