package ec.gob.sri.movil.ws.rest;

import com.wordnik.swagger.annotations.ApiOperation;
import com.wordnik.swagger.annotations.ApiParam;
import com.wordnik.swagger.annotations.ApiResponse;
import com.wordnik.swagger.annotations.ApiResponses;
import ec.gob.sri.movil.api.comprobantes.*;
import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.api.general.EstadoSistema;
import ec.gob.sri.movil.core.service.ComprobantesRecibidosBean;
import ec.gob.sri.movil.core.service.DetallesComprobantesRecibidosBean;
import ec.gob.sri.movil.core.util.UtilComprobantes;
import ec.gob.sri.movil.ws.util.MediaTypeRest;

import javax.annotation.security.PermitAll;
import javax.annotation.security.RolesAllowed;
import javax.inject.Inject;
import javax.ws.rs.core.Response;
import java.net.HttpURLConnection;
import java.util.List;

import javax.ws.rs.*;

/**
 * Created by Victor Valencia on 07/01/2016.
 */

@Path("v2.0/comprobantes")
public class ConsultaComprobantesElectronicosService {

    @Inject
    private ComprobantesRecibidosBean comprobantesRecibidosBean;
    @Inject
    private DetallesComprobantesRecibidosBean detallesComprobantesRecibidosBean;

    @GET
    @RolesAllowed({"CONTRIBUYENTE","TU_PORTAL","INTERNET"})
    @Path("/lista")
    @Produces({MediaTypeRest.APPLICATION_JSON})
    @ApiOperation(value = "Obtener la lista de los comprobantes electronicos  emitidos a una persona durante un periodo de tiempo", response = EstadoSistema.class)
    @ApiResponses(value = {
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_FOUND, response = DetalleError.class, message = "No existen datos"),
            @ApiResponse(code = HttpURLConnection.HTTP_OK, message = "OK")})
    public Response consultaComprobantes(@ApiParam(value = "rucCedula", required = true)
                                         @HeaderParam("rucCedula")String rucCedula,
                                         @ApiParam(value = "anio", required = true)
                                         @QueryParam("anio") int anio,
                                         @ApiParam(value = "mes", required = true)
                                         @QueryParam("mes")int mes,
                                         @ApiParam(value = "tipoComprobante", required = true)
                                         @QueryParam("tipoComprobante") int tipoComprobante) {

        List<AgrupacionProveedor> lista = comprobantesRecibidosBean.obtenerComprobantesRecibidos(rucCedula,anio,mes,tipoComprobante);
        return Response.ok().entity(lista).build();
    }

    @GET
    @RolesAllowed({"CONTRIBUYENTE","TU_PORTAL","INTERNET"})
    @Path("/detalle")
    @Produces({MediaTypeRest.APPLICATION_JSON})
    @ApiOperation(value = "Obtener los detalles de un comprobantes electronico especifico", response = EstadoSistema.class)
    @ApiResponses(value = {
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_FOUND, response = DetalleError.class, message = "No existen datos"),
            @ApiResponse(code = HttpURLConnection.HTTP_OK, message = "OK")})
    public Response consultaDetalleComprobantes( @QueryParam("tipoDeComprobante")
                                                 Long tipoDeComprobante,
                                                 @QueryParam("codigoComprobanteRecibido")
                                                 Long codigoComprobanteRecibido,
                                                 @QueryParam("fechaEmision")
                                                 String fechaEmision) {
        Response.ResponseBuilder respuesta = Response.ok();
        if (UtilComprobantes.FACTURA.longValue() == tipoDeComprobante) {
            DetalleFactura factura = detallesComprobantesRecibidosBean
                                    .obtenerFacturaComprobantePorComprobanteRecibido(codigoComprobanteRecibido, fechaEmision);
            respuesta.entity(factura);
        } else if (UtilComprobantes.GUIA_REMISION.longValue() == tipoDeComprobante) {
             detallesComprobantesRecibidosBean.obtenerGuiaRemisionPorComprobanteRecibido(codigoComprobanteRecibido, fechaEmision);
        } else if (UtilComprobantes.NOTA_CREDITO.longValue() == tipoDeComprobante) {
            DetalleNotaDeCredito detalleNotaDeCredito= detallesComprobantesRecibidosBean
                    .obtenerNotaDeCreditoPorComprobanteRecibido(codigoComprobanteRecibido, fechaEmision);
            respuesta.entity(detalleNotaDeCredito);
        } else if (UtilComprobantes.NOTA_DEBITO.longValue() == tipoDeComprobante) {
            DetalleNotaDeDebito detalleNotaDeDebito = detallesComprobantesRecibidosBean
                                            .obtenerNotaDeDebitoPorComprobanteRecibido(codigoComprobanteRecibido, fechaEmision);
            respuesta.entity(detalleNotaDeDebito);
        } else if (UtilComprobantes.COMPROBANTE_RETENCION.longValue() == tipoDeComprobante) {
           DetalleComprobanteRetencion detalleComprobanteRetencion = detallesComprobantesRecibidosBean
                                                        .obtenerRetencionPorComprobanteRecibido(codigoComprobanteRecibido, fechaEmision);
            respuesta.entity(detalleComprobanteRetencion);
        } else if (UtilComprobantes.LIQUIDACION_COMPRA.longValue() == tipoDeComprobante) {
            DetalleLiquidacionCompra detalleLiquidacionCompra = detallesComprobantesRecibidosBean
                    .obtenerLiquidacionCompraPorComprobanteRecibido(codigoComprobanteRecibido, fechaEmision);
            respuesta.entity(detalleLiquidacionCompra);
        }

        return respuesta.build();
    }
    @OPTIONS
    @PermitAll
    @Path("/lista")
    public Response options() {
        return Response.ok("")
                .build();
    }

    @OPTIONS
    @PermitAll
    @Path("/detalle")
    public Response optionsDetalle() {
        return Response.ok("")
                .build();
    }
}
