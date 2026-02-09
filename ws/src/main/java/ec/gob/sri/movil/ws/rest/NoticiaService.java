package ec.gob.sri.movil.ws.rest;

import com.google.common.base.Optional;
import com.wordnik.swagger.annotations.Api;
import com.wordnik.swagger.annotations.ApiOperation;
import com.wordnik.swagger.annotations.ApiResponse;
import com.wordnik.swagger.annotations.ApiResponses;
import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.api.noticia.Noticia;
import ec.gob.sri.movil.api.noticia.NoticiaResumen;
import ec.gob.sri.movil.core.service.NoticiaBean;
import ec.gob.sri.movil.ws.util.MediaTypeRest;
import ec.gob.sri.movil.ws.util.RespuestaErrorFactory;

import javax.annotation.security.PermitAll;
import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;
import java.net.HttpURLConnection;
import java.util.List;

import static javax.ws.rs.core.Response.Status.OK;

@Path("v1.0/noticias")
@Api(value = "/v1.0/noticias", description = "Obtención de las noticias")
public class NoticiaService {

    @Inject
    private NoticiaBean noticiaBean;
    @Inject
    private RespuestaErrorFactory respuestaErrorFactory;
    @Context
    private UriInfo uriInfo;

    @GET
    @PermitAll
    @Produces({MediaTypeRest.APPLICATION_JSON})
    @Path("destacadas")
    @ApiOperation(value = "obtener las noticias destacadas", response = Noticia.class, responseContainer = "List")
    @ApiResponses(value = {
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_ACCEPTABLE, response = DetalleError.class, message = "Datos enviados incorrectos"),
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_FOUND, response = DetalleError.class, message = "Datos no encontrados"),
            @ApiResponse(code = HttpURLConnection.HTTP_OK, message = "OK")})
    public Response obtenerNoticiasDestacadas() {
        final List<Noticia> noticias = noticiaBean.obtenerNoticiasDestacadas();
        if (noticias.isEmpty()) {
            return respuestaErrorFactory.noEncontradoConCodigo("NO001");
        }
        for (Noticia noticia : noticias) {
            noticia.setUrlImagenPortada(uriInfo.getBaseUri().toASCIIString() + noticia.getUrlImagenPortada());
        }
        return Response.status(OK).entity(noticias).build();
    }

    @GET
    @Produces({MediaTypeRest.APPLICATION_JSON})
    @ApiOperation(value = "obtener las noticias generales", response = NoticiaResumen.class, responseContainer = "List")
    @ApiResponses(value = {
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_ACCEPTABLE, response = DetalleError.class, message = "Datos enviados incorrectos"),
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_FOUND, response = DetalleError.class, message = "Datos no encontrados"),
            @ApiResponse(code = HttpURLConnection.HTTP_OK, message = "OK")})
    @PermitAll
    public Response obtenerNoticiasGenerales(@QueryParam("desde") Integer desde, @QueryParam("cantidad") Integer cantidad) {
        final List<NoticiaResumen> noticias = noticiaBean.obtenerNoticiasResumen(desde - 1, cantidad);
        if (noticias.isEmpty()) {
            return respuestaErrorFactory.noEncontradoConCodigo("NO003");
        }
        return Response.status(OK).entity(noticias).build();
    }

    @GET
    @PermitAll
    @Produces({MediaTypeRest.APPLICATION_JSON})
    @Path("{identificador}")
    @ApiOperation(value = "obtener noticia por identificación", response = Noticia.class)
    @ApiResponses(value = {
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_FOUND, response = DetalleError.class, message = "Datos no encontrados"),
            @ApiResponse(code = HttpURLConnection.HTTP_OK, message = "OK")})
    public Response obtenerNoticia(@PathParam("identificador") Long identificacion) {
        final Optional<Noticia> noticiaOptional = noticiaBean.obtenerNoticia(identificacion);
        if (noticiaOptional.isPresent()) {
            final Noticia noticia = noticiaOptional.get();
            noticia.setUrlImagenPortada("https://srienlinea.sri.gob.ec/movil-servicios/api/" + noticia.getUrlImagenPortada());
            return Response.status(OK).entity(noticia).build();
        }
        return respuestaErrorFactory.noEncontradoConCodigo("NO005");
    }
}
