package ec.gob.sri.movil.core.cache;

import ec.gob.sri.movil.persistencia.dao.UsuarioStore;
import ec.gob.sri.movil.persistencia.entidad.ParametroMovil;
import org.infinispan.commons.api.BasicCache;

import javax.annotation.PostConstruct;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;
import java.util.List;
import java.util.concurrent.TimeUnit;
import static java.util.logging.Level.FINE;
import java.util.logging.Logger;

/**
 * Created by vovm010815 on 19/01/2016.
 */

@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class UsuariosRolesCacheManager {

    private static final Logger LOGGER = Logger.getLogger(UsuariosRolesCacheManager.class.getName());

    @Inject
    private CacheContainerProvider provider;

    @Inject
    private UsuarioStore usuarioStore;

    @Inject
    private ParametrosCacheManager parametrosCacheManager;

    private BasicCache<Long, List<String>> cacheRolesUsuarios;

    @PostConstruct
    public void inicializar(){

        cacheRolesUsuarios = provider.movilCacheManager().getCache("cacheRolesUsuarios");

    }

    public List<String> obtenerRolesUsuario(Long codigoUsuario){

        LOGGER.log(FINE,"obtenerRolesUsuario");

        Object rolesObject = cacheRolesUsuarios.get(codigoUsuario);
        List<String> rolesUsuario;
        ParametroMovil objTimeout = parametrosCacheManager.obtenerParametroMovil("timeoutToken");
        Long timeout = new Long(objTimeout.getValorParametro());

        if(rolesObject==null){
            LOGGER.log(FINE,"Consulta RolesUsuarios");
            rolesUsuario = usuarioStore.buscarRolesUsuario(codigoUsuario);
            cacheRolesUsuarios.put(codigoUsuario,rolesUsuario,timeout, TimeUnit.MILLISECONDS);
        }else{
            LOGGER.log(FINE,"Cache RolesUsuarios");
            rolesUsuario = (List<String>)rolesObject;
        }
        return rolesUsuario;
    }


    public void guardarRolesUsuario(Long codigoUsuario, List<String> rolesUsuario){

        LOGGER.log(FINE,"guardarRolesUsuario");

        ParametroMovil objTimeout = parametrosCacheManager.obtenerParametroMovil("timeoutToken");
        Long timeout = new Long(objTimeout.getValorParametro());
        cacheRolesUsuarios.put(codigoUsuario,rolesUsuario,timeout, TimeUnit.MILLISECONDS);
    }

}
