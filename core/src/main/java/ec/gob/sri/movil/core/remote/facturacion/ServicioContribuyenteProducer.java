package ec.gob.sri.movil.core.remote.facturacion;

import ec.gob.sri.movil.core.ServicioRmi;
import ec.gob.sri.movil.core.remote.ServicioRmiFactory;
import ec.gov.sri.facturacion.comun.servicio.ServicioContribuyente;

import javax.enterprise.context.ApplicationScoped;
import javax.enterprise.inject.Produces;
import javax.inject.Inject;

import static ec.gob.sri.movil.core.common.Sistema.FACTURACION;

@ApplicationScoped
public class ServicioContribuyenteProducer {

    @Inject
    private ServicioRmiFactory<ServicioContribuyente> servicioRmiFactory;

    @Produces
    @ServicioRmi
    public ServicioContribuyente crearServicio() {
        return servicioRmiFactory.crear(ServicioContribuyente.class, FACTURACION);
    }
}
