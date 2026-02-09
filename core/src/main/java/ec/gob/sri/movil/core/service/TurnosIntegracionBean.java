package ec.gob.sri.movil.core.service;

import static java.util.logging.Level.FINE;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;
import javax.ws.rs.core.Response;

import org.jboss.resteasy.client.ClientResponse;
import org.jboss.resteasy.util.GenericType;

import ec.gob.sri.movil.api.agencia.Agencia;
import ec.gob.sri.movil.api.turnos.*;
import ec.gob.sri.movil.core.RestClientConf;
import ec.gob.sri.movil.core.RestClientProd;
import ec.gob.sri.movil.core.mapper.InfoTurnosDeserializer;
import ec.gob.sri.movil.core.mapper.ObjetosMapper;
import ec.gob.sri.movil.core.mapper.TurnosDeserializer;
import ec.gob.sri.movil.core.util.MetodoHttp;
import ec.gob.sri.movil.core.util.RestClient;
import ec.gob.sri.movil.persistencia.dao.ParametroMovilStore;


/**
 * Created by Victor Valencia on 22/09/2015.
 */

@Stateless
@TransactionAttribute(TransactionAttributeType.NEVER)
public class TurnosIntegracionBean {

   private static final Logger LOGGER = Logger.getLogger(TurnosIntegracionBean.class.getName());

   @Inject
   private ParametroMovilStore parametroMovilStore;

   @Inject
   @RestClientConf(serverUrl = "URL_REST_TURNOS",usuario="usuarioSDK",clave="claveSDK")
   @RestClientProd
   private RestClient restClientTurnosSdk;


   @Inject
   @RestClientConf(serverUrl = "URL_REST_TURNOS",usuario="usuarioMobile",clave="claveMobile")
   @RestClientProd
   private RestClient restClientTurnosMobile;

   @TransactionAttribute(TransactionAttributeType.SUPPORTS)
   public List<AgenciaTurnos> realizarPeticionAgenciasTurnos() {
      ClientResponse<List<AgenciaTurnos>> respuestaObjetosAgencias = restClientTurnosSdk.makeRequest("rest/managementinformation/branches", MetodoHttp.GET.getDescripcion());
      if(Response.Status.OK.equals(respuestaObjetosAgencias.getResponseStatus())) {
         return respuestaObjetosAgencias.getEntity(new GenericType<List<AgenciaTurnos>>(){});
      }
      else {
         return null;
      }
   }

   public AgenciaTurnos realizarPeticionAgenciaTurnos(Integer codigoAgenciaTurnos){
      String urlCodigoAgenciaTurnos = String.format("rest/managementinformation/v2/branches/%d",codigoAgenciaTurnos);

      ClientResponse<AgenciaTurnos> respuestaObjetoAgencia = restClientTurnosSdk.makeRequest(urlCodigoAgenciaTurnos, MetodoHttp.GET.getDescripcion());
      if(Response.Status.OK.equals(respuestaObjetoAgencia.getResponseStatus())) {
         return respuestaObjetoAgencia.getEntity(new GenericType<AgenciaTurnos>(){});
      }
      else {
         return null;
      }
   }


   @TransactionAttribute(TransactionAttributeType.SUPPORTS)
   public List<ServicioSDKAgencia> realizarPeticionServiciosPorAgencia(Integer codigoAgenciaTurnos){
      String urlCodigoAgenciaTurnos = String.format("rest/servicepoint/branches/%d/services",codigoAgenciaTurnos);
      ClientResponse<List<ServicioSDKAgencia>> respuestaServiciosAgencia= restClientTurnosSdk.makeRequest(urlCodigoAgenciaTurnos, MetodoHttp.GET.getDescripcion());
      if(Response.Status.OK.equals(respuestaServiciosAgencia.getResponseStatus())) {
         return respuestaServiciosAgencia.getEntity(new GenericType<List<ServicioSDKAgencia>>(){});
      }
      else {
         return null;
      }
   }

