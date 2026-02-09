package ec.gob.sri.movil.persistencia.dao;

import ec.gob.sri.movil.api.excepcion.NoResultadosException;
import ec.gob.sri.movil.persistencia.BasePit;
import ec.gob.sri.movil.persistencia.entidad.EstadoSistemaMovil;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

@Stateless
public class EstadoSistemaMovilStore extends BaseCrudStore<EstadoSistemaMovil, Long> {

    @Inject
    @BasePit
    private EntityManager gestorEntidades;

    @Override
    protected EntityManager getGestorEntidades() {
        return gestorEntidades;
    }

    @Override
    protected Class<EstadoSistemaMovil> getTipoEntidad() {
        return EstadoSistemaMovil.class;
    }

    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
    public EstadoSistemaMovil obtenerEstadoSistemaActual() throws NoResultadosException {
        final CriteriaBuilder generadorCriteria = gestorEntidades.getCriteriaBuilder();
        final CriteriaQuery<EstadoSistemaMovil> criteria = generadorCriteria.createQuery(EstadoSistemaMovil.class);
        final Root<EstadoSistemaMovil> fromEstadoSistema = criteria.from(EstadoSistemaMovil.class);
        criteria.select(fromEstadoSistema);
        return ejecutarConsulta(criteria);
    }

    private EstadoSistemaMovil ejecutarConsulta(final CriteriaQuery<EstadoSistemaMovil> criteria) throws NoResultadosException {
        final TypedQuery<EstadoSistemaMovil> consulta = gestorEntidades.createQuery(criteria);
        try {
            return consulta.getSingleResult();
        } catch (NoResultException e) {
            throw new NoResultadosException("No existen registros en la BDD del estado del sistema", e);
        } catch (NonUniqueResultException e) {
            throw new NoResultadosException("Existe más de un registro en la BDD del estado del sistema", e);
        }
    }

    public void actualizarEstadoSistemaMovil(final EstadoSistemaMovil estado){
        gestorEntidades.merge(estado);
    }
}
