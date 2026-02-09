package ec.gob.sri.movil.ws.rest;

import ec.gob.sri.movil.api.comun.Tributario;
import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.api.renta.InfoDeuda;
import ec.gob.sri.movil.core.service.DeudasFirmesBean;
import ec.gob.sri.movil.ws.util.RespuestaErrorFactory;
import org.jboss.resteasy.core.Dispatcher;
import org.jboss.resteasy.mock.MockDispatcherFactory;
import org.jboss.resteasy.mock.MockHttpRequest;
import org.jboss.resteasy.mock.MockHttpResponse;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import javax.ws.rs.core.Response;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;

import static javax.ws.rs.core.Response.Status.NOT_ACCEPTABLE;
import static javax.ws.rs.core.Response.Status.NOT_FOUND;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.Matchers.anyString;
import static org.mockito.Matchers.eq;
import static org.mockito.Mockito.when;

public class DeudaFirmeServiceTest {

    @InjectMocks
    private DeudaFirmeService deudaFirmeService;
    @Mock
    private RespuestaErrorFactory respuestaErrorFactory;
    @Mock
    private DeudasFirmesBean deudasFirmesBean;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
        final DetalleError error = new DetalleError("", "");
        final Response respuestaNoEncontrado = Response.status(NOT_FOUND).entity(error).build();
        final Response respuestaNoAceptado = Response.status(NOT_ACCEPTABLE).entity(error).build();
        when(respuestaErrorFactory.noEncontradoConCodigo(anyString(), anyString())).thenReturn(respuestaNoEncontrado);
        when(respuestaErrorFactory.conCodigo(anyString(), eq(NOT_FOUND), anyString())).thenReturn(respuestaNoEncontrado);
        when(respuestaErrorFactory.conCodigo(anyString(), eq(NOT_ACCEPTABLE))).thenReturn(respuestaNoAceptado);
    }

    @Test
    public void deberiaLlamarImpuestosRentaWS() throws URISyntaxException {
        InfoDeuda infoDeuda = new InfoDeuda();
        Dispatcher dispatcher = MockDispatcherFactory.createDispatcher();
        dispatcher.getRegistry().addSingletonResource(deudaFirmeService);
        //Servicio Obtencion de Contribuyentes
        //Caso de estado retorno de null
        when(deudasFirmesBean.obtenerDeudasFirmesPorIdentificacion(anyString(), anyString())).thenReturn(null);
        MockHttpRequest request = MockHttpRequest.get("v1.0/deudas/porIdentificacion/17140185952100?tipoPersona=J");
        MockHttpResponse response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.NOT_FOUND.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
        //Caso de estado objeto juridico
        when(deudasFirmesBean.obtenerDeudasFirmesPorIdentificacion(anyString(), anyString())).thenReturn(infoDeuda);
        request = MockHttpRequest.get("v1.0/deudas/porIdentificacion/17140185952100?tipoPersona=J");
        response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
        //Caso de estado objeto natural
        request = MockHttpRequest.get("v1.0/deudas/porIdentificacion/17140185952100?tipoPersona=N");
        response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
        //Servicio Obtencion de Contribuyente
        //Caso de estado retorno null
        request = MockHttpRequest.get("v1.0/deudas/porDenominacion/LA");
        response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.NOT_ACCEPTABLE.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
        //Caso de estado retorno null
        when(deudasFirmesBean.obtenerDeudasFirmesPorDenominacion(anyString(), anyString())).thenReturn(null);
        request = MockHttpRequest.get("v1.0/deudas/porDenominacion/LA%20FAVORITA?tipoPersona=J&resultados=1");
        response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.NOT_FOUND.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
        //Caso con objeto retornado
        List<Tributario> contribuyentes = new ArrayList<Tributario>();
        contribuyentes.add(new Tributario());
        when(deudasFirmesBean.obtenerDeudasFirmesPorDenominacion(anyString(), anyString())).thenReturn(contribuyentes);
        request = MockHttpRequest.get("v1.0/deudas/porDenominacion/LA%20FAVORITA?tipoPersona=J&resultados=1");
        response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
    }
}
