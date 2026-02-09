package ec.gob.sri.movil.ws.rest;

import com.wordnik.swagger.annotations.*;
import ec.gob.sri.movil.api.agencia.Agencia;
import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.core.cache.TurnosCacheManager;
import ec.gob.sri.movil.core.service.AgenciaMovilBean;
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
import java.util.List;

@Path("v1.0/agencias")
@Api(value = "/v1.0/agencias", description = "Operaciones sobre agencias")
public class AgenciaService {

    private static final String CODIGO_ERROR_NO_ENCONTRADAS = "AG002";
    private static final String CODIGO_ERROR_NO_ENCONTRADAS_PROVINCIA = "AG001";

    @Inject
    private AgenciaMovilBean agenciaMovilBean;
    @Inject
    private TurnosCacheManager turnosCacheManager;
    @Inject
    private RespuestaErrorFactory respuestaErrorFactory;

    @GET
    @PermitAll
    @Produces({MediaTypeRest.APPLICATION_JSON})
    @ApiOperation(value = "obtener todas las agencias, incluyendo la información sobre turnos", response = Agencia.class, responseContainer = "List")
    @ApiResponses(value = {
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_FOUND, response = DetalleError.class, message = "Datos no encontrados"),
            @ApiResponse(code = HttpURLConnection.HTTP_OK, message = "OK")})
    public Response obtenerAgencias() {
        final List<Agencia> agencias = turnosCacheManager.obtenerListaAgenciasUnificadas();
        if (agencias==null || agencias.isEmpty()) {
            return respuestaErrorFactory.noEncontradoConCodigo(CODIGO_ERROR_NO_ENCONTRADAS);
        }
        return Response.ok().entity(agencias).build();
    }

    @GET
    @PermitAll
    @Produces({MediaTypeRest.APPLICATION_JSON})
    @Path("/{provincia}")
    @ApiOperation(value = "obtener las agencias en base a la provincia", response = Agencia.class, responseContainer = "List")
    @ApiResponses(value = {
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_FOUND, response = DetalleError.class, message = "Datos no encontrados"),
            @ApiResponse(code = HttpURLConnection.HTTP_OK, message = "OK")})
    public Response obtenerAgenciasProvincia(
            @ApiParam(value = "Nombre de la provincia", allowableValues = "nombres de provincias registradas", required = true)
            @PathParam("provincia") final String provincia) {
        final List<Agencia> agencias = agenciaMovilBean.obtenerAgencias(provincia);
        if (agencias.isEmpty()) {
            return respuestaErrorFactory.noEncontradoConCodigo(CODIGO_ERROR_NO_ENCONTRADAS_PROVINCIA);
        }
        return Response.ok().entity(agencias).build();
    }
}
