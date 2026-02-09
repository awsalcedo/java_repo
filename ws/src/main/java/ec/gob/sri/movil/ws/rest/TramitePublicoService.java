package ec.gob.sri.movil.ws.rest;

import com.google.common.base.Optional;
import com.wordnik.swagger.annotations.*;
import ec.gob.sri.movil.api.tramites.TramitePublico;
import ec.gob.sri.movil.core.service.TramitePublicoBean;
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

@Path("v1.0/tramites")
@Api(value = "v1.0/tramites", description = "Servicios relacionados con trámite público")
public class TramitePublicoService {

    @Inject
    private TramitePublicoBean tramitePublicoBean;
    @Inject
    private RespuestaErrorFactory respuestaErrorFactory;

    @GET
    @PermitAll
    @Path("{numeroTramite}")
    @Produces({MediaTypeRest.APPLICATION_JSON})
    @ApiOperation(value = "Obtiene el detalle de un trámite público a partir del número de trámite", response = TramitePublico.class)
    @ApiResponses(value = {
            @ApiResponse(code = HttpURLConnection.HTTP_OK, message = "Ok"),
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_FOUND, message = "No encontrado")})
    public Response obtenerTramitePublico(
            @ApiParam(value = "Número de trámite", required = true) @PathParam("numeroTramite") final String numeroTramite) {
        final Optional<TramitePublico> tramitePublicoOptional = tramitePublicoBean.obtenerTramite(numeroTramite);
        if (tramitePublicoOptional.isPresent()) {
            return Response.ok().entity(tramitePublicoOptional.get()).build();
        }
        return respuestaErrorFactory.noEncontradoConMensaje("Trámite no encontrado");
    }
}
