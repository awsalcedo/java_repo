package ec.gob.sri.movil.ws.rest;

import com.google.common.base.Optional;
import com.wordnik.swagger.annotations.Api;
import com.wordnik.swagger.annotations.ApiOperation;
import com.wordnik.swagger.annotations.ApiResponse;
import com.wordnik.swagger.annotations.ApiResponses;
import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.core.service.TwitterBean;
import ec.gob.sri.movil.ws.util.MediaTypeRest;
import ec.gob.sri.movil.ws.util.RespuestaErrorFactory;

import javax.annotation.security.PermitAll;
import javax.inject.Inject;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.Response;
import java.net.HttpURLConnection;
import java.util.List;

@Path("v1.0/twitter")
@Api(value = "/v1.0/twitter", description = "Obtención de twitts")
public class TwitterService {

    @Inject
    private RespuestaErrorFactory respuestaErrorFactory;
    @Inject
    private TwitterBean twitterBean;

    @GET
    @PermitAll
    @Produces({MediaTypeRest.APPLICATION_JSON})
    @ApiOperation(value = "obtener los twitts del SRI", response = String.class, responseContainer = "List")
    @ApiResponses(value = {
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_ACCEPTABLE, response = DetalleError.class, message = "Datos enviados incorrectos"),
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_FOUND, response = DetalleError.class, message = "Datos no encontrados"),
            @ApiResponse(code = HttpURLConnection.HTTP_OK, message = "OK")})
    public Response obtenerTwitts(@QueryParam("minId") Long minId, @QueryParam("cantidad") Integer cantidad) {
        if (cantidad == null) {
            return respuestaErrorFactory.conCodigo("TW001", Response.Status.NOT_ACCEPTABLE);
        }
        final List<String> twitts = twitterBean.obtenerTwitts(Optional.fromNullable(minId), cantidad);
        if (twitts == null) {
            return respuestaErrorFactory.noEncontradoConCodigo("TW002");
        }
        return Response.ok().entity(twitts.toString()).build();
    }

}
