package ec.gob.sri.movil.core.remote.facturacion;

import ec.gob.sri.movil.core.ServicioRmi;
import ec.gob.sri.movil.core.common.Sistema;
import ec.gob.sri.movil.core.remote.ServicioRmiFactory;
import ec.gov.sri.facturacion.comun.servicio.ServicioConsultaValidezDocumentos;

import javax.enterprise.context.ApplicationScoped;
import javax.enterprise.inject.Produces;
import javax.inject.Inject;

@ApplicationScoped
public class ServicioConsultaValidezDocumentosProducer {

    @Inject
    private ServicioRmiFactory<ServicioConsultaValidezDocumentos> servicioRmiFactory;

    @Produces
    @ServicioRmi
    public ServicioConsultaValidezDocumentos servicioConsultas() {
        return servicioRmiFactory.crear(ServicioConsultaValidezDocumentos.class, Sistema.FACTURACION);
    }
}
