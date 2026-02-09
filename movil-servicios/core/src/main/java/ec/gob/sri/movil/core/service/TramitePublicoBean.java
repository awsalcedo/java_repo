package ec.gob.sri.movil.core.service;

import com.google.common.base.Optional;
import ec.gob.sri.movil.api.tramites.TramitePublico;
import ec.gob.sri.movil.core.EjbRemoto;
import ec.gob.sri.movil.core.util.FechaUtil;
import ec.gob.sri.tramites.api.consulta.TramitePublicoRemoto;
import ec.gob.sri.tramites.api.dto.TramiteDTO;
import ec.gob.sri.tramites.api.excepcion.NoResultadosException;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;
import java.util.List;
import java.util.logging.Logger;

import static java.lang.String.format;
import static java.util.logging.Level.FINE;

@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class TramitePublicoBean {

    private static final Logger LOG = Logger.getLogger(TramitePublicoBean.class.getName());

    @Inject
    @EjbRemoto
    private TramitePublicoRemoto tramitePublicoRemoto;
    @Inject
    private FechaUtil fechaUtil;

    @TransactionAttribute(TransactionAttributeType.NEVER)
    public Optional<TramitePublico> obtenerTramite(final String numeroTramite) {
        try {
            final List<TramiteDTO> tramites =tramitePublicoRemoto.obtenerTramitePublicoRemoto(numeroTramite);
            return retornarTramite(tramites);
        } catch (NoResultadosException e) {
            LOG.log(FINE, format("No se encontró tramite '%s'.", numeroTramite), e);
            return Optional.absent();
        }

    }

    private Optional<TramitePublico> retornarTramite(final List<TramiteDTO> tramites) {
        if (tramites.isEmpty()) {
            return Optional.absent();
        } else {
            final TramiteDTO tramiteDTO = tramites.get(0);
            return Optional.of(construirTramite(tramiteDTO));
        }
    }

    private TramitePublico construirTramite(final TramiteDTO tramiteDTO) {
        return new TramitePublico(
                tramiteDTO.getNumeroTramite(),
                tramiteDTO.getFechaIngreso(),
                tramiteDTO.getCodigoEstado().getDESCRIPCION(),
                tramiteDTO.getCodigoEstado().getDETALLE(),
                fechaUtil.ayer());
    }
}
