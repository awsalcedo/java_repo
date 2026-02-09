package ec.gob.sri.movil.persistencia.dao;

import ec.gob.sri.movil.api.excepcion.EntidadYaExisteException;
import ec.gob.sri.movil.api.excepcion.NoResultadosException;

import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.persistence.EntityExistsException;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import java.io.Serializable;
import java.util.List;

@TransactionAttribute(TransactionAttributeType.MANDATORY)
public abstract class BaseCrudStore<T, K extends Serializable> implements CrudStore<T, K> {

    protected abstract EntityManager getGestorEntidades();

    protected abstract Class<T> getTipoEntidad();

    @Override
    public void guardar(final T entidad) throws EntidadYaExisteException {
        try {
            getGestorEntidades().persist(entidad);
        } catch (EntityExistsException e) {
            throw new EntidadYaExisteException(String.format("La entidad %s ya existe previamente", entidad), e);
        }
    }

    @Override
    public T actualizar(final T entidad) {
        return getGestorEntidades().merge(entidad);
    }

    @Override
    public void eliminar(final T entidad) {
        getGestorEntidades().remove(entidad);
    }

    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
    @Override
    public T porCodigo(final K clavePrimaria) throws NoResultadosException {
        final T entidad = getGestorEntidades().find(getTipoEntidad(), clavePrimaria);
        if (null == entidad) {
            throw new NoResultadosException(
                    String.format("No existe una entidad del tipo '%s' con la clave primaria '%s'",
                            getTipoEntidad(), clavePrimaria));
        }
        return entidad;
    }

    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
    @Override
    public List<T> todos() {
        final CriteriaBuilder builder = getGestorEntidades().getCriteriaBuilder();
        final CriteriaQuery<T> query = builder.createQuery(getTipoEntidad());
        final Root<T> from = query.from(getTipoEntidad());
        query.select(from);
        final TypedQuery<T> executor = getGestorEntidades().createQuery(query);
        return executor.getResultList();
    }
}
