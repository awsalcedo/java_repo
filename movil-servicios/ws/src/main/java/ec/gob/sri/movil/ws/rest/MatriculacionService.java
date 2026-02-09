package ec.gob.sri.movil.ws.rest;

import com.wordnik.swagger.annotations.Api;
import com.wordnik.swagger.annotations.ApiOperation;
import com.wordnik.swagger.annotations.ApiResponse;
import com.wordnik.swagger.annotations.ApiResponses;
import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.api.matriculacion.Vehiculo;
import ec.gob.sri.movil.core.service.MatriculacionBean;
import ec.gob.sri.movil.ws.util.MediaTypeRest;
import ec.gob.sri.movil.ws.util.RespuestaErrorFactory;
import ec.gov.sri.vehiculos.excepcion.ConsultaRecaudacionNoEncontradaException;
import ec.gov.sri.vehiculos.excepcion.ConsultaValoresPagarException;
import ec.gov.sri.vehiculos.excepcion.VehiculoDuplicadoException;
import ec.gov.sri.vehiculos.excepcion.VehiculoNoEncontradoException;

import javax.annotation.security.PermitAll;
import javax.inject.Inject;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Response;
import java.net.HttpURLConnection;
import java.util.logging.Level;
import java.util.logging.Logger;

import static java.lang.String.format;

@Path("v1.0/matriculacion")
@Api(value = "/v1.0/matriculacion", description = "Valores de Matricula")
public class MatriculacionService {

    private static final Logger LOG = Logger.getLogger(MatriculacionService.class.getName());
    @Inject
    private RespuestaErrorFactory respuestaErrorFactory;
    @Inject
    private MatriculacionBean matriculacionBean;

    @GET
    @PermitAll
    @Produces({MediaTypeRest.APPLICATION_JSON})
    @Path("valor/{identificacion}")
    @ApiOperation(value = "obtener información del vehiculo", response = Vehiculo.class)
    @ApiResponses(value = {
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_ACCEPTABLE, response = DetalleError.class, message = "Datos enviados incorrectos"),
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_FOUND, response = DetalleError.class, message = "Datos no encontrados"),
            @ApiResponse(code = HttpURLConnection.HTTP_OK, message = "OK")})
    public Response obtenerInformacionVehiculo(@PathParam("identificacion") String placaCamv) {
        try {
            final Vehiculo vehiculo = matriculacionBean.obtenerVehiculo(placaCamv);
            if (vehiculo == null) {
                return respuestaErrorFactory.noEncontradoConCodigo("MV001", placaCamv);
            } else {
                if ("El vehiculo no tiene registrado un propietario".equalsIgnoreCase(vehiculo.getInformacion())) {
                    return respuestaErrorFactory.noEncontradoConCodigo("MV003", placaCamv);
                }
                return Response.ok().entity(vehiculo).build();
            }
        } catch (ConsultaValoresPagarException e) {
            LOG.log(Level.FINE, format("Error al obtener valores a pagar de '%s'", placaCamv), e);
            return respuestaErrorFactory.noEncontradoConMensaje("Error al obtener los valores a pagar");
        } catch (VehiculoNoEncontradoException e) {
            LOG.log(Level.FINE, format("No Existe el vehiculo '%s'", placaCamv), e);
            return respuestaErrorFactory.noEncontradoConMensaje(format("No se encontro el vehiculo con la placa o campv %s", placaCamv));
        } catch (VehiculoDuplicadoException e) {
            LOG.log(Level.FINE, format("Se encontraron varios resultados para '%s'", placaCamv), e);
            return respuestaErrorFactory.noEncontradoConMensaje(format("Existe más de un vehiculo con la placa o campv %s", placaCamv));
        } catch (ConsultaRecaudacionNoEncontradaException e) {
            LOG.log(Level.FINE, format("Error al obtener informacion de '%s'", placaCamv), e);
            return respuestaErrorFactory.noEncontradoConMensaje("Error al obtener la información");
        }
    }

}
