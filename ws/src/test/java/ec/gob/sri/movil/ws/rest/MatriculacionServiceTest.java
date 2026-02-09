package ec.gob.sri.movil.ws.rest;

import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.api.matriculacion.Vehiculo;
import ec.gob.sri.movil.core.service.MatriculacionBean;
import ec.gob.sri.movil.ws.util.RespuestaErrorFactory;
import ec.gov.sri.vehiculos.excepcion.ConsultaRecaudacionNoEncontradaException;
import ec.gov.sri.vehiculos.excepcion.ConsultaValoresPagarException;
import ec.gov.sri.vehiculos.excepcion.VehiculoDuplicadoException;
import ec.gov.sri.vehiculos.excepcion.VehiculoNoEncontradoException;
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

public class MatriculacionServiceTest {

    private static final String uri = "v1.0/matriculacion/valor/PVT0354";
    private static final String unchecked = "unchecked";

    @InjectMocks
    private MatriculacionService matriculacionService;
    @Mock
    private RespuestaErrorFactory respuestaErrorFactory;
    @Mock
    private MatriculacionBean matriculacionBean;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
        final DetalleError error = new DetalleError("", "");
        final Response respuestaNoEncontrado = Response.status(NOT_FOUND).entity(error).build();
        when(respuestaErrorFactory.noEncontradoConCodigo(anyString(), anyString())).thenReturn(respuestaNoEncontrado);
        when(respuestaErrorFactory.noEncontradoConMensaje(anyString())).thenReturn(respuestaNoEncontrado);
    }

    @Test
    public void deberiaLlamarMatriculacionWS() throws URISyntaxException, ConsultaValoresPagarException, VehiculoNoEncontradoException, VehiculoDuplicadoException, ConsultaRecaudacionNoEncontradaException {
        Vehiculo vehiculo = new Vehiculo();
        Dispatcher dispatcher = MockDispatcherFactory.createDispatcher();
        dispatcher.getRegistry().addSingletonResource(matriculacionService);
        //Caso de estado retorno de null
        when(matriculacionBean.obtenerVehiculo(null)).thenReturn(null);
        MockHttpRequest request = MockHttpRequest.get(uri);
        MockHttpResponse response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.NOT_FOUND.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
        //Caso de estado objeto
        when(matriculacionBean.obtenerVehiculo(anyString())).thenReturn(vehiculo);
        request = MockHttpRequest.get(uri);
        response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());

    }

    @SuppressWarnings(unchecked)
    @Test
    public void deberiaLlamarMatriculacionConsultaValoresPagarExceptionWS() throws ConsultaValoresPagarException, VehiculoNoEncontradoException, VehiculoDuplicadoException, ConsultaRecaudacionNoEncontradaException, URISyntaxException {
        Dispatcher dispatcher = MockDispatcherFactory.createDispatcher();
        dispatcher.getRegistry().addSingletonResource(matriculacionService);
        //Caso excepcion vehiculo
        when(matriculacionBean.obtenerVehiculo(anyString())).thenThrow(ConsultaValoresPagarException.class);
        MockHttpRequest request = MockHttpRequest.get(uri);
        MockHttpResponse response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.NOT_FOUND.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
    }

    @SuppressWarnings(unchecked)
    @Test
    public void deberiaLlamarMatriculacionVehiculoNoEncontradoExceptionWS() throws ConsultaValoresPagarException, VehiculoNoEncontradoException, VehiculoDuplicadoException, ConsultaRecaudacionNoEncontradaException, URISyntaxException {
        Dispatcher dispatcher = MockDispatcherFactory.createDispatcher();
        dispatcher.getRegistry().addSingletonResource(matriculacionService);
        //Caso excepcion vehiculo
        when(matriculacionBean.obtenerVehiculo(anyString())).thenThrow(VehiculoNoEncontradoException.class);
        MockHttpRequest request = MockHttpRequest.get(uri);
        MockHttpResponse response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.NOT_FOUND.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
    }

    @SuppressWarnings(unchecked)
    @Test
    public void deberiaLlamarMatriculacionVehiculoDuplicadoExceptionWS() throws ConsultaValoresPagarException, VehiculoNoEncontradoException, VehiculoDuplicadoException, ConsultaRecaudacionNoEncontradaException, URISyntaxException {
        Dispatcher dispatcher = MockDispatcherFactory.createDispatcher();
        dispatcher.getRegistry().addSingletonResource(matriculacionService);
        //Caso excepcion vehiculo
        when(matriculacionBean.obtenerVehiculo(anyString())).thenThrow(VehiculoDuplicadoException.class);
        MockHttpRequest request = MockHttpRequest.get(uri);
        MockHttpResponse response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.NOT_FOUND.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
    }

    @SuppressWarnings(unchecked)
    @Test
    public void deberiaLlamarMatriculacionConsultaRecaudacionNoEncontradaExceptionWS() throws ConsultaValoresPagarException, VehiculoNoEncontradoException, VehiculoDuplicadoException, ConsultaRecaudacionNoEncontradaException, URISyntaxException {
        Dispatcher dispatcher = MockDispatcherFactory.createDispatcher();
        dispatcher.getRegistry().addSingletonResource(matriculacionService);
        //Caso excepcion vehiculo
        when(matriculacionBean.obtenerVehiculo(anyString())).thenThrow(ConsultaRecaudacionNoEncontradaException.class);
        MockHttpRequest request = MockHttpRequest.get(uri);
        MockHttpResponse response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.NOT_FOUND.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
    }

}
