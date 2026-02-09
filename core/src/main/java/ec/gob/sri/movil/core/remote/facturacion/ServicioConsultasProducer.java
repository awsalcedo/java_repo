package ec.gob.sri.movil.core.remote.facturacion;

import ec.gob.sri.movil.core.ServicioRmi;
import ec.gob.sri.movil.core.remote.ServicioRmiFactory;
import ec.gov.sri.facturacion.comun.servicio.ServicioConsultas;

import javax.enterprise.context.ApplicationScoped;
import javax.enterprise.inject.Produces;
import javax.inject.Inject;

import static ec.gob.sri.movil.core.common.Sistema.FACTURACION;

@ApplicationScoped
public class ServicioConsultasProducer {

    @Inject
    private ServicioRmiFactory<ServicioConsultas> servicioRmiFactory;

    @Produces
    @ServicioRmi
    public ServicioConsultas crearServicio() {
        return servicioRmiFactory.crear(ServicioConsultas.class, FACTURACION);
    }
}
