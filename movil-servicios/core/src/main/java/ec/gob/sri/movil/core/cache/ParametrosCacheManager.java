package ec.gob.sri.movil.core.cache;

import ec.gob.sri.movil.persistencia.dao.ParametroMovilStore;
import ec.gob.sri.movil.persistencia.entidad.ParametroMovil;
import ec.gov.sri.parametroambiente.model.ParametroAmbiente;
import ec.gov.sri.parametroambiente.service.ParametroAmbienteService;
import org.infinispan.commons.api.BasicCache;

import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;

/**
 * Created by vovm010815 on 07/12/2015.
 */

@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class ParametrosCacheManager {
    private static final String CODIGO_APLICACION_MOVIL = "MOV";
    private static final String CODIGO_APLICACION_PIT = "PIT";

    @Inject
    private CacheContainerProvider provider;
    private BasicCache<String, Object> cacheParametros;

    @EJB(lookup = "java:global/genParametroAmbiente/ParametroAmbienteServiceBean")
    private ParametroAmbienteService parametroAmbienteService;

    @Inject
    private ParametroMovilStore parametroMovilStore;


    @PostConstruct
    public void inicializar() {
        cacheParametros = provider.movilCacheManager().getCache("cacheAgenciasServicios");

    }

    public ParametroAmbiente obtenerParametroAmbiente(String nombreParametro){

        Object parametroObject = cacheParametros.get(nombreParametro);

        if(parametroObject==null){
            return parametroAmbienteService.obtenerParametroAmbientePorNombre(CODIGO_APLICACION_MOVIL, nombreParametro);
        }else{
            return (ParametroAmbiente) parametroObject;
        }
    }

    public ParametroMovil obtenerParametroMovil(String nombreParametro){
        Object parametroObject = cacheParametros.get(nombreParametro);

        if(parametroObject==null){
            return parametroMovilStore.obtenerPorNombre(nombreParametro);
        }else{
            return (ParametroMovil) parametroObject;
        }
    }
    
    public ParametroAmbiente obtenerParametroAmbienteAdm(String nombreParametro){

        Object parametroObject = cacheParametros.get(nombreParametro);

        if(parametroObject==null){
            return parametroAmbienteService.obtenerParametroAmbientePorNombre(CODIGO_APLICACION_PIT, nombreParametro);
        }else{
            return (ParametroAmbiente) parametroObject;
        }
    }



}
