package ec.gob.sri.movil.persistencia.dao;

import ec.gob.sri.movil.api.enumeracion.Estado;
import ec.gob.sri.movil.persistencia.entidad.*;
import org.junit.Assert;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;

import javax.persistence.criteria.*;
import javax.persistence.metamodel.SingularAttribute;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.mock;

public class AgenciaPortalStoreTest extends AbstractCrudStore<AgenciaPortal> {

    private static final String NOMBRE_PROVINCIA = "Provincia";
    private static final List<AgenciaPortal> RESULTADOS = new ArrayList<>();

    @InjectMocks
    protected AgenciaPortalStore agenciaPortalStore;
    @Mock
    private Root<AgenciaPortal> rootAgenciaPortal;
    @Mock
    private Join<AgenciaPortal, CantonPortal> joinCanton;
    @Mock
    private Join<CantonPortal, ProvinciaPortal> joinProvincia;
    @Mock
    private Predicate filtroEstadoAgencia;
    @Mock
    private Predicate filtroMostrarMapa;
    @Mock
    private Predicate filtroNombreProvincia;

    @Override
    protected void inicializarOtrosMocks() {
        inicializarMetamodelo();
        configurarCriteriaBuilder();
        configurarCriteria();
        Mockito.when(rootAgenciaPortal.join(AgenciaPortal_.cantonPortal)).thenReturn(joinCanton);
        Mockito.when(joinCanton.join(CantonPortal_.provinciaPortal)).thenReturn(joinProvincia);
        Mockito.when(consulta.getResultList()).thenReturn(RESULTADOS);
    }

    @SuppressWarnings("unchecked")
    private void inicializarMetamodelo() {
        ProvinciaPortal_.nombre = mock(SingularAttribute.class);
        AgenciaPortal_.estadoAgencia = mock(SingularAttribute.class);
        AgenciaPortal_.mostrarMapa = mock(SingularAttribute.class);
    }

    private void configurarCriteriaBuilder() {
        Mockito.when(builder.equal(rootAgenciaPortal.get(AgenciaPortal_.estadoAgencia), Estado.ACT.CODIGO)).thenReturn(filtroEstadoAgencia);
        Mockito.when(builder.equal(rootAgenciaPortal.get(AgenciaPortal_.mostrarMapa), Boolean.TRUE)).thenReturn(filtroMostrarMapa);
        final Expression nombreProvinciaUpper = mock(Expression.class);
        Mockito.when(builder.upper(joinProvincia.get(ProvinciaPortal_.nombre))).thenReturn(nombreProvinciaUpper);
        Mockito.when(builder.equal(nombreProvinciaUpper, NOMBRE_PROVINCIA.toUpperCase())).thenReturn(filtroNombreProvincia);
    }

    private void configurarCriteria() {
        Mockito.when(criteria.from(AgenciaPortal.class)).thenReturn(rootAgenciaPortal);
        Mockito.when(criteria.select(rootAgenciaPortal)).thenReturn(criteria);
    }

    @Test
    public void debeTenerElGestorEntidadesInicializado() {
        Assert.assertEquals(gestorEntidades, agenciaPortalStore.getGestorEntidades());
    }

    @Test
    public void debeIndicarElTipoEntidad() {
        Assert.assertEquals(AgenciaPortal.class, agenciaPortalStore.getTipoEntidad());
    }

    @Test
    public void debeObtenerLasAgenciasPorNombreProvincia() {
        final List<AgenciaPortal> agencias = agenciaPortalStore.obtenerAgenciasProvincia(NOMBRE_PROVINCIA);
        Assert.assertEquals(3, filtro.getExpressions().size());
        Assert.assertEquals(filtroNombreProvincia, filtro.getExpressions().get(0));
        Assert.assertEquals(filtroEstadoAgencia, filtro.getExpressions().get(1));
        Assert.assertEquals(filtroMostrarMapa, filtro.getExpressions().get(2));
        Assert.assertEquals(RESULTADOS, agencias);
    }

    @Test
    public void debeObtenerLasAgenciasSinConsiderarNombreProvincia() {
        final List<AgenciaPortal> agencias = agenciaPortalStore.todos();
        Assert.assertEquals(2, filtro.getExpressions().size());
        Assert.assertEquals(filtroEstadoAgencia, filtro.getExpressions().get(0));
        Assert.assertEquals(filtroMostrarMapa, filtro.getExpressions().get(1));
        Assert.assertEquals(RESULTADOS, agencias);
    }
}
