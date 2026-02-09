package ec.gob.sri.movil.core.remote.facturacion;

import ec.gob.sri.movil.core.remote.ServicioRmiFactory;
import ec.gov.sri.facturacion.comun.servicio.ServicioContribuyente;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import static ec.gob.sri.movil.core.common.Sistema.FACTURACION;
import static org.hamcrest.CoreMatchers.is;
import static org.junit.Assert.assertThat;
import static org.mockito.Mockito.when;
import static org.mockito.MockitoAnnotations.initMocks;

public class ServicioContribuyenteProducerTest {

    @InjectMocks
    private ServicioContribuyenteProducer servicioContribuyenteProducer;
    @Mock
    private ServicioRmiFactory<ServicioContribuyente> servicioRmiFactory;
    @Mock
    private ServicioContribuyente servicioContribuyente;

    @Before
    public void init() {
        initMocks(this);
        when(servicioRmiFactory.crear(ServicioContribuyente.class, FACTURACION)).thenReturn(servicioContribuyente);
    }

    @Test
    public void debeRetornarObjetoTipoServicioContribuyente() {
        final ServicioContribuyente servicioContribuyenteRetornado = servicioContribuyenteProducer.crearServicio();
        assertThat(servicioContribuyenteRetornado, is(servicioContribuyente));
    }
}