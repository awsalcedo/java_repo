package ec.gob.sri.movil.persistencia.dao;

import ec.gob.sri.movil.api.comun.Imagen;
import ec.gob.sri.movil.api.enumeracion.Estado;
import ec.gob.sri.movil.api.excepcion.NoResultadosException;
import ec.gob.sri.movil.api.noticia.Noticia;
import ec.gob.sri.movil.api.noticia.NoticiaResumen;
import ec.gob.sri.movil.persistencia.BasePit;
import ec.gob.sri.movil.persistencia.entidad.*;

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
// pit_noticia_movil.xml
public class NoticiaMovilStore extends BaseCrudStore<NoticiaMovil, Long> {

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
    protected Class<NoticiaMovil> getTipoEntidad() {
        return NoticiaMovil.class;
    }

    @SuppressWarnings("CPD-START")
    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
    public List<Noticia> obtenerDestacadas() {
        final CriteriaBuilder generadorCriteria = gestorEntidades.getCriteriaBuilder();
        final CriteriaQuery<Noticia> criteria = generadorCriteria.createQuery(Noticia.class);
        final Root<NoticiaMovil> rootNoticiaMovil = criteria.from(NoticiaMovil.class);
        final Join<NoticiaMovil, NoticiaPortal> joinNoticiaPortal = rootNoticiaMovil.join(NoticiaMovil_.noticiaPortal);
        final Predicate activaMarquesinaMayorCero = generadorCriteria.conjunction();
        final Order marquesinaAscendente = generadorCriteria.asc(rootNoticiaMovil.get(NoticiaMovil_.ordenMarquesina));
        activaMarquesinaMayorCero.getExpressions().add(generadorCriteria.equal(rootNoticiaMovil.get(NoticiaMovil_.estado), ESTADO_ACTIVO));
        activaMarquesinaMayorCero.getExpressions().add(generadorCriteria.gt(rootNoticiaMovil.get(NoticiaMovil_.ordenMarquesina), MARQUESINA));
        criteria
                .multiselect(
                        rootNoticiaMovil.get(NoticiaMovil_.identificador),
                        rootNoticiaMovil.get(NoticiaMovil_.fecha),
                        rootNoticiaMovil.get(NoticiaMovil_.titulo),
                        rootNoticiaMovil.get(NoticiaMovil_.contenido),
                        rootNoticiaMovil.get(NoticiaMovil_.presentarNoticiaPortal),
                        rootNoticiaMovil.get(NoticiaMovil_.contentType),
                        rootNoticiaMovil.get(NoticiaMovil_.imagen),
                        joinNoticiaPortal.get(NoticiaPortal_.imagen),
                        generadorCriteria.literal(NOTICIA_DESTACADA))
                .where(activaMarquesinaMayorCero)
                .orderBy(marquesinaAscendente);
        final TypedQuery<Noticia> consulta = gestorEntidades.createQuery(criteria);
        return consulta.getResultList();
    }

    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
    public List<NoticiaResumen> obtenerNoticias(final int inicio, final int cantidad) {
        final CriteriaBuilder generadorCriteria = gestorEntidades.getCriteriaBuilder();
        final CriteriaQuery<NoticiaResumen> criteria = generadorCriteria.createQuery(NoticiaResumen.class);
        final Root<NoticiaMovil> fromNoticiaMovilJoinPortal = criteria.from(NoticiaMovil.class);
        final Join<NoticiaMovil, NoticiaPortal> joinNoticiaPortal = fromNoticiaMovilJoinPortal.join(NoticiaMovil_.noticiaPortal);
        final Predicate activaMarquesinaCero = generadorCriteria.conjunction();
        final Order fechaDescendente = generadorCriteria.desc(joinNoticiaPortal.get(NoticiaPortal_.fechaIncioPublicacion));
        activaMarquesinaCero.getExpressions().add(generadorCriteria.equal(fromNoticiaMovilJoinPortal.get(NoticiaMovil_.estado), ESTADO_ACTIVO));
        activaMarquesinaCero.getExpressions().add(generadorCriteria.equal(fromNoticiaMovilJoinPortal.get(NoticiaMovil_.ordenMarquesina), MARQUESINA));
        criteria
                .multiselect(
                        fromNoticiaMovilJoinPortal.get(NoticiaMovil_.identificador),
                        fromNoticiaMovilJoinPortal.get(NoticiaMovil_.fecha),
                        fromNoticiaMovilJoinPortal.get(NoticiaMovil_.titulo))
                .where(activaMarquesinaCero)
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
        final Root<NoticiaMovil> rootNoticiaMovil = criteria.from(NoticiaMovil.class);
        final Join<NoticiaMovil, NoticiaPortal> joinNoticiaPortal = rootNoticiaMovil.join(NoticiaMovil_.noticiaPortal);
        final Predicate identificadorCoincide = generadorCriteria.equal(rootNoticiaMovil.get(NoticiaMovil_.identificador), identificador);
        criteria
                .multiselect(
                        rootNoticiaMovil.get(NoticiaMovil_.contentType),
                        rootNoticiaMovil.get(NoticiaMovil_.imagen),
                        joinNoticiaPortal.get(NoticiaPortal_.imagen))
                .where(identificadorCoincide);
        final TypedQuery<Imagen> consulta = gestorEntidades.createQuery(criteria);
        try {
            return consulta.getSingleResult();
        } catch (NoResultException e) {
            throw new NoResultadosException(String.format("No existe Imagen con el ID: %d", identificador), e);
        }
    }

    @SuppressWarnings("CPD-END")
    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
    public Noticia obtenerNoticia(final Long identificador) throws NoResultadosException {
        final CriteriaBuilder generadorCriteria = gestorEntidades.getCriteriaBuilder();
        final CriteriaQuery<Noticia> criteria = generadorCriteria.createQuery(Noticia.class);
        final Root<NoticiaMovil> fromNoticiaMovil = criteria.from(NoticiaMovil.class);
        final Predicate identificadorCoincide = generadorCriteria.equal(fromNoticiaMovil.get(NoticiaMovil_.identificador), identificador);
        final Predicate marquesinaMayorCero = generadorCriteria.gt(fromNoticiaMovil.get(NoticiaMovil_.ordenMarquesina), 0);
        criteria
                .multiselect(
                        fromNoticiaMovil.get(NoticiaMovil_.identificador),
                        fromNoticiaMovil.get(NoticiaMovil_.fecha),
                        fromNoticiaMovil.get(NoticiaMovil_.titulo),
                        fromNoticiaMovil.get(NoticiaMovil_.contenido),
                        fromNoticiaMovil.get(NoticiaMovil_.presentarNoticiaPortal),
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
