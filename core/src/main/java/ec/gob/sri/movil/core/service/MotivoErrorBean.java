package ec.gob.sri.movil.core.service;

import ec.gob.sri.movil.api.excepcion.NoResultadosException;
import ec.gob.sri.movil.persistencia.dao.MotivoErrorStore;
import ec.gob.sri.movil.persistencia.entidad.MotivoError;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;
import java.util.logging.Logger;

import static java.util.logging.Level.FINE;

@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class MotivoErrorBean {

    private static final Logger LOG = Logger.getLogger(MotivoErrorBean.class.getName());
    @Inject
    private MotivoErrorStore motivoErrorStore;

    @TransactionAttribute(TransactionAttributeType.NEVER)
    public String obtenerDetalleError(final String codigo) {
        try {
            final MotivoError motivoError = motivoErrorStore.porCodigo(codigo);
            return motivoError.getMensaje();
        } catch (NoResultadosException e) {
            LOG.log(FINE, String.format("No se encontró detalle de error con código %s", codigo), e);
            return null;
        }
    }
}
