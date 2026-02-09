package ec.gob.sri.movil.core.service;

import static org.junit.Assert.assertNull;
import static org.mockito.Matchers.any;
import static org.mockito.Matchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import ec.gov.sri.facturacion.comun.model.Autorizacion;
import ec.gov.sri.facturacion.comun.model.Contribuyente;
import ec.gov.sri.facturacion.comun.servicio.ServicioConsultaValidezDocumentos;
import ec.gov.sri.facturacion.comun.servicio.ServicioContribuyente;
import ec.gov.sri.facturacion.establecimientosgraficos.model.Imprenta;
import ec.gov.sri.facturacion.exception.ServicioException;
import ec.gov.sri.facturacion.preimpresion.temporal.model.TemporalesPreimpreso;
import ec.gov.sri.ruc.modelo.dto.HistoricoContribuyenteDTO;
import ec.gov.sri.ruc.modelo.dto.HistoricoEstablecimientoDTO;

public class DocumentoAutorizadoBeanTest {

    @InjectMocks
    private DocumentoAutorizadoBean documentoAutorizadoBean;
    @Mock
    private ServicioConsultaValidezDocumentos servicioConsultaValidezDocumentos;
    @Mock
    private ServicioContribuyente servicioContribuyente;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void deberiaEjecutarExitosamente() throws ServicioException {
        assertNull(documentoAutorizadoBean.obtenerDocumentoAutorizado(null, null, null, null, null));
        assertNull(documentoAutorizadoBean.obtenerDocumentoAutorizado("1234567890", null, null, new Date(), null));
        Autorizacion autorizacion = mock(Autorizacion.class);
        when(servicioConsultaValidezDocumentos.consultaValidezDocumentos(anyString(), anyString(), anyString(), any(Date.class),
                anyString(), anyString(), anyString())).thenReturn(autorizacion);
        when(autorizacion.obtenerHistoricoContribuyenteDTO()).thenReturn(mock(HistoricoContribuyenteDTO.class));
        when(autorizacion.getHistoricoEstablecimientoDTO()).thenReturn(mock(HistoricoEstablecimientoDTO.class));
        List<TemporalesPreimpreso> temporalesPreimpresos = new ArrayList<TemporalesPreimpreso>();
        temporalesPreimpresos.add(mock(TemporalesPreimpreso.class));
        when(autorizacion.getTemporalesPreimpresos()).thenReturn(temporalesPreimpresos);
        Contribuyente contribuyente = mock(Contribuyente.class);
        when(servicioContribuyente.obtenerDatosContribuyente(anyString())).thenReturn(contribuyente);

        when(autorizacion.getTextoValidezDocumento()).thenReturn("El documento no es vÃ¡lido para su emisiÃ³n.");
        when(contribuyente.getNumeroResolucion()).thenReturn("");
        when(contribuyente.getObligadoLlevarContabilidad()).thenReturn("Si");
        when(contribuyente.getNumeroResolucion()).thenReturn("123");
        when(contribuyente.getImprenta()).thenReturn(mock(Imprenta.class));
    }

}
