package ec.gob.sri.movil.persistencia.dao;

import com.google.common.base.Optional;
import ec.gob.sri.movil.persistencia.BasePit;
import ec.gob.sri.movil.persistencia.entidad.ConsultaMovil;
import ec.gob.sri.movil.persistencia.entidad.ConsultaMovil_;
import ec.gob.sri.movil.persistencia.entidad.EstadoConsultaMovil;
import ec.gob.sri.movil.persistencia.entidad.EstadoConsultaMovil_;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.*;
import java.util.Date;
import java.util.List;
import java.util.logging.Logger;

import static java.lang.String.format;
import static java.util.logging.Level.FINEST;

@Stateless
public class ConsultaMovilStore extends BaseCrudStore<ConsultaMovil, Long> {

    private static final Logger LOG = Logger.getLogger(ConsultaMovilStore.class.getName());
    @Inject
    @BasePit
    private EntityManager gestorEntidades;

    @Override
    protected EntityManager getGestorEntidades() {
        return gestorEntidades;
    }

    @Override
    protected Class<ConsultaMovil> getTipoEntidad() {
        return ConsultaMovil.class;
    }

    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
    public List<String> obtenerConsultasMoviles() {
        final CriteriaBuilder generadorCriteria = gestorEntidades.getCriteriaBuilder();
        final CriteriaQuery<String> criteria = generadorCriteria.createQuery(String.class);
        final Root<ConsultaMovil> rootConsultaMovil = criteria.from(ConsultaMovil.class);
        criteria.select(rootConsultaMovil.get(ConsultaMovil_.identificador));
        final TypedQuery<String> consulta = gestorEntidades.createQuery(criteria);
        return consulta.getResultList();
    }

    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
    public Optional<ConsultaMovil> obtenerConsultaMovilVigente(final String nombre) {
        final CriteriaBuilder generadorCriteria = gestorEntidades.getCriteriaBuilder();
        final Date fechaActual = new Date();
        final CriteriaQuery<ConsultaMovil> criteria = generadorCriteria.createQuery(ConsultaMovil.class);
        final Root<ConsultaMovil> fromConsultaMovil = criteria.from(ConsultaMovil.class);
        final Join<ConsultaMovil, EstadoConsultaMovil> joinEstadoConsulta = fetchEstadoConsultaMovil(fromConsultaMovil);
        final Predicate identificadorYFechasDeEstadoCoincidan = generadorCriteria.conjunction();
        final List<Expression<Boolean>> filtro = identificadorYFechasDeEstadoCoincidan.getExpressions();
        filtro.add(generadorCriteria.equal(fromConsultaMovil.get(ConsultaMovil_.identificador), nombre));
        filtro.add(generadorCriteria.greaterThanOrEqualTo(joinEstadoConsulta.get(EstadoConsultaMovil_.fechaHasta), fechaActual));
        filtro.add(generadorCriteria.lessThanOrEqualTo(joinEstadoConsulta.get(EstadoConsultaMovil_.fechaDesde), fechaActual));
        criteria
                .select(fromConsultaMovil)
                .where(identificadorYFechasDeEstadoCoincidan);
        final TypedQuery<ConsultaMovil> consulta = gestorEntidades.createQuery(criteria);
        try {
            return Optional.of(consulta.getSingleResult());
        } catch (NoResultException e) {
            LOG.log(FINEST, format("No se encontraron resultados de ConsultaMovil para '%s'", nombre), e);
            return Optional.absent();
        }
    }

    private Join<ConsultaMovil, EstadoConsultaMovil> fetchEstadoConsultaMovil(Root<ConsultaMovil> fromConsultaMovil) {
        return (Join<ConsultaMovil, EstadoConsultaMovil>) fromConsultaMovil.fetch(ConsultaMovil_.estadoConsultaMovil);
    }
}
