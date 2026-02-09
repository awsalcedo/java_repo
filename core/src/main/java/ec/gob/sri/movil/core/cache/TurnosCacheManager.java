package ec.gob.sri.movil.core.cache;

import ec.gob.sri.movil.api.agencia.Agencia;
import ec.gob.sri.movil.api.turnos.AgenciaTurnos;
import ec.gob.sri.movil.api.turnos.CoutaCacheAgencia;
import ec.gob.sri.movil.api.turnos.InfoServicio;
import ec.gob.sri.movil.core.service.AgenciaMovilBean;
import org.infinispan.commons.api.BasicCache;

import javax.annotation.PostConstruct;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import static java.util.logging.Level.FINE;

import java.util.Map;
import java.util.logging.Logger;

/**
 * Created by Victor Valencia on 23/10/2015.
 */

@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class TurnosCacheManager {

    private static final Logger LOGGER = Logger.getLogger(TurnosCacheManager.class.getName());

    @Inject
    private AgenciaMovilBean agenciaMovilBean;

    @Inject
    private CacheContainerProvider provider;

    private BasicCache<String, Object> cacheCoutas;

    private BasicCache<String, Object> cacheAgenciasServicios;


   @PostConstruct
    public void inicializar(){

        cacheAgenciasServicios = provider.movilCacheManager().getCache("cacheAgenciasServicios");
        cacheCoutas = provider.movilCacheManager().getCache("cacheCoutas");

    }

    public List<Agencia> obtenerListaAgenciasUnificadas(){
        LOGGER.log(FINE,"obtenerListaAgenciasUnificadas");
        List<Agencia> listaAgencias = (List<Agencia>)cacheAgenciasServicios.get("listaAgenciasUnificadas");
        
        if(listaAgencias==null){
            listaAgencias = agenciaMovilBean.obtenerTodasAgencias();
        }
        return listaAgencias;
    }

    public AgenciaTurnos obtenerAgenciaTurnos(Integer idAgencia){
       return (AgenciaTurnos) cacheAgenciasServicios.get("Agencia_Movil_id:"+idAgencia);
    }

    public List<InfoServicio> obtenerServiciosAgencia(Integer idAgencia){

        LOGGER.log(FINE," obtenerServiciosAgencia Servicios_Agencia_id_" + idAgencia);

        Map<Integer,InfoServicio> mapaServiciosAgencia= (Map<Integer,InfoServicio>)cacheAgenciasServicios.get("Servicios_Agencia_id_"+ idAgencia);
        if(mapaServiciosAgencia==null || mapaServiciosAgencia.isEmpty()){
            LOGGER.log(FINE," obtenerServiciosAgencia mapa vacio ");
            return null;
        }else{
            List<InfoServicio> listaServicios=new ArrayList<>(mapaServiciosAgencia.values());
            Collections.sort(sacarServicioPrueba(listaServicios));
            return listaServicios;
        }

    }

    public  List<InfoServicio> sacarServicioPrueba(List<InfoServicio> listaServicios) {

        InfoServicio objetoSacar = null;

        for (InfoServicio servicio : listaServicios) {
            if ("Prueba App".equals(servicio.getNombreServicio())) {
                objetoSacar = servicio;
            }
        }
        if(objetoSacar!=null){
            listaServicios.remove(objetoSacar);
        }
        return listaServicios;
    }

    public Integer obtenerIdColaServicioAgencia(Integer idAgencia,Integer idServicio){

        Map<Integer,InfoServicio> mapaServiciosAgencia= (Map<Integer,InfoServicio>)cacheAgenciasServicios.get("Servicios_Agencia_id_"+ idAgencia);
        if(mapaServiciosAgencia.isEmpty()){
            LOGGER.log(FINE," obtenerServiciosAgencia mapa vacio ");
            return null;
        }else{
            LOGGER.log(FINE," obtenerServiciosAgencia objeto infoservicio: ");
            InfoServicio servicio = mapaServiciosAgencia.get(idServicio);

            if(servicio==null){
                return null;
            }else{
                return  servicio.getIdCola();
            }
        }
    }

    public String obtenerNombreServicioAgencia(Integer idAgencia, Integer idServicio){

        Map<Integer,InfoServicio> mapaServiciosAgencia= (Map<Integer,InfoServicio>)cacheAgenciasServicios.get("Servicios_Agencia_id_"+ idAgencia);
        if(mapaServiciosAgencia.isEmpty()){
            LOGGER.log(FINE," obtenerServiciosAgencia mapa vacio ");
            return null;
        }else{
            LOGGER.log(FINE," obtenerServiciosAgencia objeto infoservicio: ");
            InfoServicio servicio = mapaServiciosAgencia.get(idServicio);

            if(servicio==null){
                return null;
            }else{
                return  servicio.getNombreServicio();
            }
        }
    }

    public CoutaCacheAgencia obtenerCuotaAgenciaHora(Integer idAgencia, Integer hora){
        final CoutaCacheAgencia couta = (CoutaCacheAgencia)cacheCoutas.get(idAgencia + " - " + hora);
        LOGGER.log(FINE,"obtenerCuotaAgenciaHora_idAgencia: " +idAgencia + "_hora: " + hora);
        return couta;
    }

    public Integer obtenerParaServicioCuotaAgenciaHora(Integer idAgencia, Integer hora){
        CoutaCacheAgencia couta = obtenerCuotaAgenciaHora(idAgencia,hora);
        Integer resultado = null;
        if(couta==null){
            resultado = 0;
        }else {
            resultado = couta.getCouta();
            LOGGER.log(FINE, "obtenerParaServicioCuotaAgenciaHora_idAgencia: " + idAgencia + "hora: " + hora);
            LOGGER.log(FINE, "couta: " + resultado);
            if (resultado > 0) {
                modificarCuotaAgenciaHora(couta, -1);
            }
        }
        return resultado;
    }

    public void modificarCuotaAgenciaHora(CoutaCacheAgencia couta, int delta){

       LOGGER.log(FINE,"modificarCuotaAgenciaHora_idAgencia: " + couta.getIdAgenciaTurnos() + "hora: " + couta.getHora24());
       couta.setCouta(couta.getCouta() + delta);
       LOGGER.log(FINE,"Nueva couta: " +couta.getCouta());

    }

    public void restablecerCuotaAgenciaHora(Integer idAgencia, Integer hora){
        CoutaCacheAgencia couta = obtenerCuotaAgenciaHora(idAgencia,hora);
        LOGGER.log(FINE,"idAgencia: " + couta.getIdAgenciaTurnos() + "_hora: " + couta.getHora24());
        modificarCuotaAgenciaHora(couta, 1);
    }

}
