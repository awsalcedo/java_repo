package ec.gob.sri.movil.persistencia.dao;

import ec.gob.sri.movil.persistencia.BasePit;
import ec.gob.sri.movil.persistencia.entidad.ParametroMovil;
import ec.gob.sri.movil.persistencia.entidad.ParametroMovil_;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

@Stateless
public class ParametroMovilStore extends BaseCrudStore<ParametroMovil, Long> {

    @Inject
    @BasePit
    private EntityManager gestorEntidades;

    @Override
    protected EntityManager getGestorEntidades() {
        return gestorEntidades;
    }

    @Override
    protected Class<ParametroMovil> getTipoEntidad() {
        return ParametroMovil.class;
    }

    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
    public ParametroMovil obtenerPorNombre(final String nombreParametro) {
        final CriteriaBuilder generadorCriteria = gestorEntidades.getCriteriaBuilder();
        final CriteriaQuery<ParametroMovil> criteria = generadorCriteria.createQuery(ParametroMovil.class);
        final Root<ParametroMovil> fromParametroMovil = criteria.from(ParametroMovil.class);
        final Predicate nombreParametroEsIgual = generadorCriteria.conjunction();
        nombreParametroEsIgual.getExpressions().add(generadorCriteria.equal(fromParametroMovil.get(ParametroMovil_.nombreParametro), nombreParametro));
        criteria
                .select(fromParametroMovil)
                .where(nombreParametroEsIgual);
        final TypedQuery<ParametroMovil> consulta = gestorEntidades.createQuery(criteria);
        return consulta.getSingleResult();
    }
}
