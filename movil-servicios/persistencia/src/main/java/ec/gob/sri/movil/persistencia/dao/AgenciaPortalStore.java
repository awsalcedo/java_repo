package ec.gob.sri.movil.persistencia.dao;

import ec.gob.sri.movil.api.enumeracion.Estado;
import ec.gob.sri.movil.persistencia.BasePit;
import ec.gob.sri.movil.persistencia.entidad.*;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.*;
import java.util.List;

@Stateless

public class AgenciaPortalStore extends BaseCrudStore<AgenciaPortal, Long> {

    private static final String ESTADO_ACTIVO = Estado.ACT.CODIGO;
    private static final Boolean MOSTRAR_MAPA = Boolean.TRUE;

    @Inject
    @BasePit
    private EntityManager gestorEntidades;

    @Override
    protected EntityManager getGestorEntidades() {
        return gestorEntidades;
    }

    @Override
    protected Class<AgenciaPortal> getTipoEntidad() {
        return AgenciaPortal.class;
    }

    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
    public List<AgenciaPortal> obtenerAgenciasProvincia(final String provincia) {
        final CriteriaBuilder builder = gestorEntidades.getCriteriaBuilder();
        final CriteriaQuery<AgenciaPortal> criteria = builder.createQuery(AgenciaPortal.class);
        final Root<AgenciaPortal> fromAgenciaPortal = criteria.from(AgenciaPortal.class);
        final Join<AgenciaPortal, CantonPortal> joinCanton = fromAgenciaPortal.join(AgenciaPortal_.cantonPortal);
        final Join<CantonPortal, ProvinciaPortal> joinProvincia = joinCanton.join(CantonPortal_.provinciaPortal);
        final Predicate estaActivaYSeDebeMostrarYCoincideProvincia = builder.conjunction();
        final List<Expression<Boolean>> condiciones = estaActivaYSeDebeMostrarYCoincideProvincia.getExpressions();
        condiciones.add(builder.equal(builder.upper(joinProvincia.get(ProvinciaPortal_.nombre)), provincia.toUpperCase()));
        condiciones.add(builder.equal(fromAgenciaPortal.get(AgenciaPortal_.estadoAgencia), ESTADO_ACTIVO));
        condiciones.add(builder.equal(fromAgenciaPortal.get(AgenciaPortal_.mostrarMapa), MOSTRAR_MAPA));
        criteria
                .select(fromAgenciaPortal)
                .where(estaActivaYSeDebeMostrarYCoincideProvincia);
        final TypedQuery<AgenciaPortal> consulta = gestorEntidades.createQuery(criteria);
        return consulta.getResultList();
    }

    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
    @Override
    public List<AgenciaPortal> todos() {
        final CriteriaBuilder builder = gestorEntidades.getCriteriaBuilder();
        final CriteriaQuery<AgenciaPortal> criteria = builder.createQuery(AgenciaPortal.class);
        final Root<AgenciaPortal> fromAgenciaPortal = criteria.from(AgenciaPortal.class);
        final Predicate estaActivaYSeDebeMostrar = builder.conjunction();
        final List<Expression<Boolean>> condiciones = estaActivaYSeDebeMostrar.getExpressions();
        condiciones.add(builder.equal(fromAgenciaPortal.get(AgenciaPortal_.estadoAgencia), ESTADO_ACTIVO));
        condiciones.add(builder.equal(fromAgenciaPortal.get(AgenciaPortal_.mostrarMapa), MOSTRAR_MAPA));
        criteria
                .select(fromAgenciaPortal)
                .where(estaActivaYSeDebeMostrar);
        final TypedQuery<AgenciaPortal> consulta = gestorEntidades.createQuery(criteria);
        return consulta.getResultList();
    }
}
