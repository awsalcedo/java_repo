package ec.gob.sri.movil.ws.rest;

import com.wordnik.swagger.annotations.Api;
import com.wordnik.swagger.annotations.ApiOperation;
import com.wordnik.swagger.annotations.ApiResponse;
import com.wordnik.swagger.annotations.ApiResponses;
import ec.gob.sri.movil.api.comun.Tributario;
import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.api.renta.InfoImpuesto;
import ec.gob.sri.movil.core.service.ImpuestoRentaBean;
import ec.gob.sri.movil.ws.util.MediaTypeRest;
import ec.gob.sri.movil.ws.util.RespuestaErrorFactory;

import javax.annotation.security.PermitAll;
import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Response;
import java.net.HttpURLConnection;
import java.util.List;

@Path("v1.0/impuestos/renta")
@Api(value = "/v1.0/impuestos/renta", description = "Información sobre el impuesto a la renta")
public class ImpuestoRentaService {

    private static final String NATURAL = "N";
    private static final String JURIDICA = "J";
    private static final int CANTIDAD_ASIGNAR_CONTRIBUYENTES = 100;

    @Inject
    private RespuestaErrorFactory respuestaErrorFactory;
    @Inject
    private ImpuestoRentaBean impuestoRentaBean;

    @GET
    @PermitAll
    @Produces({MediaTypeRest.APPLICATION_JSON})
    @Path("contribuyentes/{denominacion}")
    @ApiOperation(value = "obtener información de los contribuyentes", response = Tributario.class, responseContainer = "List")
    @ApiResponses(value = {
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_ACCEPTABLE, response = DetalleError.class, message = "Datos enviados incorrectos"),
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_FOUND, response = DetalleError.class, message = "Datos no encontrados"),
            @ApiResponse(code = HttpURLConnection.HTTP_OK, message = "OK")})
    public Response obtenerInformacionContribuyentes(@PathParam("denominacion") String denominacion,
                                                             @QueryParam("tipoPersona") String tipoPersona, @QueryParam("resultados") String resultados) {
        if (tipoPersona == null || resultados == null) {
            return respuestaErrorFactory.conCodigo("IR003", Response.Status.NOT_ACCEPTABLE);
        }
        List<Tributario> contribuyentesTotales;
        if (NATURAL.equals(tipoPersona)) {
            contribuyentesTotales = impuestoRentaBean.obtenerContribuyentes(denominacion, null);
        } else if (JURIDICA.equals(tipoPersona)) {
            contribuyentesTotales = impuestoRentaBean.obtenerContribuyentes(null, denominacion);
        } else {
            return respuestaErrorFactory.noEncontradoConCodigo("IR001");
        }
        return asignarContribuyentes(resultados, contribuyentesTotales);
    }

    private Response asignarContribuyentes(String resultados,
                                                   List<Tributario> contribuyentesTotales) {
        if (contribuyentesTotales == null || contribuyentesTotales.isEmpty()) {
            return respuestaErrorFactory.noEncontradoConCodigo("IR004");
        }
        List<Tributario> contribuyentes;
        if ("todos".equals(resultados)) {
            contribuyentes = contribuyentesTotales;
        } else {
            final Integer cantidad = Integer.parseInt(resultados);
            if (cantidad < CANTIDAD_ASIGNAR_CONTRIBUYENTES) {
                contribuyentes = contribuyentesTotales.subList(0, cantidad > contribuyentesTotales.size() ? contribuyentesTotales.size() : cantidad);
            } else {
                return respuestaErrorFactory.conCodigo("IR003", Response.Status.NOT_ACCEPTABLE);
            }
        }
        return Response.ok().entity(contribuyentes).build();
    }

    @GET
    @PermitAll
    @Produces({MediaTypeRest.APPLICATION_JSON})
    @Path("{identificacion}")
    @ApiOperation(value = "obtener información del impuesto a la renta", response = InfoImpuesto.class)
    @ApiResponses(value = {
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_ACCEPTABLE, response = DetalleError.class, message = "Datos enviados incorrectos"),
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_FOUND, response = DetalleError.class, message = "Datos no encontrados"),
            @ApiResponse(code = HttpURLConnection.HTTP_OK, message = "OK")})
    public Response obtenerInformacionImpuestos(@PathParam("identificacion") String identificacion,
                                                    @QueryParam("tipo") String tipo, @QueryParam("tipoPersona") String tipoPersona) {
        if (tipo == null || tipoPersona == null) {
            return respuestaErrorFactory.conCodigo("IR002", Response.Status.NOT_ACCEPTABLE, identificacion);
        }
        final InfoImpuesto infoImpuesto = impuestoRentaBean.obtenerImpuestoRenta(identificacion, tipo, tipoPersona);
        if (infoImpuesto == null) {
            return respuestaErrorFactory.noEncontradoConCodigo("IR004");
        }
        return Response.ok().entity(infoImpuesto).build();
    }
}