   @TransactionAttribute(TransactionAttributeType.SUPPORTS)
   public List<ServicioMovilAgencia> realizarPeticionServiciosMobiles(){
      String urlCodigoAgenciaTurnos ="mobile/rest/services/";
      ClientResponse<List<ServicioMovilAgencia>> respuestaServiciosAgencia = restClientTurnosMobile.makeRequest(urlCodigoAgenciaTurnos, MetodoHttp.GET.getDescripcion());
      if(Response.Status.OK.equals(respuestaServiciosAgencia.getResponseStatus())) {
         return respuestaServiciosAgencia.getEntity(new GenericType<List<ServicioMovilAgencia>>(){});
      }
      else {
         return null;
      }
   }

   public List<ColaAgencia> realizarPeticionColasPorAgencia(Integer codigoAgenciaTurnos){
      String urlCodigoAgenciaTurnos = String.format("rest/managementinformation/branches/%d/queues",codigoAgenciaTurnos);
      ClientResponse<List<ColaAgencia>> respuestaObjectosColas = restClientTurnosSdk.makeRequest(urlCodigoAgenciaTurnos, MetodoHttp.GET.getDescripcion());
      if(Response.Status.OK.equals(respuestaObjectosColas.getResponseStatus())) {
         return respuestaObjectosColas.getEntity(new GenericType<List<ColaAgencia>>(){});
      }
      else {
         return null;
      }
   }


   public ColaAgenciaEntry realizarPeticionColaAgencia(Integer codigoAgenciaTurnos, Integer colaId){
      String urlCodigoAgenciaTurnos = String.format("rest/entrypoint/branches/%d/queues/%d",codigoAgenciaTurnos,colaId);
      ClientResponse<ColaAgenciaEntry> respuestaObjectosColas = restClientTurnosSdk.makeRequest(urlCodigoAgenciaTurnos, MetodoHttp.GET.getDescripcion());
      if(Response.Status.OK.equals(respuestaObjectosColas.getResponseStatus())) {
         return respuestaObjectosColas.getEntity(new GenericType<ColaAgenciaEntry>(){});
      }
      else {
         return null;
      }
   }

   public Turno realizarPeticionTurno(Integer codigoAgenciaTurnos, Integer codigoServicioAgencia) {
      String urlCodigoAgenciaTurnos = String.format("mobile/rest/services/%d/branches/%d/ticket/issue?delay=0",codigoServicioAgencia,codigoAgenciaTurnos);
      ClientResponse<String> respuestaObjectosTurno = restClientTurnosMobile.makeRequest(urlCodigoAgenciaTurnos, MetodoHttp.POST.getDescripcion());
      String objetoJson = respuestaObjectosTurno.getEntity(new GenericType<String>() {
      });
      ObjetosMapper mapper = new ObjetosMapper();
      Turno turno;
      LOGGER.log(FINE,"Objeto json turno: " + objetoJson);

      if(Response.Status.OK.equals(respuestaObjectosTurno.getResponseStatus())) {
         try {        	
        	AgenciaTurnos agenciaTurnos = realizarPeticionAgenciaTurnos(codigoAgenciaTurnos);
        	
            turno= mapper.deserializarObjeto(objetoJson,Turno.class, new TurnosDeserializer());
            turno.setMensaje(parametroMovilStore.obtenerPorNombre("mensajeTicket").getValorParametro());
            turno.setContribuyentesEnEspera(agenciaTurnos.getCustomersWaiting());
            turno.setMaximoTiempoEspera(agenciaTurnos.getMaxWaitingTime());
            return turno;
         } catch (IOException e) {
            LOGGER.severe("Se ha producido un error al deserializar el turno");
            return null;
         }
      } else {
         return null;
      }
   }

   
   public InfoTurno realizarPeticionInformacionTurno(Integer codigoAgenciaTurnos,Integer codigoTurno) {
      String urlInformacionTurno = String.format("rest/entrypoint/branches/%d/visits/%d",codigoAgenciaTurnos,codigoTurno);
      ClientResponse<String> respuestaObjectoTurno = restClientTurnosSdk.makeRequest(urlInformacionTurno, MetodoHttp.GET.getDescripcion());
      String objetoJson = respuestaObjectoTurno.getEntity(new GenericType<String>(){});
      ObjetosMapper mapper = new ObjetosMapper();
      InfoTurno infoTurno;
      LOGGER.log(FINE,"Objeto json turno: " + objetoJson);

      if(Response.Status.OK.equals(respuestaObjectoTurno.getResponseStatus())) {
         try {
            infoTurno= mapper.deserializarObjeto(objetoJson,InfoTurno.class, new InfoTurnosDeserializer());
            return infoTurno;
         } catch (IOException e) {
            LOGGER.severe("Se ha producido un error al deserializar el turno");
            return null;
         }
      }
      else {
         return null;
      }
   }

