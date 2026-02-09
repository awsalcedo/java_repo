package ec.gob.sri.movil.persistencia.dao;

import ec.gob.sri.movil.api.comun.Imagen;
import ec.gob.sri.movil.api.enumeracion.Estado;
import ec.gob.sri.movil.api.excepcion.NoResultadosException;
import ec.gob.sri.movil.api.noticia.Noticia;
import ec.gob.sri.movil.api.noticia.NoticiaResumen;
import ec.gob.sri.movil.persistencia.BasePit;
import ec.gob.sri.movil.persistencia.entidad.NoticiaPortal;
import ec.gob.sri.movil.persistencia.entidad.NoticiaPortal_;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.*;
import java.util.List;

@Stateless
public class NoticiaPortalStore extends BaseCrudStore<NoticiaPortal, Long> {

    public static final int NOTICIA_DESTACADA = 1;
    public static final int NOTICIA_NO_DESTACADA = 0;
    private static final int MARQUESINA = 0;
    private static final String ESTADO_ACTIVO = Estado.ACT.CODIGO;
    @Inject
    @BasePit
    private EntityManager gestorEntidades;

    @Override
    protected EntityManager getGestorEntidades() {
        return gestorEntidades;
    }

    @Override
    protected Class<NoticiaPortal> getTipoEntidad() {
        return NoticiaPortal.class;
    }

    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
    public List<Noticia> obtenerDestacadas(final int maximoDestacadas) {
        final CriteriaBuilder generadorCriteria = gestorEntidades.getCriteriaBuilder();
        final CriteriaQuery<Noticia> criteria = generadorCriteria.createQuery(Noticia.class);
        final Root<NoticiaPortal> fromNoticiaPortal = criteria.from(NoticiaPortal.class);
        final Predicate activaMarquesinaMayorCero = generadorCriteria.conjunction();
        final Order fechaDescendente = generadorCriteria.desc(fromNoticiaPortal.get(NoticiaPortal_.fechaIncioPublicacion));
        activaMarquesinaMayorCero.getExpressions().add(generadorCriteria.equal(fromNoticiaPortal.get(NoticiaPortal_.estado), ESTADO_ACTIVO));
        activaMarquesinaMayorCero.getExpressions().add(generadorCriteria.gt(fromNoticiaPortal.get(NoticiaPortal_.ordenMarquesina), MARQUESINA));
        criteria
                .multiselect(
                        fromNoticiaPortal.get(NoticiaPortal_.identificador),
                        fromNoticiaPortal.get(NoticiaPortal_.fechaIncioPublicacion),
                        fromNoticiaPortal.get(NoticiaPortal_.titulo),
                        fromNoticiaPortal.get(NoticiaPortal_.descripcionGrande),
                        fromNoticiaPortal.get(NoticiaPortal_.imagen),
                        generadorCriteria.literal(NOTICIA_DESTACADA))
                .where(activaMarquesinaMayorCero)
                .orderBy(fechaDescendente);
        final TypedQuery<Noticia> consulta = gestorEntidades.createQuery(criteria);
        consulta.setMaxResults(maximoDestacadas);
        return consulta.getResultList();
    }

    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
    public List<Long> obtenerIdsDestacadas(final int maximoDestacadas) {
        final CriteriaBuilder generadorCriteria = gestorEntidades.getCriteriaBuilder();
        final CriteriaQuery<Long> criteria = generadorCriteria.createQuery(Long.class);
        final Root<NoticiaPortal> rootNoticiaPortal = criteria.from(NoticiaPortal.class);
        final Predicate activaMarquesinaMayorCero = generadorCriteria.conjunction();
        final Order fechaDescendente = generadorCriteria.desc(rootNoticiaPortal.get(NoticiaPortal_.fechaIncioPublicacion));
        activaMarquesinaMayorCero.getExpressions().add(generadorCriteria.equal(rootNoticiaPortal.get(NoticiaPortal_.estado), ESTADO_ACTIVO));
        activaMarquesinaMayorCero.getExpressions().add(generadorCriteria.gt(rootNoticiaPortal.get(NoticiaPortal_.ordenMarquesina), MARQUESINA));
        criteria
                .select(rootNoticiaPortal.get(NoticiaPortal_.identificador))
                .where(activaMarquesinaMayorCero)
                .orderBy(fechaDescendente);
        final TypedQuery<Long> consulta = gestorEntidades.createQuery(criteria);
        consulta.setMaxResults(maximoDestacadas);
        return consulta.getResultList();
    }

    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
    public List<NoticiaResumen> obtenerNoticiasExcluyendoLaLista(final List<Long> idsDestacadas, final int inicio, final int cantidad) {
        final CriteriaBuilder generadorCriteria = gestorEntidades.getCriteriaBuilder();
        final CriteriaQuery<NoticiaResumen> criteria = generadorCriteria.createQuery(NoticiaResumen.class);
        final Root<NoticiaPortal> fromNoticiaPortal = criteria.from(NoticiaPortal.class);
        final Predicate activaConIdNoEnLista = generadorCriteria.conjunction();
        final Order fechaDescendente = generadorCriteria.desc(fromNoticiaPortal.get(NoticiaPortal_.fechaIncioPublicacion));
        activaConIdNoEnLista.getExpressions().add(generadorCriteria.equal(fromNoticiaPortal.get(NoticiaPortal_.estado), ESTADO_ACTIVO));
        if (!idsDestacadas.isEmpty()) {
            activaConIdNoEnLista.getExpressions().add(fromNoticiaPortal.get(NoticiaPortal_.identificador).in(idsDestacadas).not());
        }
        criteria
                .multiselect(
                        fromNoticiaPortal.get(NoticiaPortal_.identificador),
                        fromNoticiaPortal.get(NoticiaPortal_.fechaIncioPublicacion),
                        fromNoticiaPortal.get(NoticiaPortal_.titulo))
                .where(activaConIdNoEnLista)
                .orderBy(fechaDescendente);
        final TypedQuery<NoticiaResumen> consulta = gestorEntidades.createQuery(criteria);
        consulta.setFirstResult(inicio);
        consulta.setMaxResults(cantidad);
        return consulta.getResultList();
    }

    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
    public Imagen obtenerImagen(final Long identificador) throws NoResultadosException {
        final CriteriaBuilder generadorCriteria = gestorEntidades.getCriteriaBuilder();
        final CriteriaQuery<Imagen> criteria = generadorCriteria.createQuery(Imagen.class);
        final Root<NoticiaPortal> fromNoticiaPortal = criteria.from(NoticiaPortal.class);
        final Predicate identificadorCoincide = generadorCriteria.equal(fromNoticiaPortal.get(NoticiaPortal_.identificador), identificador);
        criteria
                .multiselect(fromNoticiaPortal.get(NoticiaPortal_.imagen))
                .where(identificadorCoincide);
        final TypedQuery<Imagen> consulta = gestorEntidades.createQuery(criteria);
        try {
            return consulta.getSingleResult();
        } catch (NoResultException e) {
            throw new NoResultadosException(String.format("No existe Imagen con el ID: %d", identificador), e);
        }
    }

    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
    public Noticia obtenerNoticia(final Long identificador) throws NoResultadosException {
        final CriteriaBuilder generadorCriteria = gestorEntidades.getCriteriaBuilder();
        final CriteriaQuery<Noticia> criteria = generadorCriteria.createQuery(Noticia.class);
        final Root<NoticiaPortal> fromNoticiaPortal = criteria.from(NoticiaPortal.class);
        final Predicate identificadorCoincide = generadorCriteria.equal(fromNoticiaPortal.get(NoticiaPortal_.identificador), identificador);
        final Predicate marquesinaMayorCero = generadorCriteria.gt(fromNoticiaPortal.get(NoticiaPortal_.ordenMarquesina), 0);
        criteria
                .multiselect(
                        fromNoticiaPortal.get(NoticiaPortal_.identificador),
                        fromNoticiaPortal.get(NoticiaPortal_.fechaIncioPublicacion),
                        fromNoticiaPortal.get(NoticiaPortal_.titulo),
                        fromNoticiaPortal.get(NoticiaPortal_.descripcionGrande),
                        generadorCriteria.selectCase()
                                .when(marquesinaMayorCero, NOTICIA_DESTACADA)
                                .otherwise(NOTICIA_NO_DESTACADA))
                .where(identificadorCoincide);
        final TypedQuery<Noticia> consulta = gestorEntidades.createQuery(criteria);
        try {
            return consulta.getSingleResult();
        } catch (NoResultException e) {
            throw new NoResultadosException(String.format("No existe Noticia con el ID: %d", identificador), e);
        }
    }
}
