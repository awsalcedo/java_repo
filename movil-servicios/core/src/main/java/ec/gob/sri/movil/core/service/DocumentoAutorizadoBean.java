/*
 * Clase DocumentoAutorizadoBean.java 10 de mayo de 2018
 * Copyright 2018 Servicio de Rentas Internas.
 * Todos los derechos reservados.
 */
package ec.gob.sri.movil.core.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;

import ec.gob.sri.movil.api.comun.Tributario;
import ec.gob.sri.movil.api.enumeracion.TipoDocumento;
import ec.gob.sri.movil.api.facturacion.Documento;
import ec.gob.sri.movil.api.facturacion.InfoDocumento;
import ec.gob.sri.movil.core.ServicioRmi;
import ec.gob.sri.web.api.facturacion.AutorizacionTo;
import ec.gob.sri.web.api.facturacion.InformacionConsultaComprobante;
import ec.gov.sri.facturacion.comun.model.Autorizacion;
import ec.gov.sri.facturacion.comun.model.Contribuyente;
import ec.gov.sri.facturacion.comun.model.DetalleAutorizacion;
import ec.gov.sri.facturacion.comun.servicio.ServicioAutorizacionesSuspendidas;
import ec.gov.sri.facturacion.comun.servicio.ServicioConsultaValidezDocumentos;
import ec.gov.sri.facturacion.comun.servicio.ServicioContribuyente;
import ec.gov.sri.facturacion.establecimientosgraficos.model.Imprenta;
import ec.gov.sri.facturacion.exception.ServicioException;
import ec.gov.sri.facturacion.ferias.model.TemporalesFeria;
import ec.gov.sri.facturacion.preimpresion.temporal.model.TemporalesPreimpreso;

