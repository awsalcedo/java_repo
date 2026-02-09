package ec.gob.sri.movil.core.remote.tramites;

import ec.gob.sri.movil.core.EjbRemoto;
import ec.gob.sri.movil.core.remote.ServicioEjbClientFactory;
import ec.gob.sri.tramites.api.consulta.TramitePublicoRemoto;

import javax.enterprise.inject.New;
import javax.enterprise.inject.Produces;
import javax.inject.Inject;
import javax.naming.NamingException;

public class TramitePublicoRemotoProducer {

    private static final String APP = "seguimiento-tramites-internet";
    private static final String MODULO = "seguimiento-tramites-impl";
    private static final String DISTINTIVO = "";
    private static final String BEAN = "TramitePublicoBean";
    private static final String INTERFAZ = "ec.gob.sri.tramites.api.consulta.TramitePublicoRemoto";
    private static final String LOOKUP = "ejb:" + APP + "/" + MODULO + "/" + DISTINTIVO + "/" + BEAN + "!" + INTERFAZ;

    @Inject
    @New
    ServicioEjbClientFactory<TramitePublicoRemoto> servicioEjbClientFactory;

    @Produces
    @EjbRemoto
    TramitePublicoRemoto tramitePublicoRemoto() throws NamingException {
        return servicioEjbClientFactory.instanciarEjb(LOOKUP);
    }
}
