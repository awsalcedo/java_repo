package ec.gob.sri.movil.persistencia.dao;

import ec.gob.sri.movil.persistencia.entidad.IPList;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import static java.util.logging.Level.INFO;
import java.util.logging.Logger;

/**
 * Created by vovm010815 on 18/01/2016.
 */
public class IPListStore {

    @PersistenceContext(unitName = "AdminWebPU")
    protected EntityManager gestorEntidadesAdmWeb;

    private static final Logger LOGGER = Logger.getLogger(IPListStore.class.getName());


    public IPList buscarEstadoNumeroIntentosUsuario(Long codigoUsuario,String ultimoIp){
        TypedQuery<IPList> query = gestorEntidadesAdmWeb.createNamedQuery("consultaEstadoNumeroIntentosUsuario", IPList.class);
        query.setParameter("codigoUsuario", codigoUsuario);
        query.setParameter("ultimoIp", ultimoIp);
        IPList iplist =null;
        try {
            iplist = query.getSingleResult();
        }catch(NoResultException e){
            LOGGER.log(INFO,"No hay registro para el usuario: "+codigoUsuario+ " desde la ip:"+ultimoIp);
        }
        return iplist;
    }
}
