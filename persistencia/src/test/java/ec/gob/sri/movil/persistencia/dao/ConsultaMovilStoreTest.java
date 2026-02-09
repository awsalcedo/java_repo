package ec.gob.sri.movil.persistencia.dao;

import com.google.common.base.Optional;
import ec.gob.sri.movil.persistencia.entidad.ConsultaMovil;
import ec.gob.sri.movil.persistencia.entidad.ConsultaMovil_;
import ec.gob.sri.movil.persistencia.entidad.EstadoConsultaMovil;
import ec.gob.sri.movil.persistencia.entidad.EstadoConsultaMovil_;
import org.hamcrest.CoreMatchers;
import org.junit.Assert;
import org.junit.Ignore;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import javax.persistence.TypedQuery;
import javax.persistence.criteria.*;
import javax.persistence.metamodel.SingularAttribute;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static org.hamcrest.CoreMatchers.is;
import static org.junit.Assert.assertThat;
import static org.mockito.Matchers.any;
import static org.mockito.Matchers.eq;
import static org.mockito.Mockito.*;

public class ConsultaMovilStoreTest extends AbstractCrudStore<ConsultaMovil> {

    private static final String IDENTIFICADOR = "identificador";
    private static final ConsultaMovil CONSULTA_MOVIL = new ConsultaMovil();
    private static final List<String> CONSULTA_MOVIL_IDS = new ArrayList<>();

    @InjectMocks
    protected ConsultaMovilStore consultaMovilStore;
    @Mock
    protected CriteriaQuery<String> criteriaIds;
    @Mock
    protected TypedQuery<String> consultaIds;
    @Mock
    private Root<ConsultaMovil> rootConsulta;
    @Mock
    private ListJoin<ConsultaMovil, EstadoConsultaMovil> joinEstado;
    @Mock
    private Predicate filtroIdentificador;
    @Mock
    private Predicate filtroFechaDesde;
    @Mock
    private Predicate filtroFechaHasta;

    @Override
    protected void inicializarOtrosMocks() {
        inicializarMetamodelo();
        configurarCriteriaBuilder();
        configurarCriteria();
        when(rootConsulta.join(ConsultaMovil_.estadoConsultaMovil)).thenReturn(joinEstado);
        when(consulta.getSingleResult()).thenReturn(CONSULTA_MOVIL);
    }

    @SuppressWarnings("unchecked")
    private void inicializarMetamodelo() {
        ConsultaMovil_.identificador = mock(SingularAttribute.class);
        EstadoConsultaMovil_.fechaHasta = mock(SingularAttribute.class);
        EstadoConsultaMovil_.fechaDesde = mock(SingularAttribute.class);
    }

    private void configurarCriteriaBuilder() {
        when(builder.equal(rootConsulta.get(ConsultaMovil_.identificador), IDENTIFICADOR)).thenReturn(filtroIdentificador);
        when(builder.greaterThanOrEqualTo(eq(joinEstado.get(EstadoConsultaMovil_.fechaHasta)), any(Date.class))).thenReturn(filtroFechaHasta);
        when(builder.lessThanOrEqualTo(eq(joinEstado.get(EstadoConsultaMovil_.fechaDesde)), any(Date.class))).thenReturn(filtroFechaDesde);
    }

    private void configurarCriteria() {
        when(criteria.from(ConsultaMovil.class)).thenReturn(rootConsulta);
        when(criteria.distinct(true)).thenReturn(criteria);
        when(criteria.select(rootConsulta)).thenReturn(criteria);
    }

    @Test
    public void debeTenerElGestorEntidadesInicializado() {
        Assert.assertEquals(gestorEntidades, consultaMovilStore.getGestorEntidades());
    }

    @Test
    public void debeIndicarElTipoEntidad() {
        Assert.assertEquals(ConsultaMovil.class, consultaMovilStore.getTipoEntidad());
    }

    @Test
    @Ignore
    public void debeObtenerLaConsultaMovilVigentePorNombre() {
        final Optional<ConsultaMovil> consultaMovilOptional = consultaMovilStore.obtenerConsultaMovilVigente(IDENTIFICADOR);
        assertThat(filtro.getExpressions().size(), is(3));
        assertThat(filtro.getExpressions().get(0), CoreMatchers.<Expression<Boolean>>is(filtroIdentificador));
        assertThat(filtro.getExpressions().get(1), CoreMatchers.<Expression<Boolean>>is(filtroFechaHasta));
        assertThat(filtro.getExpressions().get(2), CoreMatchers.<Expression<Boolean>>is(filtroFechaDesde));
        assertThat(consultaMovilOptional.get(), is(CONSULTA_MOVIL));
    }

    @Test
    @Ignore
    public void debeObtenerLosIdsDeConsultaMoviles() {
        configurarConsultaIds();
        final List<String> resultadosIds = consultaMovilStore.obtenerConsultasMoviles();
        verify(consultaIds, times(1)).getResultList();
        verify(criteriaIds, times(1)).select(rootConsulta.get(ConsultaMovil_.identificador));
        verify(criteriaIds, times(0)).where();
        verify(criteriaIds, times(0)).where(any(Predicate.class));
        Assert.assertEquals(CONSULTA_MOVIL_IDS, resultadosIds);
    }

    private void configurarConsultaIds() {
        when(builder.createQuery(String.class)).thenReturn(criteriaIds);
        when(criteriaIds.from(ConsultaMovil.class)).thenReturn(rootConsulta);
        when(gestorEntidades.createQuery(criteriaIds)).thenReturn(consultaIds);
        when(consultaIds.getResultList()).thenReturn(CONSULTA_MOVIL_IDS);
    }
}
