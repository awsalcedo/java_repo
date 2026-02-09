package ec.gob.sri.movil.ws.rest;

import com.wordnik.swagger.annotations.*;

import ec.gob.sri.movil.api.agencia.Agencia;
import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.api.general.MensajeExitoTurnos;
import ec.gob.sri.movil.api.turnos.*;
import ec.gob.sri.movil.core.cache.TurnosCacheManager;
import ec.gob.sri.movil.core.service.TurnosIntegracionBean;
import ec.gob.sri.movil.core.util.Constantes;
import ec.gob.sri.movil.core.util.FechaUtil;
import ec.gob.sri.movil.ws.util.MediaTypeRest;
import ec.gob.sri.movil.ws.util.RespuestaErrorFactory;

import org.joda.time.DateTime;

import javax.annotation.security.PermitAll;
import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.Response;

import java.net.HttpURLConnection;
import java.util.List;

/**
 * Created by Victor Valencia on 06/10/2015.
 */

@Path("v1.0/turnos")
@Api(value = "/v1.0/turnos", description = "Funciones y metodos para obtener, visualizar y eliminar turnos")
public class TurnosIntegracionService {


    private static final String ID_AGENCIA_DESC = "Id de la Agencia";
    private static final String ID_AGENCIA="idgencia";
    private static final int HORAS_RESTAR = 1;
    private static final String PRUEBA_APP = "Prueba App";

    @Inject
    private RespuestaErrorFactory respuestaErrorFactory;
    @Inject
    private TurnosIntegracionBean turnosIntegracionBean;
    @Inject
    private TurnosCacheManager turnosCacheManager;