@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class DocumentoAutorizadoBean {

    private static final Logger LOG = Logger.getLogger(DocumentoAutorizadoBean.class.getName());
    private static final String DOCUMENTO_NO_VALIDO = "El documento no es válido para su emisión.";
    private static final String PERSONA_NATURAL = "Persona Natural";
    private static final String CARACTER_VACIO = "";
    private static final String NEGOCIABLE_SI = "SI";
    private static final String NEGOCIABLE_NO = "NO";

    @Inject
    @ServicioRmi
    private ServicioAutorizacionesSuspendidas servicioAutorizacionesSuspendidas;
    @Inject
    @ServicioRmi
    private ServicioConsultaValidezDocumentos servicioConsultaValidezDocumentos;
    @Inject
    @ServicioRmi
    private ServicioContribuyente servicioContribuyente;

    @TransactionAttribute(TransactionAttributeType.NEVER)
    public InfoDocumento obtenerDocumentoAutorizado(String numeroDocumento, String tipoDocumento,
                                                    String numeroAutorizacion, Date fechaEmision, String ruc) {
        InfoDocumento infoDocumento = null;
        if (numeroDocumento != null && numeroDocumento.length() > 10 && tipoDocumento != null
                && numeroAutorizacion != null && fechaEmision != null && ruc != null) {
            String establecimiento = numeroDocumento.substring(0, 3);
            String puntoEmision = numeroDocumento.substring(4, 7);
            String documento = numeroDocumento.substring(8);
            infoDocumento = new InfoDocumento();
            if (servicioAutorizacionesSuspendidas.esAutorizacionSuspendida(numeroAutorizacion, fechaEmision, Long.valueOf(establecimiento, 10))) {
                infoDocumento.setEstado("El documento consultado no es válido para su emisión.");
            } else {
                asignacionContribuyente(ruc, infoDocumento);
                if (!asignacionInformacionDocumento(tipoDocumento, numeroAutorizacion, fechaEmision, ruc, infoDocumento,
                        establecimiento, puntoEmision, documento)) {
                    infoDocumento.setContribuyente(null);
                }
            }
        }
        return infoDocumento;
    }
    
    @TransactionAttribute(TransactionAttributeType.NEVER)
    public InfoDocumento obtenerDocumentoAutorizadoWeb(InformacionConsultaComprobante informacionConsultaComprobante) {
        InfoDocumento infoDocumento = new InfoDocumento();
            if (servicioAutorizacionesSuspendidas.esAutorizacionSuspendida(
            		informacionConsultaComprobante.getNumeroAutorizacion(),
            		informacionConsultaComprobante.getFechaEmision(), 
            		Long.valueOf(informacionConsultaComprobante.getEstablecimiento(), 10))) {
                infoDocumento.setEstado("El documento consultado no es válido para su emisión.");
            } else {
                asignacionContribuyente(informacionConsultaComprobante.getRuc(), infoDocumento);
                if (!asignacionInformacionDocumento(informacionConsultaComprobante.getTipoDocumento(), 
                		informacionConsultaComprobante.getNumeroAutorizacion(), 
                		informacionConsultaComprobante.getFechaEmision(),
                		informacionConsultaComprobante.getRuc(), infoDocumento,
                		informacionConsultaComprobante.getEstablecimiento(),
                		informacionConsultaComprobante.getPuntoEmision(), 
                		informacionConsultaComprobante.getDocumento())) {
                    infoDocumento.setContribuyente(null);
                }
            }
        return infoDocumento;
    }

    private boolean asignacionInformacionDocumento(String tipoDocumento,
                                                String numeroAutorizacion, Date fechaEmision, String ruc,
                                                InfoDocumento infoDocumento, String establecimiento,
                                                String puntoEmision, String documento) {
        try {
            String codigoTipoDocumento = null;
            for (TipoDocumento tipoDoc : TipoDocumento.values()) {
                if (tipoDoc.name().equalsIgnoreCase(tipoDocumento)) {
                    codigoTipoDocumento = tipoDoc.CODIGO.toString();
                    infoDocumento.setTipoDocumento(tipoDoc.DESCRIPCION);
                    break;
                }
            }
            return validarAutorizacion(numeroAutorizacion, fechaEmision, ruc, infoDocumento, establecimiento,
                    puntoEmision, documento, codigoTipoDocumento);
        } catch (ServicioException e) {
            LOG.log(Level.SEVERE, "Error al obtener la validez del documento ", e);
            return false;
        }
    }

    private boolean validarAutorizacion(String numeroAutorizacion, Date fechaEmision, String ruc,
                                     InfoDocumento infoDocumento, String establecimiento, String puntoEmision, String documento,
                                     String codigoTipoDocumento) throws ServicioException {
        Autorizacion autorizacion = servicioConsultaValidezDocumentos.consultaValidezDocumentos(ruc, numeroAutorizacion,
                codigoTipoDocumento, fechaEmision, establecimiento, puntoEmision, documento);
        if (autorizacion == null) {
            infoDocumento.setEstado("No se pudo obtener una autorización para los datos ingresados");
            return false;
        } else {
            if (autorizacion.getTextoValidezDocumento() != null && !autorizacion.getTextoValidezDocumento().isEmpty()) {
                validacionMensajeEstado(infoDocumento, autorizacion);
                if (!autorizacion.isExistenDatos() || infoDocumento.getEstado().equals(DOCUMENTO_NO_VALIDO)) {
                    infoDocumento.setContribuyente(null);
                    infoDocumento.setCodigoImprenta(null);
                    infoDocumento.setDireccionEstablecimiento(null);
                    infoDocumento.setDocumentosFerias(null);
                    infoDocumento.setDocumentosTemporales(null);
                    infoDocumento.setFechaCaducidad(null);
                    infoDocumento.setNegociable(null);
                    infoDocumento.setTipoDocumento(null);
                    return false;
                }
            }
            infoDocumento.setFechaCaducidad(autorizacion.getFechaFin());
            cargarHistoricoContribuyente(infoDocumento, autorizacion);
            if (autorizacion.getHistoricoEstablecimientoDTO() != null) {
                infoDocumento.setDireccionEstablecimiento(autorizacion.getHistoricoEstablecimientoDTO().getDireccion());
                infoDocumento.getContribuyente().setNombreComercial(autorizacion.getHistoricoEstablecimientoDTO().getNombreComercial());
            }

            if (autorizacion.getEstablecimientoImprenta() != null && autorizacion.getEstablecimientoImprenta().getImprenta() != null) {
                infoDocumento.setCodigoImprenta(autorizacion.getEstablecimientoImprenta().getImprenta().getCodigoImprenta());
            }
            manejoAutoimpresos(infoDocumento, establecimiento, puntoEmision, autorizacion);
            manejoDocumentosFerias(infoDocumento, establecimiento, puntoEmision, autorizacion);
            AutorizacionTo autorizacionTo = obtenerAutorizacionTo(autorizacion);
            infoDocumento.setAutorizacionTo(autorizacionTo);
        }
        return true;
    }
    
    private AutorizacionTo obtenerAutorizacionTo(Autorizacion autorizacion) throws ServicioException {
    	AutorizacionTo autorizacionTo = new AutorizacionTo();
    	autorizacionTo.setTextoValidezDocumento(autorizacion.getTextoValidezDocumento());
    	autorizacionTo.setRegimenSEPS(autorizacion.isRegimenSEPS());
    	return autorizacionTo;
    }

    private void validacionMensajeEstado(InfoDocumento infoDocumento, Autorizacion autorizacion) {
        if (autorizacion.isExistenDatos() && infoDocumento.getEstado() != null) {
            infoDocumento.setEstado(infoDocumento.getEstado() + ". " + autorizacion.getTextoValidezDocumento());
        } else {
            infoDocumento.setEstado(autorizacion.getTextoValidezDocumento());
        }
    }

    private void manejoDocumentosFerias(InfoDocumento infoDocumento, String establecimiento, String puntoEmision,
                                        Autorizacion autorizacion) {
        List<TemporalesFeria> temporalesFeria;
        if (autorizacion.getTemporalesFerias() != null && !autorizacion.getTemporalesFerias().isEmpty()) {
            temporalesFeria = autorizacion.getTemporalesFerias();
            asignarDocumentosFerias(infoDocumento, establecimiento,
                    puntoEmision, autorizacion, temporalesFeria);
        }
        if (autorizacion.getNuevosTemporalesFeria() != null && !autorizacion.getNuevosTemporalesFeria().isEmpty()) {
            temporalesFeria = autorizacion.getNuevosTemporalesFeria();
            asignarDocumentosFerias(infoDocumento, establecimiento,
                    puntoEmision, autorizacion, temporalesFeria);
        }
    }

    private void cargarHistoricoContribuyente(InfoDocumento infoDocumento, Autorizacion autorizacion) {
        if (autorizacion.obtenerHistoricoContribuyenteDTO() != null) {
            infoDocumento.getContribuyente().setClase(autorizacion.obtenerHistoricoContribuyenteDTO().getClaseContribuyente());
            infoDocumento.getContribuyente().setDenominacion(autorizacion.obtenerHistoricoContribuyenteDTO().getRazonSocial());
            if (autorizacion.obtenerHistoricoContribuyenteDTO().getHistoricoEstablecimientoDTO() != null) {
                infoDocumento.getContribuyente().setDireccionMatriz(autorizacion.obtenerHistoricoContribuyenteDTO().getHistoricoEstablecimientoDTO().getDireccion());
            }
        }
    }

    private void manejoAutoimpresos(InfoDocumento infoDocumento, String establecimiento, String puntoEmision,
                                    Autorizacion autorizacion) {
        //Asigno el parametros cuando sean pre-impresos
        if (autorizacion.isAutoimpresos()) {
            infoDocumento.setNegociable(null);
        } else {
            asignacionParametroNegociable(infoDocumento,
                    autorizacion);
            //Asigno los documentos temporales
            if (autorizacion.getTemporalesPreimpresos() != null) {
                asignarDocumentosTemporales(infoDocumento, establecimiento,
                        puntoEmision, autorizacion);
            }
            infoDocumento.setEstado("El documento consultado se encuentra autorizado por el SRI, "
            		+ "y deberá contener los siguientes datos:");
        }
    }

    private void asignarDocumentosFerias(InfoDocumento infoDocumento, String establecimiento, String puntoEmision,
                                         Autorizacion autorizacion, List<TemporalesFeria> temporalesFeria) {
        List<Documento> documentosFerias;
        if (infoDocumento.getDocumentosFerias() == null || infoDocumento.getDocumentosFerias().isEmpty()) {
            documentosFerias = new ArrayList<>();
        } else {
            documentosFerias = infoDocumento.getDocumentosFerias();
        }

        Documento documentoFeria;
        for (TemporalesFeria feria : temporalesFeria) {
            documentoFeria = crearDocumento();
            documentoFeria.setNombreDocumento(autorizacion.getNombreDocumento());
            documentoFeria.setSerie(establecimiento.concat("-").concat(puntoEmision));
            documentoFeria.setFechaIncio(feria.getFechaInicio());
            documentoFeria.setFechaValidez(feria.getFechaFin());
            documentoFeria.setLugarEvento(feria.getDireccionEvento());
            documentosFerias.add(documentoFeria);
        }
        infoDocumento.setDocumentosFerias(documentosFerias);
    }

	private Documento crearDocumento() {
		return new Documento();
	}

    private void asignarDocumentosTemporales(InfoDocumento infoDocumento, String establecimiento, String puntoEmision,
                                             Autorizacion autorizacion) {
        List<Documento> documentosTemporales = new ArrayList<>();
        Documento documentoTemporal;
        for (TemporalesPreimpreso temporal : autorizacion.getTemporalesPreimpresos()) {
            documentoTemporal = crearDocumento();
            documentoTemporal.setNombreDocumento(autorizacion.getNombreDocumento());
            documentoTemporal.setSerie(establecimiento.concat("-").concat(puntoEmision));
            documentoTemporal.setFechaValidez(temporal.getFechaFin());
            documentoTemporal.setMotivos(temporal.getMotivos());
            documentosTemporales.add(documentoTemporal);
        }
        infoDocumento.setDocumentosTemporales(documentosTemporales);
    }

    private void asignacionParametroNegociable(InfoDocumento infoDocumento, Autorizacion autorizacion) {
        List<DetalleAutorizacion> detallesAutorizacion = autorizacion.getDetallesAutorizacion();
        if (detallesAutorizacion != null) {
            for (DetalleAutorizacion detalleAutorizacion : detallesAutorizacion) {
                if (detalleAutorizacion.getConRequisitoNegociable() == null || CARACTER_VACIO.equals(detalleAutorizacion.getConRequisitoNegociable())) {
                    infoDocumento.setNegociable(null);
                } else if (NEGOCIABLE_SI.equals(detalleAutorizacion.getConRequisitoNegociable())) {
                    infoDocumento.setNegociable(true);
                } else if (NEGOCIABLE_NO.equals(detalleAutorizacion.getConRequisitoNegociable())) {
                    infoDocumento.setNegociable(false);
                }
            }
        }
    }

    private void asignacionContribuyente(String ruc, InfoDocumento infoDocumento) {
        Tributario tributario = new Tributario();
        try {
            Contribuyente contribuyente = servicioContribuyente.obtenerDatosContribuyente(ruc);
            tributario.setIdentificacion(ruc);
            if (contribuyente != null) {
                tributario.setClase(contribuyente.getClaseContribuyente());
                tributario.setTipo(contribuyente.getTipoContribuyente());
                tributario.setDireccionMatriz(contribuyente.getDireccionMatriz());
                tributario.setNombreComercial(contribuyente.getNombreComercial());
                cargarMensajeContribuyente(tributario, contribuyente);
                if (contribuyente.getNumeroResolucion() != null && !"".equals(contribuyente.getNumeroResolucion())) {
                    tributario.setResolucion(contribuyente.getNumeroResolucion());
                }
                infoDocumento.setContribuyente(tributario);
                Imprenta imprenta = contribuyente.getImprenta();
                if (imprenta != null) {
                    infoDocumento.setCodigoImprenta(imprenta.getCodigoImprenta());
                }
            }
        } catch (ServicioException e) {
            LOG.log(Level.SEVERE, "Error al obtener la informacion del contribuyente ", e);
        }
    }

    private void cargarMensajeContribuyente(Tributario tributario, Contribuyente contribuyente) {
        if (contribuyente.getObligadoLlevarContabilidad() != null && 'S' == contribuyente.getObligadoLlevarContabilidad().charAt(0)
                && PERSONA_NATURAL.equals(contribuyente.getTipoContribuyente())) {
            tributario.setMensaje("OBLIGADO A LLEVAR CONTABILIDAD");
        }
    }
}
