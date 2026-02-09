package ec.gob.sri.movil.core.remote.facturacion;

import ec.gob.sri.movil.core.ServicioRmi;
import ec.gob.sri.movil.core.common.Sistema;
import ec.gob.sri.movil.core.remote.ServicioRmiFactory;
import ec.gov.sri.facturacion.comun.servicio.ServicioAutorizacionesSuspendidas;

import javax.enterprise.context.ApplicationScoped;
import javax.enterprise.inject.Produces;
import javax.inject.Inject;

@ApplicationScoped
public class ServicioAutorizacionesSuspendidasProducer {

    @Inject
    private ServicioRmiFactory<ServicioAutorizacionesSuspendidas> servicioRmiFactory;

    @Produces
    @ServicioRmi
    public ServicioAutorizacionesSuspendidas servicioConsultas() {
        return servicioRmiFactory.crear(ServicioAutorizacionesSuspendidas.class, Sistema.FACTURACION);
    }
}
