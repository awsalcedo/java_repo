package ec.gob.sri.movil.core.remote.matriculacion;

import ec.gob.sri.movil.core.ServicioRmi;
import ec.gob.sri.movil.core.common.Sistema;
import ec.gob.sri.movil.core.remote.ServicioRmiFactory;
import ec.gov.sri.vehiculos.web.servicio.ServicioConsultaValoresPagar;

import javax.enterprise.context.ApplicationScoped;
import javax.enterprise.inject.Produces;
import javax.inject.Inject;

@ApplicationScoped
public class ServicioConsultaValoresPagarProducer {

    @Inject
    private ServicioRmiFactory<ServicioConsultaValoresPagar> servicioRmiFactory;

    @Produces
    @ServicioRmi
    public ServicioConsultaValoresPagar servicioConsultas() {
        return servicioRmiFactory.crear(ServicioConsultaValoresPagar.class, Sistema.MATRICULACION);
    }
}
