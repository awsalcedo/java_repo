package ec.gob.sri.movil.core.service;

import com.google.common.base.Optional;
import ec.gob.sri.movil.api.excepcion.NoResultadosException;
import ec.gob.sri.movil.api.general.EstadoConsulta;
import ec.gob.sri.movil.api.general.EstadoSistema;
import ec.gob.sri.movil.persistencia.dao.ConsultaMovilStore;
import ec.gob.sri.movil.persistencia.dao.EstadoSistemaMovilStore;
import ec.gob.sri.movil.persistencia.entidad.ConsultaMovil;
import ec.gob.sri.movil.persistencia.entidad.EstadoConsultaMovil;
import ec.gob.sri.movil.persistencia.entidad.EstadoSistemaMovil;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Logger;

import static java.util.logging.Level.FINE;
import static java.util.logging.Level.SEVERE;

@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class EstadoMovilBean {

    private static final Logger LOG = Logger.getLogger(EstadoMovilBean.class.getSimpleName());

    @Inject
    private ConsultaMovilStore consultaMovilStore;
    @Inject
    private EstadoSistemaMovilStore estadoSistemaMovilStore;

    /**
     * Obtiene el resumen del estado del sistema.
     *
     * @return Estado del sistema.
     */
    @TransactionAttribute(TransactionAttributeType.NEVER)
    public EstadoSistema obtenerEstadoSistema() {
        final EstadoSistema estadoSistema = new EstadoSistema();
        DateFormat df = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
        try {
            EstadoSistemaMovil estadoSistemaMovil = estadoSistemaMovilStore.obtenerEstadoSistemaActual();
            estadoSistema.setFechaInfoAgencias(df.parse(df.format(estadoSistemaMovil.getFechaInformacionAgencias())));
            estadoSistema.setFechaEstado(df.parse(df.format(estadoSistemaMovil.getFechaEstado())));
            estadoSistema.setFechaBanner(df.parse(df.format(estadoSistemaMovil.getFechaBanner())));
            estadoSistema.setHabilitado(estadoSistemaMovil.isHabilitado());
        } catch (NoResultadosException e) {
            LOG.log(SEVERE, "Error de lectura de la base de datos", e);
        } catch (ParseException e) {
            LOG.log(SEVERE, "Error al parsear la fecha de la tabla", e);
        }
        return estadoSistema;
    }

    /**
     * Obtiene el estado de las consultas moviles para la disponibilidad en la aplicacion movil.
     *
     * @return Estado de las consultas.
     */
    @TransactionAttribute(TransactionAttributeType.NEVER)
    public List<EstadoConsulta> obtenerEstadoConsultas() {
        final List<EstadoConsulta> estadoConsultas = new ArrayList<>();
        final List<String> consultas = consultaMovilStore.obtenerConsultasMoviles();
        LOG.log(FINE, consultas.toString());
        if (!consultas.isEmpty()) {
            for (String consulta : consultas) {
                final EstadoConsulta estadoConsulta = crearEstadoConsulta();
                final Optional<ConsultaMovil> consultaMovilOptional = consultaMovilStore.obtenerConsultaMovilVigente(consulta);
                estadoConsulta.setIdConsulta(consulta);
                if (consultaMovilOptional.isPresent()) {
                    final ConsultaMovil consultaMovil = consultaMovilOptional.get();
                    if (consultaMovil.getEstadoConsultaMovil().isEmpty()) {
                        estadoConsulta.setHabilitada(true);
                    } else {
                        final EstadoConsultaMovil estadoConsultaMovil = consultaMovil.getEstadoConsultaMovil().get(0);
                        estadoConsulta.setMensajeSecundario(estadoConsultaMovil.getMensajeSecundario());
                        estadoConsulta.setHabilitada(estadoConsultaMovil.isHabilitada());
                    }
                } else {
                    estadoConsulta.setHabilitada(true);
                }
                estadoConsultas.add(estadoConsulta);
            }
        }
        return estadoConsultas;
    }

	private EstadoConsulta crearEstadoConsulta() {
		return new EstadoConsulta();
	}

    public void actualizarFechaEstadoSistemaMovil() {
        try {
            EstadoSistemaMovil estadoSistemaMovil = estadoSistemaMovilStore.obtenerEstadoSistemaActual();
            estadoSistemaMovil.setFechaInformacionAgencias(new Date());
            estadoSistemaMovilStore.actualizarEstadoSistemaMovil(estadoSistemaMovil);
        } catch (NoResultadosException e) {
            LOG.log(SEVERE, "Error de lectura de la base de datos", e);
        }
    }
}
