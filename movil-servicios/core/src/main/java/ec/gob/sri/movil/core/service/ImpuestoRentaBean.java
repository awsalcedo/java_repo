package ec.gob.sri.movil.core.service;

import ec.gob.sri.movil.api.comun.Tributario;
import ec.gob.sri.movil.api.renta.ImpuestoRenta;
import ec.gob.sri.movil.api.renta.InfoImpuesto;
import ec.gob.sri.movil.core.EjbRemoto;
import ec.gob.sri.movil.core.util.TributarioUtil;
import ec.gov.sri.renta.modelo.RentaJuridicos;
import ec.gov.sri.renta.modelo.RentaNaturalesAnexos;
import ec.gov.sri.renta.servicio.*;
import ec.gov.sri.ruc.ejb.entity.RucContribuyenteValue;
import ec.gov.sri.ruc.servicio.ServicioValidacionIdentificacion;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class ImpuestoRentaBean {

    private static final String RUC = "R";
    private static final String CEDULA = "C";
    private static final String PASAPORTE = "P";

    private static final String NATURAL = "N";
    private static final String JURIDICA = "J";

    private static final String PERIODO_CURSO = "Período Fiscal en curso";
    private static final String DECLARACION_NO_PRESENTADA = "* La Declaración de Renta aún no ha sido presentada";

    private static final String VALOR_PERIODO_CURSO = "-2";
    private static final String VALOR_DECLARACION_NO_PRESENTADA = "-1";
    private static final int LONGITUD_CARACTERES_CEDULA = 10;

    @Inject
    @EjbRemoto
    private ServicioConsultasRentaRemote servicioConsultasRentaRemote;

    @TransactionAttribute(TransactionAttributeType.NEVER)
    public List<Tributario> obtenerContribuyentes(String nombre, String razonSocial) {

        List<Tributario> contribuyentes = null;
        List<RucContribuyenteValue> rucContribuyentes;
        if (nombre != null && razonSocial == null) {
            rucContribuyentes = (List<RucContribuyenteValue>) servicioConsultasRentaRemote.obtenerPorNombre(nombre);
            contribuyentes = TributarioUtil.asignarContribuyentes(rucContribuyentes);
        } else if (razonSocial != null) {
            rucContribuyentes = (List<RucContribuyenteValue>) servicioConsultasRentaRemote.obtenerPorRazonSocialSociedades(razonSocial);
            contribuyentes = TributarioUtil.asignarContribuyentes(rucContribuyentes);
        }

        return contribuyentes;
    }

    @TransactionAttribute(TransactionAttributeType.NEVER)
    public InfoImpuesto obtenerImpuestoRenta(String identificacion, String tipo, String tipoPersona) {
        InfoImpuesto infoImpuesto = null;
        if (identificacion != null && tipo != null) {
            if (RUC.equals(tipo) && identificacion.length() == 13) {
                infoImpuesto = consultarPorRuc(identificacion, tipoPersona);
                if (infoImpuesto == null) {
                    infoImpuesto = fallbackCedula(identificacion, tipoPersona);
                }
            } else if (CEDULA.equals(tipo)) {
                infoImpuesto = consultarPorRuc(identificacion + "001", tipoPersona);
                if (infoImpuesto == null) {
                    infoImpuesto = fallbackCedula(identificacion, tipoPersona);
                }
            } else if (PASAPORTE.equals(tipo)) {
                infoImpuesto = verificoPorCedulaPasaporte(identificacion, tipoPersona);
            }
        }

        return infoImpuesto;
    }

    private InfoImpuesto fallbackCedula(String identificacion, String tipoPersona) {
        InfoImpuesto infoImpuesto = null;
        String cedula;
        if (identificacion.length() > LONGITUD_CARACTERES_CEDULA) {
            cedula = identificacion.substring(0, 10);
        } else {
            cedula = identificacion;
        }
        if (ServicioValidacionIdentificacion.validaIdentificacion(CEDULA.charAt(0), cedula)) {
            infoImpuesto = verificoPorCedulaPasaporte(cedula, tipoPersona);
        }
        return infoImpuesto;
    }

    private InfoImpuesto verificoPorCedulaPasaporte(String identificacion, String tipoPersona) {
               InfoImpuesto infoImpuesto = null;
            if (NATURAL.equals(tipoPersona) && tipoPersona != null) {
            List<RucContribuyenteValue> rucContribuyentes;
            List<Tributario> contribuyentes;
            rucContribuyentes = (List<RucContribuyenteValue>) servicioConsultasRentaRemote.obtenerPorIdentificacion(identificacion);
            contribuyentes = TributarioUtil.asignarContribuyentes(rucContribuyentes);
            infoImpuesto = obtenerImpuestoNaturales(servicioConsultasRentaRemote, identificacion,
                    contribuyentes);
        }
        return infoImpuesto;
    }

    private InfoImpuesto consultarPorRuc(String identificacion, String tipoPersona) {
        InfoImpuesto infoImpuesto = null;
        if (tipoPersona != null) {
            List<RucContribuyenteValue> rucContribuyentes;
            List<Tributario> contribuyentes;
            if (NATURAL.equals(tipoPersona)) {
                rucContribuyentes = (List<RucContribuyenteValue>) servicioConsultasRentaRemote.obtenerPorNumeroRucNaturales(identificacion);
                contribuyentes = TributarioUtil.asignarContribuyentes(rucContribuyentes);
                infoImpuesto = obtenerImpuestoNaturales(servicioConsultasRentaRemote,identificacion, contribuyentes);
            } else if (JURIDICA.equals(tipoPersona)) {
                rucContribuyentes = (List<RucContribuyenteValue>) servicioConsultasRentaRemote.obtenerPorNumeroRucSociedades(identificacion);
                contribuyentes = TributarioUtil.asignarContribuyentes(rucContribuyentes);
                infoImpuesto = obtenerImpuestoJuridicos(servicioConsultasRentaRemote,identificacion, contribuyentes);
            }
        }
        return infoImpuesto;
    }

    private InfoImpuesto obtenerImpuestoJuridicos(ServicioConsultasRentaRemote servicioConsultasRentaRemote, String identificacion, List<Tributario> contribuyentes) {
        InfoImpuesto infoImpuesto = null;
        if (contribuyentes != null && !contribuyentes.isEmpty()) {
            List<ImpuestoRenta> impuestosRenta = new ArrayList<>();
            Tributario contribuyente = contribuyentes.get(0);
            List<RentaJuridicos> rentaJuridicos = servicioConsultasRentaRemote.obtenerPorRuc(identificacion, null);
            impuestoRentaJuridicos(impuestosRenta, rentaJuridicos);
            infoImpuesto = new InfoImpuesto();
            infoImpuesto.setContribuyente(contribuyente);
            infoImpuesto.setImpuestos(impuestosRenta);
        }
        return infoImpuesto;
    }

    private InfoImpuesto obtenerImpuestoNaturales(ServicioConsultasRentaRemote servicioConsultasRentaRemote, String identificacion, List<Tributario> contribuyentes) {
        InfoImpuesto infoImpuesto = null;
        if (contribuyentes != null && !contribuyentes.isEmpty()) {
            List<ImpuestoRenta> impuestosRenta = new ArrayList<>();
            Tributario contribuyente = contribuyentes.get(0);
            List<RentaNaturalesAnexos> rentaNaturales = servicioConsultasRentaRemote.obtenerPorIdentificacion(identificacion, null);
            impuestoRentaNaturales(impuestosRenta, rentaNaturales);
            infoImpuesto = new InfoImpuesto();
            infoImpuesto.setContribuyente(contribuyente);
            infoImpuesto.setImpuestos(impuestosRenta);
        }
        return infoImpuesto;
    }

    private void impuestoRentaJuridicos(List<ImpuestoRenta> impuestosRenta, List<RentaJuridicos> rentaJuridicos) {
        ImpuestoRenta impuestoRenta;
        for (RentaJuridicos rentaJuridico : rentaJuridicos) {
            impuestoRenta = crearImpuestTenta();
            impuestoRenta.setAnio(rentaJuridico.getAnioFiscal().shortValue());
            if (rentaJuridico.getImpuestoCausado() == null || rentaJuridico.getImpuestoCausado().compareTo(BigDecimal.ZERO) < 0) {
                impuestoRenta.setMontoRenta(BigDecimal.ZERO);
                if (compararValorRentaJuridicos(rentaJuridico, VALOR_PERIODO_CURSO)) {
                    impuestoRenta.setMensaje(PERIODO_CURSO);
                } else if (compararValorRentaJuridicos(rentaJuridico, VALOR_DECLARACION_NO_PRESENTADA)) {
                    impuestoRenta.setMensaje(DECLARACION_NO_PRESENTADA);
                }
            } else {
                impuestoRenta.setMontoRenta(rentaJuridico.getImpuestoCausado());
            }
            impuestoRenta.setMontoSalidaDivisas(rentaJuridico.getSalidaDivisas());
            impuestosRenta.add(impuestoRenta);
        }
    }

    private void impuestoRentaNaturales(List<ImpuestoRenta> impuestosRenta, List<RentaNaturalesAnexos> rentaNaturales) {
        ImpuestoRenta impuestoRenta;
        BigDecimal rentaCausadoRetenido;
        BigDecimal rentaCausadoRetenidoDependencia;
        for (RentaNaturalesAnexos rentaNatural : rentaNaturales) {
            impuestoRenta = crearImpuestTenta();
            impuestoRenta.setAnio(rentaNatural.getAnioFiscal().shortValue());
            //Validar si es la suma o solo el primer valor
            if (rentaNatural.getRentaCausadoRetenido() == null
                    || rentaNatural.getRentaCausadoRetenido().compareTo(BigDecimal.ZERO) < 0) {
                rentaCausadoRetenido = BigDecimal.ZERO;
            } else {
                rentaCausadoRetenido = rentaNatural.getRentaCausadoRetenido();
            }
            if (rentaNatural.getRentaCausadoRetenidoRelacionDependencia() == null
                    || rentaNatural.getRentaCausadoRetenidoRelacionDependencia().compareTo(BigDecimal.ZERO) < 0) {
                rentaCausadoRetenidoDependencia = BigDecimal.ZERO;
            } else {
                rentaCausadoRetenidoDependencia = rentaNatural.getRentaCausadoRetenidoRelacionDependencia();
            }
            if (rentaCausadoRetenido.compareTo(BigDecimal.ZERO) >= 0
                    && rentaNatural.getRentaCausadoRetenido() != null) {
                impuestoRenta.setMontoRenta(rentaCausadoRetenido);
            } else {
                impuestoRenta.setMontoRenta(rentaCausadoRetenidoDependencia);
            }
            impuestoRenta.setMontoSalidaDivisas(rentaNatural.getSalidaDivisas());
            asignarFormularioRentaAnexo(impuestoRenta, rentaNatural);
            asignoMensajesInformativos(impuestoRenta, rentaNatural);
            if (rentaNatural.isExisteDivisa()) {
                impuestoRenta.setFormulario(concatenarCadena(impuestoRenta.getFormulario(), "109"));
                impuestoRenta.setTipoDeclaracion(concatenarCadena(impuestoRenta.getTipoDeclaracion(), "Impuesto a la Salida de Divisas"));
            }
            impuestosRenta.add(impuestoRenta);
        }
    }

	private ImpuestoRenta crearImpuestTenta() {
		return new ImpuestoRenta();
	}

    private void asignoMensajesInformativos(ImpuestoRenta impuestoRenta, RentaNaturalesAnexos rentaNatural) {
        if (!rentaNatural.isExisteRenta() || !rentaNatural.isExisteAnexo()) {
            if (compararValorRentaNaturales(rentaNatural, VALOR_PERIODO_CURSO)) {
                impuestoRenta.setMensaje(PERIODO_CURSO);
            } else if (compararValorRentaNaturales(rentaNatural, VALOR_DECLARACION_NO_PRESENTADA)) {
                impuestoRenta.setMensaje(DECLARACION_NO_PRESENTADA);
            }
        }
    }

    /**
     * Método encargado de asignar los valores de los impuestos para renta y para anexos
     *
     * @param impuestoRenta
     * @param rentaNatural
     */
    private void asignarFormularioRentaAnexo(ImpuestoRenta impuestoRenta, RentaNaturalesAnexos rentaNatural) {
        if (rentaNatural.isExisteRenta()) {
            impuestoRenta.setFormulario(concatenarCadena(impuestoRenta.getFormulario(), "102"));
            impuestoRenta.setTipoDeclaracion(concatenarCadena(impuestoRenta.getTipoDeclaracion(), "Declaración del Impuesto a la Renta"));
        }
        if (rentaNatural.isExisteAnexo()) {
            impuestoRenta.setFormulario(concatenarCadena(impuestoRenta.getFormulario(), "107"));
            impuestoRenta.setTipoDeclaracion(concatenarCadena(impuestoRenta.getTipoDeclaracion(), "Retención Efectuada en Relación de Dependencia"));
        }
    }

    /**
     * Método encargado de comparar el valor negativo para presentar los mensajes
     *
     * @param rentaNatural
     * @param valor
     * @return
     */
    private boolean compararValorRentaNaturales(RentaNaturalesAnexos rentaNatural, String valor) {
        boolean respuesta = false;
        if ((rentaNatural.getRentaCausadoRetenido() != null
                && rentaNatural.getRentaCausadoRetenido().compareTo(new BigDecimal(valor)) == 0)
                || (rentaNatural.getRentaCausadoRetenidoRelacionDependencia() != null
                && rentaNatural.getRentaCausadoRetenidoRelacionDependencia().compareTo(new BigDecimal(valor)) == 0)) {
            respuesta = true;
        }
        return respuesta;
    }

    /**
     * Metodo encargado de comparar el valor del impuesto juridico
     *
     * @param rentaJuridico
     * @param valor
     * @return
     */
    private boolean compararValorRentaJuridicos(RentaJuridicos rentaJuridico, String valor) {
        boolean respuesta = false;
        if (rentaJuridico.getImpuestoCausado() != null && rentaJuridico.getImpuestoCausado().compareTo(new BigDecimal(valor)) == 0) {
            respuesta = true;
        }
        return respuesta;
    }

    /**
     * Método encargado de concatenar los codigos de los formularios y las descripciones
     *
     * @param cadenaOriginal
     * @param cadenaConcatenar
     * @return
     */
    private String concatenarCadena(String cadenaOriginal, String cadenaConcatenar) {
        String cadenaModificada;
        if (cadenaOriginal == null) {
            cadenaModificada = cadenaConcatenar;
        } else {
            cadenaModificada = cadenaOriginal + ", " + cadenaConcatenar;
        }
        return cadenaModificada;
    }

}
