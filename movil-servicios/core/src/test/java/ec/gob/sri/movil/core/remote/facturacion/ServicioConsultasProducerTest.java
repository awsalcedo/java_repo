package ec.gob.sri.movil.core.remote.facturacion;

import ec.gob.sri.movil.core.remote.ServicioRmiFactory;
import ec.gov.sri.facturacion.comun.servicio.ServicioConsultas;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import static ec.gob.sri.movil.core.common.Sistema.FACTURACION;
import static org.hamcrest.CoreMatchers.is;
import static org.junit.Assert.assertThat;
import static org.mockito.Mockito.*;
import static org.mockito.MockitoAnnotations.initMocks;

public class ServicioConsultasProducerTest {

    @InjectMocks
    private ServicioConsultasProducer servicioConsultasProducer;
    @Mock
    private ServicioRmiFactory<ServicioConsultas> servicioRmiFactory;
    @Mock
    private ServicioConsultas servicioConsultas;

    @Before
    public void init() {
        initMocks(this);
        when(servicioRmiFactory.crear(ServicioConsultas.class, FACTURACION)).thenReturn(servicioConsultas);
    }

    @Test
    public void debeRetornarObjetoTipoServicioConsultas() {
        final ServicioConsultas servicioConsultasRetornado = servicioConsultasProducer.crearServicio();
        assertThat(servicioConsultasRetornado, is(servicioConsultas));
    }
}