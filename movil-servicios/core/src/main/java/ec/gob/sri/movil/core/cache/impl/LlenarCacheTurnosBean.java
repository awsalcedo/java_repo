package ec.gob.sri.movil.core.cache.impl;

import ec.gob.sri.movil.api.agencia.Agencia;
import ec.gob.sri.movil.api.turnos.AgenciaTurnos;
import ec.gob.sri.movil.api.turnos.CoutaCacheAgencia;
import ec.gob.sri.movil.api.turnos.InfoServicio;
import ec.gob.sri.movil.api.turnos.ServicioMovilAgencia;
import ec.gob.sri.movil.core.cache.CacheContainerProvider;
import ec.gob.sri.movil.core.cache.LLenarCacheTurnosService;
import ec.gob.sri.movil.core.service.AgenciaMovilBean;
import ec.gob.sri.movil.core.service.EstadoMovilBean;
import ec.gob.sri.movil.core.service.TurnosIntegracionBean;
import ec.gob.sri.movil.persistencia.dao.ParametroMovilStore;
import ec.gob.sri.movil.persistencia.entidad.ParametroMovil;
import org.infinispan.commons.api.BasicCache;

import javax.annotation.PostConstruct;
import javax.ejb.*;
import javax.inject.Inject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

import static java.util.logging.Level.*;


/**
 * Created by Victor Valencia on 19/10/2015.
 */
