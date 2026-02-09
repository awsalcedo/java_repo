package ec.gob.sri.movil.ws.rest;

import com.wordnik.swagger.annotations.*;
import ec.gob.sri.movil.api.comun.Tributario;
import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.api.renta.InfoDeuda;
import ec.gob.sri.movil.core.service.DeudasFirmesBean;
import ec.gob.sri.movil.ws.util.MediaTypeRest;
import ec.gob.sri.movil.ws.util.RespuestaErrorFactory;

import javax.annotation.security.PermitAll;
import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Response;
import java.net.HttpURLConnection;
import java.util.List;

@Path("v1.0/deudas")
@Api(value = "/v1.0/deudas", description = "Operaciones sobre deudas firmes")
public class DeudaFirmeService {

    private static final int LONGITUD_RUC = 13;
    private static final String SUFIJO_RUC = "001";
    private static final int CANTIDAD_ASIGNAR_CONTRIBUYENTES = 100;

    @Inject
    private RespuestaErrorFactory respuestaErrorFactory;
    @Inject
    private DeudasFirmesBean deudasFirmesBean;

    @GET
    @PermitAll
    @Produces({MediaTypeRest.APPLICATION_JSON})
    @Path("porIdentificacion/{identificacion}")
    @ApiOperation(value = "obtener las deudas por identificacion", response = InfoDeuda.class)
    @ApiResponses(value = {
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_ACCEPTABLE, response = DetalleError.class, message = "Datos enviados incorrectos"),
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_FOUND, response = DetalleError.class, message = "Datos no encontrados"),
            @ApiResponse(code = HttpURLConnection.HTTP_OK, message = "OK")})
    public Response obtenerDeudasFirmesPorIdentificacion(@ApiParam(value = "Identificación del Ciudadano", allowableValues = "Cédula o Ruc del Ciudadano", required = true)
                                                          @PathParam("identificacion") String identificacion, @ApiParam(value = "Tipo de Persona", allowableValues = "Se permiten los valores para personas: N -> Naturales o J -> Juridicos", required = true)
                                                          @QueryParam("tipoPersona") String tipoPersona) {
        if (identificacion.length() == LONGITUD_RUC && !identificacion.endsWith(SUFIJO_RUC)) {
            return respuestaErrorFactory.noEncontradoConCodigo("DF002", identificacion);
        }
        final InfoDeuda infoDeuda = deudasFirmesBean.obtenerDeudasFirmesPorIdentificacion(identificacion, tipoPersona);
        if (infoDeuda == null) {
            return respuestaErrorFactory.noEncontradoConCodigo("DF002", identificacion);
        }
        return Response.ok().entity(infoDeuda).build();
    }

    @GET
    @PermitAll
    @Produces({MediaTypeRest.APPLICATION_JSON})
    @Path("porDenominacion/{denominacion}")
    @ApiOperation(value = "obtener listado de contribuyentes", response = Tributario.class, responseContainer = "List")
    @ApiResponses(value = {
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_ACCEPTABLE, response = DetalleError.class, message = "Datos enviados incorrectos"),
            @ApiResponse(code = HttpURLConnection.HTTP_OK, message = "OK")})
    public Response obtenerDeudasFirmesPorDenominacion(@ApiParam(value = "Denominación: Apellidos, Nombres o Razón Social", allowableValues = "Texto a ser buscado", required = true)
                                                               @PathParam("denominacion") String denominacion,
                                                               @ApiParam(value = "Tipo Persona", allowableValues = "Se permiten los valores para personas: N -> Naturales o J -> Juridicos", required = true)
                                                               @QueryParam("tipoPersona") String tipoPersona,
                                                               @ApiParam(value = "Resultados", allowableValues = "Número de resultados o la palabra 'Todos'", required = true)
                                                               @QueryParam("resultados") String resultados) {
        if (tipoPersona == null || resultados == null) {
            return respuestaErrorFactory.conCodigo("DF001", Response.Status.NOT_ACCEPTABLE);
        }
        final List<Tributario> contribuyentesTotales = deudasFirmesBean.obtenerDeudasFirmesPorDenominacion(denominacion, tipoPersona);
        return asignarContribuyentes(denominacion, resultados, contribuyentesTotales);
    }

    private Response asignarContribuyentes(String denominacion, String resultados, List<Tributario> contribuyentesTotales) {
        if (contribuyentesTotales == null || contribuyentesTotales.isEmpty()) {
            return respuestaErrorFactory.conCodigo("DF002", Response.Status.NOT_FOUND, denominacion);
        }
        if ("todos".equals(resultados)) {
            return Response.ok().entity(contribuyentesTotales).build();
        } else {
            final Integer cantidad = Integer.parseInt(resultados);
            if (cantidad < CANTIDAD_ASIGNAR_CONTRIBUYENTES) {
                final List<Tributario> contribuyentes = contribuyentesTotales.subList(0, cantidad > contribuyentesTotales.size() ? contribuyentesTotales.size() : cantidad);
                return Response.ok().entity(contribuyentes).build();
            } else {
                return respuestaErrorFactory.conCodigo("DF001", Response.Status.NOT_ACCEPTABLE);
            }
        }
    }

}
