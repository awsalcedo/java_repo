package ec.gob.sri.movil.ws.rest;

import com.fasterxml.jackson.databind.ObjectMapper;
import ec.gob.sri.movil.api.facturacion.EstadoTributario;
import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.core.service.EstadoTributarioBean;
import ec.gob.sri.movil.ws.util.RespuestaErrorFactory;
import org.jboss.resteasy.core.Dispatcher;
import org.jboss.resteasy.mock.MockDispatcherFactory;
import org.jboss.resteasy.mock.MockHttpRequest;
import org.jboss.resteasy.mock.MockHttpResponse;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import javax.ws.rs.core.Response;
import java.io.IOException;
import java.net.URISyntaxException;

public class EstadoTributarioServiceTest {

    @SuppressWarnings("CPD-START")
    private static final String RUC = "0100001882001";
    private static final String RAZON_SOCIAL = "razon social";
    private static final String CLASE_CONTRIBUYENTE = "clase contribuyente";
    private static final String DESCRIPCION = "descripcion";
    private static final String PLAZO_VIGENCIA_DOC = "plazo vigencia doc";
    private static final String CODIGO_ERROR_NO_ENCONTRADO = "ET001";
    private static final String MENSAJE_ERROR_NO_ECONTRADO = "no encontrado";
    private static final String CODIGO_ERROR_RUC_MAL_FORMADO = "ET002";
    private static final String MENSAJE_ERROR_RUC_MAL_FORMADO = "no aceptable";

    @InjectMocks
    private EstadoTributarioService estadoTributarioService;

    @Mock
    private EstadoTributarioBean estadoTributarioBean;
    @Mock
    private RespuestaErrorFactory respuestaErrorFactory;

    private Dispatcher dispatcher;
    private EstadoTributario estadoTributario;

    @Before
    public void init() {
        MockitoAnnotations.initMocks(this);
        dispatcher = MockDispatcherFactory.createDispatcher();
        dispatcher.getRegistry().addSingletonResource(estadoTributarioService);
        estadoTributario = new EstadoTributario();
        estadoTributario.setRuc(RUC);
        estadoTributario.setRazonSocial(RAZON_SOCIAL);
        estadoTributario.setClaseContribuyente(CLASE_CONTRIBUYENTE);
        estadoTributario.setDescripcion(DESCRIPCION);
        estadoTributario.setPlazoVigenciaDoc(PLAZO_VIGENCIA_DOC);

        final DetalleError detalleErrorNoEncontrado = new DetalleError(CODIGO_ERROR_NO_ENCONTRADO, MENSAJE_ERROR_NO_ECONTRADO);
        final Response respuestaNoEncontrado = Response.status(Response.Status.NOT_FOUND).entity(detalleErrorNoEncontrado).build();
        Mockito.when(respuestaErrorFactory.noEncontradoConCodigo(CODIGO_ERROR_NO_ENCONTRADO)).thenReturn(respuestaNoEncontrado);

        final DetalleError detalleErrorRucMalFormado = new DetalleError(CODIGO_ERROR_RUC_MAL_FORMADO, MENSAJE_ERROR_RUC_MAL_FORMADO);
        final Response respuestaRucMalFormado = Response.status(Response.Status.NOT_ACCEPTABLE).entity(detalleErrorRucMalFormado).build();
        Mockito.when(respuestaErrorFactory.conCodigo(CODIGO_ERROR_RUC_MAL_FORMADO, Response.Status.NOT_ACCEPTABLE)).thenReturn(respuestaRucMalFormado);
    }

    @Test
    public void debeRetornar404CuandoNoHayTramites() throws URISyntaxException, IOException {
        final MockHttpRequest request = MockHttpRequest.get(String.format("v1.0/estadoTributario/%s", RUC));
        final MockHttpResponse response = new MockHttpResponse();
        Mockito.when(estadoTributarioBean.obtenerEstadoTributario(RUC)).thenReturn(null);

        dispatcher.invoke(request, response);

        Assert.assertEquals(Response.Status.NOT_FOUND.getStatusCode(), response.getStatus());
        validarErrorNoEncontrado(response.getContentAsString());
    }

    @Test
    public void debeRetornar200CuandoSiHayTramites() throws URISyntaxException, IOException {
        final MockHttpRequest request = MockHttpRequest.get(String.format("v1.0/estadoTributario/%s", RUC));
        final MockHttpResponse response = new MockHttpResponse();
        Mockito.when(estadoTributarioBean.obtenerEstadoTributario(RUC)).thenReturn(estadoTributario);

        dispatcher.invoke(request, response);

        Assert.assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        validarEstadoObjetoRetornado(response.getContentAsString());
    }

    @Test
    public void debeRetornar406CuandoElRucEstaMalFormado() throws URISyntaxException, IOException {
        final MockHttpRequest request = MockHttpRequest.get(String.format("v1.0/estadoTributario/%s", "01000012001"));
        final MockHttpResponse response = new MockHttpResponse();

        dispatcher.invoke(request, response);

        Assert.assertEquals(Response.Status.NOT_ACCEPTABLE.getStatusCode(), response.getStatus());
        validarErrorRucMalFormado(response.getContentAsString());
    }

    private void validarErrorNoEncontrado(final String respuesta) throws IOException {
        final ObjectMapper mapper = new ObjectMapper();
        final DetalleError errorRespuesta = mapper.readValue(respuesta, DetalleError.class);
        Mockito.verify(respuestaErrorFactory, Mockito.times(1)).noEncontradoConCodigo(CODIGO_ERROR_NO_ENCONTRADO);
        Assert.assertEquals(CODIGO_ERROR_NO_ENCONTRADO, errorRespuesta.getCodigo());
        Assert.assertEquals(MENSAJE_ERROR_NO_ECONTRADO, errorRespuesta.getMensaje());
    }

    private void validarErrorRucMalFormado(final String respuesta) throws IOException {
        final ObjectMapper mapper = new ObjectMapper();
        final DetalleError errorRespuesta = mapper.readValue(respuesta, DetalleError.class);
        Mockito.verify(respuestaErrorFactory, Mockito.times(1)).conCodigo(CODIGO_ERROR_RUC_MAL_FORMADO, Response.Status.NOT_ACCEPTABLE);
        Assert.assertEquals(CODIGO_ERROR_RUC_MAL_FORMADO, errorRespuesta.getCodigo());
        Assert.assertEquals(MENSAJE_ERROR_RUC_MAL_FORMADO, errorRespuesta.getMensaje());
    }

    @SuppressWarnings("CPD-END")
    private void validarEstadoObjetoRetornado(final String respuesta) throws IOException {
        final ObjectMapper mapper = new ObjectMapper();
        final EstadoTributario estadoTributarioRespuesta = mapper.readValue(respuesta, EstadoTributario.class);
        Assert.assertEquals(estadoTributario.getRuc(), estadoTributarioRespuesta.getRuc());
        Assert.assertEquals(estadoTributario.getRazonSocial(), estadoTributarioRespuesta.getRazonSocial());
        Assert.assertEquals(estadoTributario.getClaseContribuyente(), estadoTributarioRespuesta.getClaseContribuyente());
        Assert.assertEquals(estadoTributario.getDescripcion(), estadoTributarioRespuesta.getDescripcion());
        Assert.assertEquals(estadoTributario.getPlazoVigenciaDoc(), estadoTributarioRespuesta.getPlazoVigenciaDoc());
    }
}