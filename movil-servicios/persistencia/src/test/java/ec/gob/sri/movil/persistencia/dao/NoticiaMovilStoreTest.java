package ec.gob.sri.movil.persistencia.dao;

import ec.gob.sri.movil.api.enumeracion.Estado;
import ec.gob.sri.movil.api.noticia.Noticia;
import ec.gob.sri.movil.api.noticia.NoticiaResumen;
import ec.gob.sri.movil.persistencia.entidad.NoticiaMovil;
import ec.gob.sri.movil.persistencia.entidad.NoticiaMovil_;
import ec.gob.sri.movil.persistencia.entidad.NoticiaPortal;
import ec.gob.sri.movil.persistencia.entidad.NoticiaPortal_;
import org.junit.Assert;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.persistence.criteria.*;
import javax.persistence.metamodel.SingularAttribute;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;

public class NoticiaMovilStoreTest extends AbstractCrudStore<NoticiaMovil> {

    private static final List<NoticiaMovil> NOTICIAS_MOVIL = new ArrayList<>();
    private static final List<NoticiaResumen> NOTICIAS_RESUMEN = new ArrayList<>();

    @InjectMocks
    protected NoticiaMovilStore noticiaMovilStore;
    @Mock
    private Root<NoticiaMovil> rootNoticia;
    @Mock
    private Join<NoticiaMovil, NoticiaPortal> joinNoticiaPortal;
    @Mock
    private Predicate filtroEstado;
    @Mock
    private Predicate filtroOrdenMarquesinaMayorCero;
    @Mock
    private Predicate filtroOrdenMarquesinaIgualCero;
    @Mock
    private Order ordenarMarquesinaAsc;
    @Mock
    private Order ordenarFechaIncioPublicacionDesc;

    @Override
    protected void inicializarOtrosMocks() {
        inicializarMetamodelo();
        configurarCriteriaBuilder();
        configurarCriteria();
        when(rootNoticia.join(NoticiaMovil_.noticiaPortal)).thenReturn(joinNoticiaPortal);
        when(consulta.getResultList()).thenReturn(NOTICIAS_MOVIL);
    }

    @SuppressWarnings("unchecked")
    private void inicializarMetamodelo() {
        NoticiaMovil_.estado = mock(SingularAttribute.class);
        NoticiaMovil_.ordenMarquesina = mock(SingularAttribute.class);
        NoticiaMovil_.noticiaPortal = mock(SingularAttribute.class);
        NoticiaPortal_.fechaIncioPublicacion = mock(SingularAttribute.class);
    }

    private void configurarCriteriaBuilder() {
        when(builder.equal(rootNoticia.get(NoticiaMovil_.estado), Estado.ACT.CODIGO)).thenReturn(filtroEstado);
        when(builder.gt(rootNoticia.get(NoticiaMovil_.ordenMarquesina), 0)).thenReturn(filtroOrdenMarquesinaMayorCero);
        when(builder.equal(rootNoticia.get(NoticiaMovil_.ordenMarquesina), 0)).thenReturn(filtroOrdenMarquesinaIgualCero);
        when(builder.asc(rootNoticia.get(NoticiaMovil_.ordenMarquesina))).thenReturn(ordenarMarquesinaAsc);
        when(builder.desc(joinNoticiaPortal.get(NoticiaPortal_.fechaIncioPublicacion))).thenReturn(ordenarFechaIncioPublicacionDesc);
    }

    private void configurarCriteria() {
        when(criteria.multiselect(any(Selection.class), any(Selection.class), any(Selection.class), any(Selection.class),
                any(Selection.class), any(Selection.class), any(Selection.class), any(Selection.class),
                any(Selection.class))).thenReturn(criteria);
        when(criteria.multiselect(any(Selection.class), any(Selection.class), any(Selection.class))).thenReturn(criteria);
        when(criteria.from(NoticiaMovil.class)).thenReturn(rootNoticia);
        when(criteria.select(rootNoticia)).thenReturn(criteria);
        when(criteria.orderBy(ordenarMarquesinaAsc)).thenReturn(criteria);
        when(criteria.orderBy(ordenarFechaIncioPublicacionDesc)).thenReturn(criteria);
    }

    @Test
    public void debeTenerElGestorEntidadesInicializado() {
        Assert.assertEquals(gestorEntidades, noticiaMovilStore.getGestorEntidades());
    }

    @Test
    public void debeIndicarElTipoEntidad() {
        Assert.assertEquals(NoticiaMovil.class, noticiaMovilStore.getTipoEntidad());
    }

    @Test
    public void debeAnotarLosMetodosDeConsultaComoNoTransaccionales() throws NoSuchMethodException {
        Assert.assertEquals(TransactionAttributeType.NOT_SUPPORTED,
                NoticiaMovilStore.class.getDeclaredMethod("obtenerDestacadas")
                        .getAnnotation(TransactionAttribute.class).value());
        Assert.assertEquals(TransactionAttributeType.NOT_SUPPORTED,
                NoticiaMovilStore.class.getDeclaredMethod("obtenerNoticias", int.class, int.class)
                        .getAnnotation(TransactionAttribute.class).value());
        Assert.assertEquals(TransactionAttributeType.NOT_SUPPORTED,
                NoticiaMovilStore.class.getDeclaredMethod("obtenerImagen", Long.class)
                        .getAnnotation(TransactionAttribute.class).value());
        Assert.assertEquals(TransactionAttributeType.NOT_SUPPORTED,
                NoticiaMovilStore.class.getDeclaredMethod("obtenerNoticia", Long.class)
                        .getAnnotation(TransactionAttribute.class).value());
    }

    @Test
    public void debeObtenerLasNoticiasActivasConMarquesinaMayorCero() {
        final List<Noticia> noticiasDestacadas = noticiaMovilStore.obtenerDestacadas();
        verify(criteria, times(1)).orderBy(ordenarMarquesinaAsc);
        verify(criteria, times(0)).orderBy(ordenarFechaIncioPublicacionDesc);
        Assert.assertEquals(2, filtro.getExpressions().size());
        Assert.assertEquals(filtroEstado, filtro.getExpressions().get(0));
        Assert.assertEquals(filtroOrdenMarquesinaMayorCero, filtro.getExpressions().get(1));
        Assert.assertEquals(NOTICIAS_MOVIL, noticiasDestacadas);
    }

    @Test
    public void debeObtenerLasNoticiasActivasConMarquesinaIgualCero() {
        final List<NoticiaResumen> noticias = noticiaMovilStore.obtenerNoticias(0, 10);
        verify(criteria, times(1)).orderBy(ordenarFechaIncioPublicacionDesc);
        verify(criteria, times(0)).orderBy(ordenarMarquesinaAsc);
        Assert.assertEquals(2, filtro.getExpressions().size());
        Assert.assertEquals(filtroEstado, filtro.getExpressions().get(0));
        Assert.assertEquals(filtroOrdenMarquesinaIgualCero, filtro.getExpressions().get(1));
        Assert.assertEquals(NOTICIAS_RESUMEN, noticias);
    }
}