package ec.gob.sri.movil.core.service;

import ec.gob.sri.movil.api.facturacion.EstadoTributario;
import ec.gob.sri.movil.api.facturacion.Obligacion;
import ec.gob.sri.movil.core.ServicioRmi;
import ec.gov.sri.facturacion.comun.model.Contribuyente;
import ec.gov.sri.facturacion.comun.model.MotivoListaBlanca;
import ec.gov.sri.facturacion.comun.servicio.ServicioConsultas;
import ec.gov.sri.facturacion.comun.servicio.ServicioContribuyente;
import ec.gov.sri.facturacion.exception.ServicioException;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import static ec.gov.sri.facturacion.util.global.Constantes.OBLIGACIONES_PENDIENTES;

@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class EstadoTributarioBean {

    private static final Logger LOGGER = Logger.getLogger(EstadoTributarioBean.class.toString());

    @Inject
    @ServicioRmi
    private ServicioContribuyente servicioContribuyente;
    @Inject
    @ServicioRmi
    private ServicioConsultas servicioConsultas;

    @TransactionAttribute(TransactionAttributeType.NEVER)
    public EstadoTributario obtenerEstadoTributario(final String ruc) {
        try {
            final Contribuyente contribuyente = servicioContribuyente.obtenerDatosContribuyente(ruc);
            if (contribuyente != null) {
                final EstadoTributario estadoTributario = new EstadoTributario();
                estadoTributario.setRuc(ruc);
                estadoTributario.setRazonSocial(contribuyente.getRazonSocial());
                obtenerDescripcion(estadoTributario, contribuyente);
                estadoTributario.setPlazoVigenciaDoc(contribuyente.getValidezAutorizacion());
                estadoTributario.setClaseContribuyente(contribuyente.getNombreClaseContribuyente());
                return estadoTributario;
            }
        } catch (ServicioException e) {
            LOGGER.log(Level.SEVERE, "Error al obtener los datos del contribuyente ", e);
        }
        return null;
    }

    private void obtenerDescripcion(final EstadoTributario estadoTributario, final Contribuyente contribuyente) {
        String estado = servicioContribuyente.obtenerEstadoTributario(contribuyente);
        if (estado == null) {
            if ("SI".equals(contribuyente.getListaBlanca())) {
                estado = "AL DIA EN SUS OBLIGACIONES";
            } else {
                estado = contribuyente.getEstadoContribuyenteNoActivo() == null ? OBLIGACIONES_PENDIENTES : contribuyente.getEstadoContribuyenteNoActivo();
            }
        }
        estadoTributario.setDescripcion(estado);
        if (!"SI".equals(contribuyente.getListaBlanca()) && OBLIGACIONES_PENDIENTES.equals(contribuyente.getEstadoContribuyenteNoActivo())) {
            asignarObligacionesPendientes(estadoTributario);
        }
    }

    private void asignarObligacionesPendientes(final EstadoTributario estadoTributario) {
        final List<MotivoListaBlanca> motivos = servicioConsultas.consultarMotivosNoListaBlanca(estadoTributario.getRuc());
        if (motivos != null && !motivos.isEmpty()) {
            final List<Obligacion> obligaciones = new ArrayList<>();
            for (MotivoListaBlanca motivo : motivos) {
                asignarPeriodosPorObligacion(obligaciones, motivo);
            }
            estadoTributario.setObligacionesPendientes(obligaciones);
        }
    }

    private void asignarPeriodosPorObligacion(final List<Obligacion> obligaciones, final MotivoListaBlanca motivo) {
        Obligacion obligacion = null;
        List<String> periodos = null;
        for (Obligacion obligacionTmp : obligaciones) {
            if (obligacionTmp.getDescripcion().equals(motivo.getMensaje())) {
                obligacion = obligacionTmp;
                periodos = obligacion.getPeriodos();
                break;
            }
        }
        if (obligacion == null) {
            obligacion = new Obligacion();
            obligacion.setDescripcion(motivo.getMensaje());
            periodos = new ArrayList<>();
        } else {
            obligaciones.remove(obligacion);
        }
        if (motivo.getPeriodo() != null) {
            periodos.add(motivo.getPeriodo());
        }
        obligacion.setPeriodos(periodos);
        obligaciones.add(obligacion);
    }
}
