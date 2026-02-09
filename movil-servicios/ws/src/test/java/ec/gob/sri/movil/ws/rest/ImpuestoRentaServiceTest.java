package ec.gob.sri.movil.ws.rest;

import ec.gob.sri.movil.api.comun.Tributario;
import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.api.renta.InfoImpuesto;
import ec.gob.sri.movil.core.service.ImpuestoRentaBean;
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

public class ImpuestoRentaServiceTest {

    @InjectMocks
    private ImpuestoRentaService impuestoRentaService;
    @Mock
    private RespuestaErrorFactory respuestaErrorFactory;
    @Mock
    private ImpuestoRentaBean impuestoRentaBean;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
        final DetalleError error = new DetalleError("", "");
        final Response respuestaNoEncontrado = Response.status(NOT_FOUND).entity(error).build();
        final Response respuestaNoAceptado = Response.status(NOT_ACCEPTABLE).entity(error).build();
        when(respuestaErrorFactory.noEncontradoConCodigo(anyString())).thenReturn(respuestaNoEncontrado);
        when(respuestaErrorFactory.conCodigo(anyString(), eq(NOT_ACCEPTABLE))).thenReturn(respuestaNoAceptado);
        when(respuestaErrorFactory.conCodigo(anyString(), eq(NOT_ACCEPTABLE), anyString())).thenReturn(respuestaNoAceptado);
    }

    @Test
    public void deberiaLlamarImpuestosRentaWS() throws URISyntaxException {
        List<Tributario> contribuyentes = new ArrayList<>();
        contribuyentes.add(new Tributario());
        Dispatcher dispatcher = MockDispatcherFactory.createDispatcher();
        dispatcher.getRegistry().addSingletonResource(impuestoRentaService);
        //Caso de estado retorno de null
        when(impuestoRentaBean.obtenerContribuyentes(anyString(), anyString())).thenReturn(null);
        MockHttpRequest request = MockHttpRequest.get("v1.0/impuestos/renta/contribuyentes/LA%20FAVORITA?tipoPersona=P&resultados=1");
        MockHttpResponse response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.NOT_FOUND.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
        //Not acceptable
        request = MockHttpRequest.get("v1.0/impuestos/renta/contribuyentes/LA%20FAVORITA");
        response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.NOT_ACCEPTABLE.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
        //Not found
        request = MockHttpRequest.get("v1.0/impuestos/renta/contribuyentes/LA%20FAVORITA?tipoPersona=J&resultados=1");
        response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.NOT_FOUND.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
        //Caso de estado objeto juridico
        when(impuestoRentaBean.obtenerContribuyentes(anyString(), anyString())).thenReturn(contribuyentes);
        request = MockHttpRequest.get("v1.0/impuestos/renta/contribuyentes/LA%20FAVORITA?tipoPersona=J&resultados=1");
        response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
        //Caso de estado objeto natural
        request = MockHttpRequest.get("v1.0/impuestos/renta/contribuyentes/LA%20FAVORITA?tipoPersona=N&resultados=1");
        response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
        //Servicio Obtencion de Impuestos
        //Caso de estado retorno null
        request = MockHttpRequest.get("v1.0/impuestos/renta/1714213?tipoPersona=J");
        response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.NOT_ACCEPTABLE.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
        request = MockHttpRequest.get("v1.0/impuestos/renta/1714213");
        response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.NOT_ACCEPTABLE.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
        //Not Found
        request = MockHttpRequest.get("v1.0/impuestos/renta/1712345678101?tipo=R&tipoPersona=J");
        response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.NOT_FOUND.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
        //Caso con datos correctos
        InfoImpuesto infoImpuesto = new InfoImpuesto();
        when(impuestoRentaBean.obtenerImpuestoRenta(anyString(), anyString(), anyString())).thenReturn(infoImpuesto);
        request = MockHttpRequest.get("v1.0/impuestos/renta/1712345678101?tipo=R&tipoPersona=J");
        response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
    }
}
