package ec.gob.sri.movil.persistencia.dao;

import ec.gob.sri.movil.api.excepcion.NoResultadosException;
import ec.gob.sri.movil.persistencia.BasePit;
import ec.gob.sri.movil.persistencia.entidad.BannerMovil;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.Query;

@Stateless
public class BannerMovilStore extends BaseCrudStore<BannerMovil, Long> {

    @Inject
    @BasePit
    private EntityManager gestorEntidades;

    @Override
    protected EntityManager getGestorEntidades() {
        return gestorEntidades;
    }

    @Override
    protected Class<BannerMovil> getTipoEntidad() {
        return BannerMovil.class;
    }

    @TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
    public BannerMovil obtenerBannerVigente() throws NoResultadosException {
        final Query consulta = gestorEntidades.createNamedQuery("BannerMovil.obtenerBannerVigente");
        consulta.setMaxResults(1);
        try {
            return (BannerMovil) consulta.getSingleResult();
        } catch (NoResultException e) {
            throw new NoResultadosException("No se encontró nungún BannerMovil activo", e);
        }
    }
}
