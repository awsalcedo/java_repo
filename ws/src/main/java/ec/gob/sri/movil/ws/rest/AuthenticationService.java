package ec.gob.sri.movil.ws.rest;

import com.wordnik.swagger.annotations.Api;
import com.wordnik.swagger.annotations.ApiOperation;
import com.wordnik.swagger.annotations.ApiResponse;
import com.wordnik.swagger.annotations.ApiResponses;
import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.api.general.EstadoSistema;
import ec.gob.sri.movil.ws.util.MediaTypeRest;

import javax.annotation.security.PermitAll;
import javax.annotation.security.RolesAllowed;
import javax.ws.rs.OPTIONS;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Response;
import java.net.HttpURLConnection;


/**
 * Created by Victor Valencia on 30/12/2015.
 */

@Path("v2.0")
@Api(value = "/v2.0", description = "EndPoitn Dummy para la autenticación")
public class AuthenticationService {

    @POST
    @RolesAllowed("")
    @Path("/secured")
    @Produces({MediaTypeRest.APPLICATION_JSON})
    @ApiOperation(value = "Un endpoint dummy para la autenticación", response = EstadoSistema.class)
    @ApiResponses(value = {
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_FOUND, response = DetalleError.class, message = "Login Incorrecto"),
            @ApiResponse(code = HttpURLConnection.HTTP_OK, message = "OK")})
    public Response dummyEndPoint() {
        return Response.ok().entity("OK").build();
    }

    @OPTIONS
    @PermitAll
    @Path("/secured")
    public Response options() {
        return Response.ok("")
                .build();
    }
}
