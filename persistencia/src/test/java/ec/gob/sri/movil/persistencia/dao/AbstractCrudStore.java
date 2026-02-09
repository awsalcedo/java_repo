package ec.gob.sri.movil.persistencia.dao;

import org.junit.Before;
import org.mockito.Answers;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Expression;
import javax.persistence.criteria.Predicate;
import java.util.ArrayList;

public abstract class AbstractCrudStore<T> {

    @Mock(answer = Answers.RETURNS_MOCKS)
    protected EntityManager gestorEntidades;
    @Mock
    protected CriteriaBuilder builder;
    @Mock
    protected CriteriaQuery<T> criteria;
    @Mock
    protected TypedQuery<T> consulta;
    @Mock
    protected Predicate filtro;

    @Before
    public void init() {
        MockitoAnnotations.initMocks(this);
        Mockito.when(gestorEntidades.getCriteriaBuilder()).thenReturn(builder);
        Mockito.when(gestorEntidades.createQuery(criteria)).thenReturn(consulta);
        Mockito.when(builder.createQuery(Mockito.<Class<T>>anyObject())).thenReturn(criteria);
        Mockito.when(builder.conjunction()).thenReturn(filtro);
        Mockito.when(criteria.where(filtro)).thenReturn(criteria);
        Mockito.when(filtro.getExpressions()).thenReturn(new ArrayList<Expression<Boolean>>());
        inicializarOtrosMocks();
    }

    protected abstract void inicializarOtrosMocks();

}
