package ec.gob.sri.movil.ws.rest;

import com.wordnik.swagger.annotations.Api;
import com.wordnik.swagger.annotations.ApiOperation;
import com.wordnik.swagger.annotations.ApiResponse;
import com.wordnik.swagger.annotations.ApiResponses;
import ec.gob.sri.movil.api.facturacion.EstadoTributario;
import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.core.service.EstadoTributarioBean;
import ec.gob.sri.movil.ws.util.MediaTypeRest;
import ec.gob.sri.movil.ws.util.RespuestaErrorFactory;

import javax.annotation.security.PermitAll;
import javax.inject.Inject;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Response;
import java.net.HttpURLConnection;

@Path("v1.0/estadoTributario")
@Api(value = "/v1.0/estadoTributario", description = "Valida el estado tributario")
public class EstadoTributarioService {

    private static final String CODIGO_ERROR_NO_ENCONTRADO = "ET001";
    private static final String CODIGO_ERROR_RUC_MAL_FORMADO = "ET002";
    private static final int LONGITUD_RUC = 13;

    @Inject
    private EstadoTributarioBean estadoTributarioBean;
    @Inject
    private RespuestaErrorFactory respuestaErrorFactory;

    @GET
    @PermitAll
    @Produces({MediaTypeRest.APPLICATION_JSON})
    @Path("{ruc}")
    @ApiOperation(value = "Obtiene el estado tributario", response = EstadoTributario.class)
    @ApiResponses(value = {
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_ACCEPTABLE, response = DetalleError.class, message = "Datos enviados incorrectos"),
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_FOUND, response = DetalleError.class, message = "Datos no encontrados"),
            @ApiResponse(code = HttpURLConnection.HTTP_OK, message = "OK")})
    public Response obtenerEstadoTributario(@PathParam("ruc") final String ruc) {
        if (ruc.length() != LONGITUD_RUC) {
            return respuestaErrorFactory.conCodigo(CODIGO_ERROR_RUC_MAL_FORMADO, Response.Status.NOT_ACCEPTABLE);
        }
        final EstadoTributario estadoTributario = estadoTributarioBean.obtenerEstadoTributario(ruc);
        if (estadoTributario == null) {
            return respuestaErrorFactory.noEncontradoConCodigo(CODIGO_ERROR_NO_ENCONTRADO);
        }
        return Response.ok().entity(estadoTributario).build();
    }

}
