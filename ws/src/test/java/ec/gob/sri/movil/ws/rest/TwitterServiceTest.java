package ec.gob.sri.movil.ws.rest;

import static javax.ws.rs.core.Response.Status.NOT_ACCEPTABLE;
import static javax.ws.rs.core.Response.Status.NOT_FOUND;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.Matchers.any;
import static org.mockito.Matchers.anyInt;
import static org.mockito.Matchers.anyString;
import static org.mockito.Matchers.eq;
import static org.mockito.Mockito.when;

import java.net.URISyntaxException;
import java.util.ArrayList;

import javax.ws.rs.core.Response;

import org.jboss.resteasy.core.Dispatcher;
import org.jboss.resteasy.mock.MockDispatcherFactory;
import org.jboss.resteasy.mock.MockHttpRequest;
import org.jboss.resteasy.mock.MockHttpResponse;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.google.common.base.Optional;

import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.core.service.TwitterBean;
import ec.gob.sri.movil.ws.util.RespuestaErrorFactory;

public class TwitterServiceTest {

    @InjectMocks
    private TwitterService twitterService;
    @Mock
    private RespuestaErrorFactory respuestaErrorFactory;
    @Mock
    private TwitterBean twitterBean;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
        final DetalleError error = new DetalleError("", "");
        final Response respuestaNoEncontrado = Response.status(NOT_FOUND).entity(error).build();
        final Response respuestaNoAceptado = Response.status(NOT_ACCEPTABLE).entity(error).build();
        when(respuestaErrorFactory.noEncontradoConCodigo(anyString())).thenReturn(respuestaNoEncontrado);
        when(respuestaErrorFactory.conCodigo(anyString(), eq(NOT_ACCEPTABLE))).thenReturn(respuestaNoAceptado);
    }

    @Test
    public void deberiaLlamarTwitterJSON() throws URISyntaxException {
        Dispatcher dispatcher = MockDispatcherFactory.createDispatcher();
        dispatcher.getRegistry().addSingletonResource(twitterService);
        //Caso con retorno de null
        when(twitterBean.obtenerTwitts(any(Optional.class), anyInt())).thenReturn(null);
        MockHttpRequest request = MockHttpRequest.get("v1.0/twitter");
        MockHttpResponse response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.NOT_ACCEPTABLE.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
        request = MockHttpRequest.get("v1.0/twitter?cantidad=1");
        response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.NOT_FOUND.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
        //Caso con valores diferentes de null
        when(twitterBean.obtenerTwitts(any(Optional.class), anyInt())).thenReturn(new ArrayList<String>());
        request = MockHttpRequest.get("v1.0/twitter?cantidad=1");
        response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
        request = MockHttpRequest.get("v1.0/twitter?minId=1&cantidad=1");
        response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
    }
}