   public String realizarPeticionCancelarTurno(Integer codigoAgenciaTurnos, Integer codigoServicioAgencia,Integer codigoTurno){
      String urlCodigoAgenciaTurnos = String.format("mobile/rest/services/%d/branches/%d/ticket/%d",codigoServicioAgencia,codigoAgenciaTurnos,codigoTurno);

      ClientResponse<String> respuestaBorrarTurno= restClientTurnosMobile.makeRequest(urlCodigoAgenciaTurnos, MetodoHttp.DELETE.getDescripcion());

      if(Response.Status.NO_CONTENT.equals(respuestaBorrarTurno.getResponseStatus())) {
         return "200::Turno eliminado con éxito";
      }
      else {
         return String.format("404::Error al cancelar turno %d", codigoTurno);
      }
   }

   @TransactionAttribute(TransactionAttributeType.SUPPORTS)
   public  List<Agencia> unificarInformacionAgencias(List<Agencia> listaAgencias,List<AgenciaTurnos> agenciasMoviles){
      Map mapaAgencias;

      mapaAgencias = transformarMapaListaAgenciasTurnos(agenciasMoviles);
      if(mapaAgencias==null || mapaAgencias.isEmpty()){
         return listaAgencias;
      }else {
         for (Agencia agencia : listaAgencias) {
            if (agencia.getCodigoAgenciaTurnos() != null) {
               agencia.setTurnosHabilitados(mapaAgencias.get(agencia.getCodigoAgenciaTurnos()) != null);
            }
         }
      }
      return listaAgencias;
   }

   private Map transformarMapaListaAgenciasTurnos(List<AgenciaTurnos> listaAgenciasTurnos){
	   ConcurrentHashMap<Integer,AgenciaTurnos> resultado = new ConcurrentHashMap<Integer,AgenciaTurnos>();
         if(listaAgenciasTurnos==null || listaAgenciasTurnos.isEmpty()){
            return null;
         }else {
            for (AgenciaTurnos agencia : listaAgenciasTurnos) {
               resultado.put(agencia.getId(), agencia);
            }
         }
         return resultado;
   }

   @TransactionAttribute(TransactionAttributeType.SUPPORTS)
   public List<InfoServicio> obternerServiciosMovilesAgencia(Integer idAgencia,List<ServicioMovilAgencia> serviciosMoviles){
      LOGGER.log(FINE,"obternerServiciosMovilesAgencia idAgencia: ........."+idAgencia);
      final List<ServicioSDKAgencia> serviciosAgencia = realizarPeticionServiciosPorAgencia(idAgencia);
      List<InfoServicio> infoServiciosColasAgencias = new ArrayList<>();
      if(serviciosAgencia==null || serviciosAgencia.isEmpty()|| serviciosMoviles==null || serviciosMoviles.isEmpty()){
         return null;
      }else{
         for(ServicioMovilAgencia servicioMovilAgencia:serviciosMoviles){
            for(ServicioSDKAgencia servicio: serviciosAgencia){
               if(servicio.getId().equals(servicioMovilAgencia.getId().intValue())){
                  InfoServicio infoServicio = crearInfoServicio(servicio);
                  infoServiciosColasAgencias.add(infoServicio);
                  continue;
               }
            }
         }
      }
      return infoServiciosColasAgencias;
   }

private InfoServicio crearInfoServicio(ServicioSDKAgencia servicio) {
	return new InfoServicio(servicio.getId(), servicio.getInternalName(),
	          servicio.getExternalDescription());
}

