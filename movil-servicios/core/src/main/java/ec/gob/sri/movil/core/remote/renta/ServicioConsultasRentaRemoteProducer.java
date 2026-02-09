package ec.gob.sri.movil.core.remote.renta;

import ec.gob.sri.movil.core.EjbRemoto;
import ec.gob.sri.movil.core.remote.ServicioEjbClientFactory;
import ec.gov.sri.renta.servicio.ServicioConsultasRentaRemote;

import javax.enterprise.inject.New;
import javax.enterprise.inject.Produces;
import javax.inject.Inject;
import javax.naming.*;


public class ServicioConsultasRentaRemoteProducer {
   private static final String APP = "";
   private static final String MODULO = "consultas-renta-servicio";
   private static final String DISTINTIVO = "";
   private static final String BEAN = "ServicioConsultasRentaRemoteImpl";
   private static final String INTERFAZ = "ec.gov.sri.renta.servicio.ServicioConsultasRentaRemote";
   private static final String LOOKUP = "ejb:" + APP + "/" + MODULO + "/" + DISTINTIVO + "/" + BEAN + "!" + INTERFAZ;

    @Inject
    @New
    ServicioEjbClientFactory<ServicioConsultasRentaRemote> servicioEjbClientFactory;


    @Produces
    @EjbRemoto
    public ServicioConsultasRentaRemote servicioConsultas() throws NamingException {
        return servicioEjbClientFactory.instanciarEjb(LOOKUP);
    }
}
