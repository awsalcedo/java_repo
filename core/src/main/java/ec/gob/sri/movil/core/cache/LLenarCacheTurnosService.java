package ec.gob.sri.movil.core.cache;

/**
 * Created by vovm010815 on 20/11/2015.
 */
public interface LLenarCacheTurnosService extends LlenarCacheEspecifico {

    boolean llenarCacheAgenciasServicios();

    boolean llenarCacheCoutas();

    boolean llenarCacheParametros();


}
