/*
 * Clase DocumentoAutorizadoService.java 10 de mayo de 2018
 * Copyright 2018 Servicio de Rentas Internas.
 * Todos los derechos reservados.
 */
package ec.gob.sri.web.ws.rest;

import java.net.HttpURLConnection;
import java.util.Date;

import javax.annotation.security.PermitAll;
import javax.inject.Inject;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.Response;

import com.wordnik.swagger.annotations.Api;
import com.wordnik.swagger.annotations.ApiOperation;
import com.wordnik.swagger.annotations.ApiResponse;
import com.wordnik.swagger.annotations.ApiResponses;

import ec.gob.sri.movil.api.facturacion.InfoDocumento;
import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.core.service.DocumentoAutorizadoBean;
import ec.gob.sri.movil.ws.util.MediaTypeRest;
import ec.gob.sri.web.api.facturacion.InformacionConsultaComprobante;
import ec.gob.sri.web.api.facturacion.RespuestaGeneralTo;
import ec.gob.sri.web.core.util.ComprobantesFisicosUtil;
import ec.gob.sri.web.api.facturacion.MensajeServidor;




@Path("web/documentoValidoWeb")
@Api(value = "web/documentoValidoWeb", description = "Validar documento autorizado")
public class DocumentoAutorizadoService {

    @Inject
    private DocumentoAutorizadoBean documentoAutorizadoBean;
    
    protected static final String NO_SE_ENCONTRO_DETALLE = "El documento consultado no es válido para su emisión.";


    @GET
    @PermitAll
    @Produces({MediaTypeRest.APPLICATION_JSON})
    @Path("consultaDocumento")
    @ApiOperation(value = "obtener la información del documento", response = InfoDocumento.class)
    @ApiResponses(value = {
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_ACCEPTABLE, 
            		response = DetalleError.class, message = "Datos enviados incorrectos"),
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_FOUND, 
            response = DetalleError.class, message = "Datos no encontrados"),
            @ApiResponse(code = HttpURLConnection.HTTP_OK, message = "OK")})
    public Response obtenerInformacionDocumento(@QueryParam("datos") String datos) {
    	
        //TODO Validar los campos que tengan datos correctos utilizar VD002
    	ComprobantesFisicosUtil comprobantesFisicosUtil = new ComprobantesFisicosUtil();
    	InformacionConsultaComprobante informacionConsultaComprobante = comprobantesFisicosUtil.obtenerParametros (datos);
        final InfoDocumento infoDocumento = documentoAutorizadoBean
                .obtenerDocumentoAutorizadoWeb(informacionConsultaComprobante);

        RespuestaGeneralTo respuesta = new RespuestaGeneralTo();

        if (infoDocumento == null) {
        	MensajeServidor mensaje = new MensajeServidor(NO_SE_ENCONTRO_DETALLE);
        	respuesta.setMensajeServidor(mensaje);
        } else {
    			if (infoDocumento.getFechaCaducidad() != null) {
    				Date fechaCaducidad = infoDocumento.getFechaCaducidad();
    				String fecha = comprobantesFisicosUtil.obtenerFechaFormato(fechaCaducidad);
    				infoDocumento.setFechaCaducidadDocumento(fecha);
    			}
    			if (infoDocumento.getContribuyente() == null) {
    				infoDocumento.setDocumentoValido(Boolean.FALSE);
    			} else {
    				infoDocumento.setDocumentoValido(Boolean.TRUE);
    			}
    			respuesta.setObjeto(infoDocumento);
        }
        return Response.ok().entity(respuesta).build();
    }

}
