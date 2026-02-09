/**
 * Clase ComprobantesFisicosUtil.java 14 de may. de 2018
 * Copyright 2018 Servicio de Rentas Internas.
 * Todos los derechos reservados.
 */
package ec.gob.sri.web.core.util;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

import ec.gob.sri.movil.api.enumeracion.TipoDocumento;
import ec.gob.sri.web.api.facturacion.InformacionConsultaComprobante;


/**
 * @author mesg071113
 *
 */
public class ComprobantesFisicosUtil {
	
	private static final Integer LONGITUD_MINIMA_DOCUMENTO = 1;
    private static final Integer LONGITUD_MAXIMA_DOCUMENTO = 9;
    private static final String FORMATO_FECHA = "yyyy-MM-dd";
    private static final String CERO = "0";


	public InformacionConsultaComprobante obtenerParametros (String datos) {
		String[] parametros = new String[5];
    	parametros = datos.split("\\-");
    	
    	String fechaEmision =  parametros[0];
        String numeroAutorizacion =  parametros[1];
        String ruc =  parametros[2];
        String tipoDocumento =  parametros[3];
        String establecimiento = parametros[4];
        String puntoEmision = parametros[5];
        String documento = parametros[6];
        final Calendar calendar = GregorianCalendar.getInstance();
        calendar.setTimeInMillis(Long.parseLong(fechaEmision));
        Date fecha = calendar.getTime();
        String numeroDocumentoFinal = "";
        if (documento.length() >= LONGITUD_MINIMA_DOCUMENTO) {
	        numeroDocumentoFinal = completarConCeros (documento);
        }
        InformacionConsultaComprobante informacionConsultaComprobante = new InformacionConsultaComprobante();
        informacionConsultaComprobante.setFechaEmisionComprobante(fechaEmision);
        informacionConsultaComprobante.setFechaEmision(fecha);
        informacionConsultaComprobante.setNumeroAutorizacion(numeroAutorizacion);
        informacionConsultaComprobante.setRuc(ruc);
        informacionConsultaComprobante.setTipoDocumento(tipoDocumento);
        informacionConsultaComprobante.setEstablecimiento(establecimiento);
        informacionConsultaComprobante.setPuntoEmision(puntoEmision);
        informacionConsultaComprobante.setDocumento(numeroDocumentoFinal);
        return informacionConsultaComprobante;
	}
    
    
    public String completarConCeros (String cadena) {
		StringBuffer documentoInicial = new StringBuffer(100);
		documentoInicial.append(cadena);
		StringBuffer cadenaIzquierda = new StringBuffer(1000);
		StringBuffer numeroDocumentoFinal = new StringBuffer(1000);
	    Integer numeroCeros = LONGITUD_MAXIMA_DOCUMENTO - cadena.length();
	    if (numeroCeros > 0) {
	        for (int i = 0; i < numeroCeros; i++) {
	        	cadenaIzquierda.append(CERO);
	        }
	        numeroDocumentoFinal.append(cadenaIzquierda + documentoInicial.toString());
	    } else {
	    	numeroDocumentoFinal.append(documentoInicial);
	    }
	    return numeroDocumentoFinal.toString();
	}
    
    
    public String obtenerFechaFormato(Date fecha) {
		DateFormat formatter = new SimpleDateFormat(FORMATO_FECHA);
	    Calendar calendar = Calendar.getInstance();
	    calendar.setTime(fecha); 
	    return formatter.format(calendar.getTime());
	}
    
    public Long obtenerCodigoTipoDocumento(String siglas) {
    	Long codigo = new Long(0);
    	for (TipoDocumento tipo : TipoDocumento.values()) {
    		if (tipo.toString().compareTo(siglas) == 0) {
				codigo = fijarCodigo(tipo.getCODIGO());
				break;
			}
    	}
    	return codigo;	
    }
    
    
    private Long fijarCodigo(Integer codigo) {
    	return new Long (codigo);
    }
    

}