@Startup
@Singleton
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class LlenarCacheTurnosBean extends LlenarCacheEspecificoBase implements LLenarCacheTurnosService {

    private static final Logger LOG = Logger.getLogger(LlenarCacheTurnosBean.class.getName());


    @Inject
    private TurnosIntegracionBean turnosIntegracionBean;

    @Inject
    private AgenciaMovilBean agenciaMovilBean;

    @Inject
    private EstadoMovilBean estadoMovilBean;

    @Inject
    private ParametroMovilStore parametroMovilStore;



    @PostConstruct
    @AccessTimeout(value = 60, unit = TimeUnit.MINUTES)
    public void init(){
        proveedor = getContextualInstance(beanManager,CacheContainerProvider.class);
        llenarCacheParametros();
        llenarCacheAgenciasServiciosSupervision();
        llenarCacheCoutas();
    }

   @AccessTimeout(value = 10, unit = TimeUnit.MINUTES)
   @Schedule(hour = "4", dayOfWeek ="1-6", persistent = false)
   public void llenarCacheAgenciasServiciosSupervision() {
       boolean reintentar = true;
       int numeroIntentos = 50;
       while(reintentar && numeroIntentos>0) {
           LOG.log(INFO, "Quedan " +numeroIntentos  +"================================");
           try {
               llenarCacheAgenciasServicios();
               reintentar = false;
           } catch (Throwable e) {
               LOG.log(INFO, "Cause: " + e.getCause());
               LOG.log(SEVERE, "Message: " + e.getMessage());
               LOG.log(INFO, "Class: " + e.getClass());
               LOG.log(INFO, "StackTrace: " + e.getStackTrace());
               reintentar = true;
           }
           numeroIntentos--;
       }
    }

    public boolean llenarCacheAgenciasServicios(){

        LOG.log(FINE, "Llenando Cache AgenciasServicios================================");
        List<AgenciaTurnos> listaAgenciasTurnos = turnosIntegracionBean.realizarPeticionAgenciasTurnos();
        List<Agencia> listaAgenciasUnificadas = turnosIntegracionBean.unificarInformacionAgencias(agenciaMovilBean.obtenerTodasAgencias(),listaAgenciasTurnos);
        List<ServicioMovilAgencia> serviciosMoviles = turnosIntegracionBean.realizarPeticionServiciosMobiles();
        Map<String,AgenciaTurnos> mapaAgenciasTurnos = turnosIntegracionBean.obternerMapaAgenciasMoviles(listaAgenciasTurnos);

        Map<String,Map<Integer,InfoServicio>> mapaServiciosMovilesAgencias = turnosIntegracionBean
                .obternerMapaServiciosMovilesAgencias(filtrarSoloAgenciasMoviles(listaAgenciasUnificadas), serviciosMoviles);

        BasicCache<String, Object> cacheAgenciasServicios = proveedor.movilCacheManager().getCache("cacheAgenciasServicios");


        boolean datosLlenos =listaAgenciasUnificadas!=null && !listaAgenciasUnificadas.isEmpty() &&
                             mapaServiciosMovilesAgencias != null && !mapaServiciosMovilesAgencias.isEmpty() &&
                             mapaAgenciasTurnos != null && !mapaAgenciasTurnos.isEmpty();

        if(datosLlenos){
            if (!cacheAgenciasServicios.isEmpty()) {
                cacheAgenciasServicios.clear();
            }
            cacheAgenciasServicios.putIfAbsent("listaAgenciasUnificadas", listaAgenciasUnificadas);
            for (Map.Entry<String, Map<Integer, InfoServicio>> entry : mapaServiciosMovilesAgencias.entrySet()) {
                LOG.log(FINE, "Ingresando mapaServiciosMovilesAgencias:............");
                LOG.log(FINE, "Ingresando clave :" + entry.getKey());
                LOG.log(FINE, "Ingresando valor :" + entry.getValue());
                cacheAgenciasServicios.putIfAbsent(entry.getKey(), entry.getValue());
            }

            for (Map.Entry<String, AgenciaTurnos> entry : mapaAgenciasTurnos.entrySet()) {
                LOG.log(FINE, "Ingresando mapaAgenciasTurnos:............");
                LOG.log(FINE, "Ingresando clave :" + entry.getKey());

                LOG.log(FINE, "Ingresando couta :" + entry.getValue());
                cacheAgenciasServicios.putIfAbsent(entry.getKey(), entry.getValue());
            }
            estadoMovilBean.actualizarFechaEstadoSistemaMovil();
            LOG.log(FINE, "Llenado de Cache AgenciasServicios Completo================================");
        }
        return true;
    }


    @Schedule(hour = "3", dayOfWeek ="1-6", persistent = false)
    public boolean llenarCacheCoutas(){

        LOG.log(FINE, "Llenando Cache Coutas================================");
        List<Agencia> listaAgencias = agenciaMovilBean.obtenerTodasAgencias();
        Map<String,CoutaCacheAgencia> mapaCoutaPorHoraAgencias = agenciaMovilBean.obtenerCoutaPorHoraAgencias(listaAgencias);

        BasicCache<String, Object> cacheTurnos = proveedor.movilCacheManager().getCache("cacheCoutas");

        if( mapaCoutaPorHoraAgencias == null || mapaCoutaPorHoraAgencias.isEmpty()){
            LOG.log(FINE, "Sin informacion nueva para Cache Coutas================================");
        }else {
            if (!cacheTurnos.isEmpty()) {
                cacheTurnos.clear();
            }

            for (Map.Entry<String, CoutaCacheAgencia> entry : mapaCoutaPorHoraAgencias.entrySet()) {
                LOG.log(FINE, "Ingresando mapaCoutaPorHoraAgencias:............");
                LOG.log(FINE, "Ingresando clave :" + entry.getKey());

                if (entry.getValue() != null) {
                    LOG.log(FINE, "Ingresando couta :" + ((CoutaCacheAgencia) entry.getValue()).getCouta());
                }
                cacheTurnos.put(entry.getKey(), entry.getValue());
            }
        }
        LOG.log(FINE, "Llenado de Cache Coutas Completo================================");
        return true;

    }

    @Schedule(hour = "2", dayOfWeek ="1-6", persistent = false)
    public boolean llenarCacheParametros(){
        LOG.log(FINE, "Entrando a llenarCacheParametros======================");
        List<ParametroMovil> listaParametros = parametroMovilStore.todos();
        BasicCache<String, Object> cacheParametros = proveedor.movilCacheManager().getCache("cacheParametros");

        if( listaParametros == null ||
                listaParametros.isEmpty()){
            return false;
        }else{
            if(!cacheParametros.isEmpty()) {
                cacheParametros.clear();
            }

            for(ParametroMovil parametro:listaParametros){
                LOG.log(FINE, "Parametro nombre ======================" + parametro.getNombreParametro());
                cacheParametros.put(parametro.getNombreParametro(), parametro.getValorParametro());
            }

            return true;
        }
    }

    List<Agencia> filtrarSoloAgenciasMoviles(List<Agencia> listaAgenciasUnificadas){
        List<Agencia> agenciasMoviles = new ArrayList<>();
        for(Agencia agencia:listaAgenciasUnificadas){
            if(agencia.isTurnosHabilitados()){
                agenciasMoviles.add(agencia);
            }
        }
        return  agenciasMoviles;
    }

    @Override
    public boolean llenar() {
        return false;
    }
}
