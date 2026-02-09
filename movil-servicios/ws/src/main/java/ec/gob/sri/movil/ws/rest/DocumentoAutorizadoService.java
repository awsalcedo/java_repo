package ec.gob.sri.movil.ws.rest;

import com.wordnik.swagger.annotations.Api;
import com.wordnik.swagger.annotations.ApiOperation;
import com.wordnik.swagger.annotations.ApiResponse;
import com.wordnik.swagger.annotations.ApiResponses;
import ec.gob.sri.movil.api.facturacion.InfoDocumento;
import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.core.service.DocumentoAutorizadoBean;
import ec.gob.sri.movil.ws.util.MediaTypeRest;
import ec.gob.sri.movil.ws.util.RespuestaErrorFactory;

import javax.annotation.security.PermitAll;
import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Response;
import java.net.HttpURLConnection;
import java.util.Calendar;
import java.util.GregorianCalendar;

@Path("v1.0/documentoValido")
@Api(value = "/v1.0/documentoValido", description = "Validar documento autorizado")
public class DocumentoAutorizadoService {

    @Inject
    private RespuestaErrorFactory respuestaErrorFactory;
    @Inject
    private DocumentoAutorizadoBean documentoAutorizadoBean;

    @GET
    @PermitAll
    @Produces({MediaTypeRest.APPLICATION_JSON})
    @Path("{numeroDocumento}")
    @ApiOperation(value = "obtener la información del documento", response = InfoDocumento.class)
    @ApiResponses(value = {
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_ACCEPTABLE, response = DetalleError.class, message = "Datos enviados incorrectos"),
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_FOUND, response = DetalleError.class, message = "Datos no encontrados"),
            @ApiResponse(code = HttpURLConnection.HTTP_OK, message = "OK")})
    public Response obtenerInformacionDocumento(@PathParam("numeroDocumento") String numeroDocumento,
                                                     @QueryParam("tipoDocumento") String tipoDocumento, @QueryParam("autorizacion") String numeroAutorizacion,
                                                     @QueryParam("emision") String fechaEmision, @QueryParam("ruc") String ruc) {
        if (tipoDocumento == null || numeroAutorizacion == null || fechaEmision == null || ruc == null) {
            return respuestaErrorFactory.conCodigo("VD001", Response.Status.NOT_ACCEPTABLE);
        }
        //TODO Validar los campos que tengan datos correctos utilizar VD002
        final Calendar calendar = GregorianCalendar.getInstance();
        calendar.setTimeInMillis(Long.parseLong(fechaEmision));
        final InfoDocumento infoDocumento = documentoAutorizadoBean
                .obtenerDocumentoAutorizado(numeroDocumento, tipoDocumento, numeroAutorizacion, calendar.getTime(), ruc);
        if (infoDocumento == null) {
            return respuestaErrorFactory.noEncontradoConCodigo("VD003");
        }
        return Response.ok().entity(infoDocumento).build();

    }

}
