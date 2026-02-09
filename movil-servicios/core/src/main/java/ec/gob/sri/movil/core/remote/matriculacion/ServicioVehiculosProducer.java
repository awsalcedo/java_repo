package ec.gob.sri.movil.core.remote.matriculacion;

import ec.gob.sri.movil.core.ServicioRmi;
import ec.gob.sri.movil.core.common.Sistema;
import ec.gob.sri.movil.core.remote.ServicioRmiFactory;
import ec.gov.sri.vehiculos.web.servicio.ServicioVehiculos;

import javax.enterprise.context.ApplicationScoped;
import javax.enterprise.inject.Produces;
import javax.inject.Inject;

@ApplicationScoped
public class ServicioVehiculosProducer {

    @Inject
    private ServicioRmiFactory<ServicioVehiculos> servicioRmiFactory;

    @Produces
    @ServicioRmi
    public ServicioVehiculos servicioVehiculos() {
        return servicioRmiFactory.crear(ServicioVehiculos.class, Sistema.MATRICULACION);
    }
}