    @GET
    @PermitAll
    @Produces({MediaTypeRest.APPLICATION_JSON})
    @Path("/agencias/{idgencia}")
    @ApiOperation(value = "Obtener una agencia de turnos , mediante su codigo", response = AgenciaTurnos.class)
    @ApiResponses(value = {
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_FOUND, response = DetalleError.class, message = "Agencia no encontrada"),
            @ApiResponse(code = HttpURLConnection.HTTP_OK, message = "OK")})
    public Response obtenerAgenciaMovil(@ApiParam(value = ID_AGENCIA_DESC, required = true)
                                        @PathParam(ID_AGENCIA) Integer idAgencia) {
        final AgenciaTurnos agencia = turnosCacheManager.obtenerAgenciaTurnos(idAgencia);
        if (agencia ==null) {
            return respuestaErrorFactory.noEncontradoConMensaje("No se ha encontrado la agencia como habilitada para turnos");
        }
        return Response.ok().entity(agencia).build();
    }


    @GET
    @PermitAll
    @Produces({MediaTypeRest.APPLICATION_JSON})
    @Path("/agencias/{idgencia}/servicios")
    @ApiOperation(value = "Obtener una agencia de turnos , mediante su codigo", response = InfoServicio.class, responseContainer = "List")
    @ApiResponses(value = {
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_FOUND, response = DetalleError.class, message = "Servicios para la agencia no encontrados"),
            @ApiResponse(code = HttpURLConnection.HTTP_OK, message = "OK")})
    public Response obtenerServiciosAgencia(@ApiParam(value = ID_AGENCIA_DESC, required = true)
                                            @PathParam(ID_AGENCIA) Integer idAgencia) {

    	final List<Agencia> agencias = turnosCacheManager.obtenerListaAgenciasUnificadas();
    	if (agencias==null || agencias.isEmpty()) {
            return respuestaErrorFactory.noEncontradoConCodigo("No se ha podido obtener la lista de agencias unificadas");
    	}
    	
    	final List<String> listaHoraAtencionInicioFinAgencia = turnosIntegracionBean.obtenerHoraInicioFinAtencionAgencia(agencias, idAgencia);
    	
    	if(listaHoraAtencionInicioFinAgencia == null){
    		return respuestaErrorFactory.noEncontradoConMensaje("No se han encontrado el horario de atencion para la agencia seleccionada");
    	}
    	
    	final FechaUtil fechaUtil = new FechaUtil();
        final DateTime fechaHora = DateTime.now();
        String mensajeHorario= fechaUtil.verificarHorarioPedirTurno(fechaHora, listaHoraAtencionInicioFinAgencia);
        if("OK".equals(mensajeHorario)) {
            final List<InfoServicio> infoServicios = turnosCacheManager.obtenerServiciosAgencia(idAgencia);
            if (infoServicios == null) {
                return respuestaErrorFactory.noEncontradoConMensaje("No se han encontrado los servicios para la agencia seleccionada");
            }
            return Response.ok().entity(infoServicios).build();
        }else{
            return respuestaErrorFactory.prohibidoConMensajeYCodigo("TD002",mensajeHorario);
        }
    }


    @POST
    @PermitAll
    @Produces({MediaTypeRest.APPLICATION_JSON})
    @Path("/agencias/{idgencia}/servicios/{idservicio}/turno")
    @ApiOperation(value = "Obtener un turno, para la agencia y servicio seleccionados", response = Turno.class)
    @ApiResponses(value = {
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_FOUND, response = DetalleError.class, message = "El turno no se ha podido timbrar"),
            @ApiResponse(code = HttpURLConnection.HTTP_OK, message = "OK")})
    public Response obtenerTurnoAgencia(@ApiParam(value = ID_AGENCIA_DESC, required = true)
                                        @PathParam(ID_AGENCIA) Integer idAgencia,
                                        @ApiParam(value = "Id del Servicio", required = true)
                                        @PathParam("idservicio") Integer idServicio){
    	
       final List<Agencia> agencias = turnosCacheManager.obtenerListaAgenciasUnificadas();
       if (agencias==null || agencias.isEmpty()) {
           return respuestaErrorFactory.noEncontradoConCodigo("No se ha podido obtener la lista de agencias unificadas");
       }
    	
       final List<String> listaHoraAtencionInicioFinAgencia = turnosIntegracionBean.obtenerHoraInicioFinAtencionAgencia(agencias, idAgencia);
     	
       final FechaUtil fechaUtil = new FechaUtil();
       DateTime fechaHora = obtenerFechaHoraActual(idAgencia);
       String mensajeHorario= fechaUtil.verificarHorarioPedirTurno(fechaHora, listaHoraAtencionInicioFinAgencia);
       Integer couta = 0;

        if (!PRUEBA_APP.equals(turnosCacheManager.obtenerNombreServicioAgencia(idAgencia, idServicio))) {
            couta = turnosCacheManager.obtenerParaServicioCuotaAgenciaHora(idAgencia, fechaHora.getHourOfDay());
        }

        if("OK".equals(mensajeHorario)) {
            if(couta > 0) {
                final Turno turno = turnosIntegracionBean.realizarPeticionTurno(idAgencia, idServicio);

                if (turno == null) {
                    turnosCacheManager.restablecerCuotaAgenciaHora(idAgencia, fechaHora.getHourOfDay());
                    return respuestaErrorFactory.noEncontradoConMensaje("No se puede solicitar turnos en este momento, intente más tarde.");
                } else {
                    return Response.ok().entity(turno).build();
                }
            }else{
                return respuestaErrorFactory.noEncontradoConMensajeYCodigo("TD001",
                        String.format("No hay turnos disponibles. Para una óptima atención, solicite su turno dentro de %d minutos.",
                                60 - fechaHora.getMinuteOfHour()));
            }
        }else{
            return respuestaErrorFactory.prohibidoConMensajeYCodigo("TD002",mensajeHorario);
        }
    }
    
    
    @GET
    @PermitAll
    @Produces({MediaTypeRest.APPLICATION_JSON})
    @Path("/agencias/{idgencia}/infoTurnoEspera")
    @ApiOperation(value = "Obtener informacion del tiempo y personas en espera de una agencia", response = Turno.class)
    @ApiResponses(value = {
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_FOUND, response = DetalleError.class, message = "No se ha podido obtener informacion del tiempo y personas en espera de una agencia"),
            @ApiResponse(code = HttpURLConnection.HTTP_OK, message = "OK")})
    public Response obtenerInformacionTurnoEsperaAgencia(@ApiParam(value = ID_AGENCIA_DESC, required = true)
                                                   @PathParam(ID_AGENCIA) Integer idAgencia) {
        final AgenciaTurnos infoTurno = turnosIntegracionBean.realizarPeticionAgenciaTurnos(idAgencia);
        Turno turno;
        if (infoTurno ==null) {
            return respuestaErrorFactory.noEncontradoConMensaje("No se ha podido obtener información del tiempo y personas en espera de una agencia");
        } else {
        	turno = new Turno();
        	turno.setIdAgencia(idAgencia);
        	turno.setContribuyentesEnEspera(infoTurno.getCustomersWaiting());
            turno.setMaximoTiempoEspera(infoTurno.getMaxWaitingTime());
        }
        return Response.ok().entity(turno).build();
    }

    private DateTime obtenerFechaHoraActual(Integer idAgencia) {
		DateTime fechaHora = null;
		   if(Constantes.AGENCIA_SANTA_CRUZ == idAgencia || Constantes.AGENCIA_SAN_CRISTOBAL == idAgencia){
			   fechaHora = DateTime.now().minusHours(HORAS_RESTAR);
		   }else
		   {
			   fechaHora = DateTime.now();
		   }
		return fechaHora;
	}

    @GET
    @PermitAll
    @Produces({MediaTypeRest.APPLICATION_JSON})
    @Path("/agencias/{idgencia}/listaturnos/{idturno}")
    @ApiOperation(value = "Obtener informacion de un turno previamente obtenido", response = Turno.class)
    @ApiResponses(value = {
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_FOUND, response = DetalleError.class, message = "No se ha podido obtener informacion del turno"),
            @ApiResponse(code = HttpURLConnection.HTTP_OK, message = "OK")})
    public Response obtenerInformacionTurnoAgencia(@ApiParam(value = ID_AGENCIA_DESC, required = true)
                                                   @PathParam(ID_AGENCIA) Integer idAgencia,
                                                   @ApiParam(value = "Id del turno", required = true)
                                                   @PathParam("idturno") Integer idTurno){
        final InfoTurno infoTurno = turnosIntegracionBean.realizarPeticionInformacionTurno(idAgencia, idTurno);
        if (infoTurno ==null) {
            return respuestaErrorFactory.noEncontradoConMensaje("No se ha podido obtener información del turno");
        }
        return Response.ok().entity(infoTurno).build();
    }


    @DELETE
    @PermitAll
    @Produces({MediaTypeRest.APPLICATION_JSON})
    @Path("/agencias/{idgencia}/servicios/{idservicio}/turno/{idturno}")
    @ApiOperation(value = "Cancelar un turno, para la agencia y servicio seleccionados", response = MensajeExitoTurnos.class)
    @ApiResponses(value = {
            @ApiResponse(code = HttpURLConnection.HTTP_NOT_FOUND, response = DetalleError.class, message = "Error al cancelar turno"),
            @ApiResponse(code = HttpURLConnection.HTTP_OK, message = "OK")})
    public Response cancelarTurnoAgencia(@ApiParam(value = ID_AGENCIA_DESC, required = true)
                                        @PathParam(ID_AGENCIA) Integer idAgencia,
                                        @ApiParam(value = "Id del Servicio", required = true)
                                        @PathParam("idservicio") Integer idServicio,
                                        @ApiParam(value = "Id del turno", required = true)
                                        @PathParam("idturno") Integer idTurno){
        final String respuestaEliminacion = turnosIntegracionBean.realizarPeticionCancelarTurno(idAgencia,idServicio,idTurno);
        String[] partes = respuestaEliminacion.split("::");

        if ("404".equals(partes[0])) {
            return respuestaErrorFactory.noEncontradoConMensaje(partes[1]);
        }
        return Response.ok().entity(new MensajeExitoTurnos(idTurno, partes[1])).build();
    }

    @OPTIONS
    @PermitAll
    @Path("{path : .*}")
    public Response options() {
        return Response.ok("").build();
    }
}
