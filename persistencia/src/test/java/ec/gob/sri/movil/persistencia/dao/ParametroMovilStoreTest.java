package ec.gob.sri.movil.persistencia.dao;

import ec.gob.sri.movil.persistencia.entidad.ParametroMovil;
import ec.gob.sri.movil.persistencia.entidad.ParametroMovil_;
import org.junit.Assert;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import javax.persistence.metamodel.SingularAttribute;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class ParametroMovilStoreTest extends AbstractCrudStore<ParametroMovil> {

    private static final String NOMBRE_PARAMETRO = "parametro";
    private static final ParametroMovil PARAMETRO_MOVIL = new ParametroMovil();

    @InjectMocks
    protected ParametroMovilStore parametroMovilStore;
    @Mock
    private Root<ParametroMovil> rootConsulta;
    @Mock
    private Predicate filtroNombreParametro;

    @Override
    protected void inicializarOtrosMocks() {
        inicializarMetamodelo();
        configurarCriteriaBuilder();
        configurarCriteria();
        when(consulta.getSingleResult()).thenReturn(PARAMETRO_MOVIL);
    }

    @SuppressWarnings("unchecked")
    private void inicializarMetamodelo() {
        ParametroMovil_.nombreParametro = mock(SingularAttribute.class);
    }

    private void configurarCriteriaBuilder() {
        when(builder.equal(rootConsulta.get(ParametroMovil_.nombreParametro), NOMBRE_PARAMETRO)).thenReturn(filtroNombreParametro);
    }

    private void configurarCriteria() {
        when(criteria.from(ParametroMovil.class)).thenReturn(rootConsulta);
        when(criteria.select(rootConsulta)).thenReturn(criteria);
    }

    @Test
    public void debeTenerElGestorEntidadesInicializado() {
        Assert.assertEquals(gestorEntidades, parametroMovilStore.getGestorEntidades());
    }

    @Test
    public void debeIndicarElTipoEntidad() {
        Assert.assertEquals(ParametroMovil.class, parametroMovilStore.getTipoEntidad());
    }

    @Test
    public void debeAnotarLosMetodosDeConsultaComoNoTransaccionales() throws NoSuchMethodException {
        Assert.assertEquals(TransactionAttributeType.NOT_SUPPORTED,
                ParametroMovilStore.class.getDeclaredMethod("obtenerPorNombre", String.class)
                        .getAnnotation(TransactionAttribute.class).value());
    }

    @Test
    public void debeObtenerLaParametroMovilVigentePorNombre() {
        final ParametroMovil consultaMovil = parametroMovilStore.obtenerPorNombre(NOMBRE_PARAMETRO);
        Assert.assertEquals(1, filtro.getExpressions().size());
        Assert.assertEquals(filtroNombreParametro, filtro.getExpressions().get(0));
        Assert.assertEquals(PARAMETRO_MOVIL, consultaMovil);
    }
}