   @TransactionAttribute(TransactionAttributeType.SUPPORTS)
   public Map<String,Map<Integer,InfoServicio>> obternerMapaServiciosMovilesAgencias(List<Agencia> agenciasMoviles,List<ServicioMovilAgencia> serviciosMoviles) {
         ConcurrentHashMap<String,Map<Integer,InfoServicio>> resultado = new ConcurrentHashMap<String,Map<Integer,InfoServicio>>();
         for(Agencia agencia:agenciasMoviles){
            LOGGER.log(FINE,"obternerMapaServiciosMovilesAgencias idAgencia: ........."+agencia.getCodigoAgenciaTurnos());
            List<InfoServicio> serviciosAgencia = obternerServiciosMovilesAgencia(agencia.getCodigoAgenciaTurnos(),serviciosMoviles);
            Map<Integer,InfoServicio> mapaServiciosAgencia = crearHashMap();
            for(InfoServicio servicio:serviciosAgencia){
              Integer idCola = encontrarCodigoColaPorDefectoServicioAgencia(agencia.getCodigoAgenciaTurnos(),servicio.getNombreServicio());
              servicio.setIdCola(idCola);
               LOGGER.log(FINE,"servicio: "+servicio.getNombreServicio() +"id :" +servicio.getIdServicio());
               mapaServiciosAgencia.put(servicio.getIdServicio(),servicio);
            }
            LOGGER.log(FINE,"servicios agencia :" + mapaServiciosAgencia);
            resultado.put("Servicios_Agencia_id_" + agencia.getCodigoAgenciaTurnos(), mapaServiciosAgencia);
         }

      LOGGER.log(FINE,"longitud resultado.." +resultado.size());
      return resultado;
   }

private Map<Integer, InfoServicio> crearHashMap() {
	return new HashMap<>();
}

   @TransactionAttribute(TransactionAttributeType.SUPPORTS)
   public Map<String,AgenciaTurnos> obternerMapaAgenciasMoviles(List<AgenciaTurnos> agenciasMoviles){
	   ConcurrentHashMap<String,AgenciaTurnos> resultado = new ConcurrentHashMap<String,AgenciaTurnos>();

      if(agenciasMoviles==null || agenciasMoviles.isEmpty()){
         return null;
      }else {
         for (AgenciaTurnos agencia : agenciasMoviles) {
            resultado.put("Agencia_Movil_id:" + agencia.getId(), agencia);
         }
      }
      return resultado;
   }
   
   private Integer encontrarCodigoColaPorDefectoServicioAgencia(Integer idAgencia,String nombreServicio){
      List<ColaAgencia> colasAgencia = realizarPeticionColasPorAgencia(idAgencia);

      for(ColaAgencia cola: colasAgencia){

         if(nombreServicio.equals(cola.getName())){

            return cola.getId();
         }
      }
      return null;
   }
   
   /**
    * Metodo que retorna una lista que contiene la hora inicial y la hora final de atencion de una agencia
    * @param agenciasMoviles
    * @param idAgencia
    * @return
    */
   @TransactionAttribute(TransactionAttributeType.SUPPORTS)
   public List<String> obtenerHoraInicioFinAtencionAgencia(List<Agencia> agenciasMoviles, Integer idAgencia){
	   
	   List<String> listaHorasAgencia = new ArrayList<String>();
	   
	   for(Agencia agencia:agenciasMoviles){
		   if(idAgencia.equals(agencia.getCodigoAgenciaTurnos())){
			   listaHorasAgencia.add(agencia.getHoraInicio());
			   listaHorasAgencia.add(agencia.getHoraFin());
			   break;
		   }
	   }
	      
	   return listaHorasAgencia;
   }

}
