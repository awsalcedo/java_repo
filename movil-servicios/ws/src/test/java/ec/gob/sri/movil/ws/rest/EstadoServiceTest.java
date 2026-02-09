package ec.gob.sri.movil.ws.rest;

import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.api.general.EstadoSistema;
import ec.gob.sri.movil.core.service.EstadoMovilBean;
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

import static javax.ws.rs.core.Response.Status.NOT_FOUND;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.Matchers.anyString;
import static org.mockito.Mockito.when;

public class EstadoServiceTest {

    @InjectMocks
    private EstadoService estadoService;
    @Mock
    private RespuestaErrorFactory respuestaErrorFactory;
    @Mock
    private EstadoMovilBean estadoMovilBean;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
        final DetalleError error = new DetalleError("", "");
        final Response respuestaNoEncontrado = Response.status(NOT_FOUND).entity(error).build();
        when(respuestaErrorFactory.noEncontradoConCodigo(anyString())).thenReturn(respuestaNoEncontrado);
    }

    @Test
    public void deberiaLlamarEstadoWS() throws URISyntaxException {
        final EstadoSistema estado = new EstadoSistema();
        Dispatcher dispatcher = MockDispatcherFactory.createDispatcher();
        dispatcher.getRegistry().addSingletonResource(estadoService);
        //Caso de estado retorno de null
        when(estadoMovilBean.obtenerEstadoSistema()).thenReturn(null);
        MockHttpRequest request = MockHttpRequest.get("v1.0/estado");
        MockHttpResponse response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.NOT_FOUND.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
        //Caso de estado objeto
        when(estadoMovilBean.obtenerEstadoSistema()).thenReturn(estado);
        request = MockHttpRequest.get("v1.0/estado");
        response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
    }

}
