package ec.gob.sri.movil.ws.rest;

import com.wordnik.swagger.annotations.Api;
import com.wordnik.swagger.annotations.ApiOperation;
import com.wordnik.swagger.annotations.ApiResponse;
import com.wordnik.swagger.annotations.ApiResponses;
import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.api.general.EstadoConsulta;
import ec.gob.sri.movil.api.general.EstadoSistema;
import ec.gob.sri.movil.core.service.EstadoMovilBean;
import ec.gob.sri.movil.ws.util.EstadoUtil;
import ec.gob.sri.movil.ws.util.MediaTypeRest;
import ec.gob.sri.movil.ws.util.RespuestaErrorFactory;

import javax.annotation.security.PermitAll;
import javax.inject.Inject;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Response;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;

@Path("v1.0/estado")
@Api(value = "/v1.0/estado", description = "Estado de disponibilidad de la aplicación")
public class EstadoService {

    @Inject
    private RespuestaErrorFactory respuestaErrorFactory;
    @Inject
    private EstadoMovilBean estadoMovilBean;
    @Inject
    private EstadoUtil estadoUtil;

    @GET
    @PermitAll
    @Produces({MediaTypeRest.APPLICATION_JSON})
    @ApiOperation(value = "obtener el estado del sistema móvil", response = EstadoSistema.class)
    @ApiResponses(value = {
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_FOUND, response = DetalleError.class, message = "Datos no encontrados"),
            @ApiResponse(code = HttpURLConnection.HTTP_OK, message = "OK")})
    public Response obtenerEstadoSistema() {
        final EstadoSistema estadoSistema = estadoMovilBean.obtenerEstadoSistema();
        if (estadoSistema == null) {
            return respuestaErrorFactory.noEncontradoConCodigo("NO001");
        }
        final List<EstadoConsulta> estadoConsultas = estadoMovilBean.obtenerEstadoConsultas();
        if (estadoConsultas != null) {
            estadoSistema.setEstado(estadoConsultas);
            agregarEstadoConsultasCompatible(estadoSistema, estadoConsultas);
        }
        return Response.ok().entity(estadoSistema).build();
    }

    private void agregarEstadoConsultasCompatible(final EstadoSistema estadoSistema, final List<EstadoConsulta> estadoConsultas) {
        final List<EstadoConsulta> estadoConsultasCompatible = new ArrayList<>();
        for (final EstadoConsulta estadoConsulta : estadoConsultas) {
            if (estadoUtil.esFuncionalidadNueva(estadoConsulta.getIdConsulta())) {
                continue;
            }
            final EstadoConsulta estadoConsultaCompatible = crearEstadoConsulta();
            estadoConsultaCompatible.setIdConsulta(estadoConsulta.getIdConsulta());
            estadoConsultaCompatible.setHabilitada(estadoConsulta.isHabilitada());
            estadoConsultaCompatible.setMensajeSecundario(estadoConsulta.getMensajeSecundario());
            estadoConsultasCompatible.add(estadoConsultaCompatible);
        }
        estadoSistema.setEstadoConsultas(estadoConsultasCompatible);
    }

	private EstadoConsulta crearEstadoConsulta() {
		return new EstadoConsulta();
	}
}
