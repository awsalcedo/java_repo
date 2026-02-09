package ec.gob.sri.movil.ws.rest;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.base.Optional;
import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.api.noticia.Noticia;
import ec.gob.sri.movil.api.noticia.NoticiaResumen;
import ec.gob.sri.movil.core.service.NoticiaBean;
import ec.gob.sri.movil.ws.util.RespuestaErrorFactory;
import org.jboss.resteasy.core.Dispatcher;
import org.jboss.resteasy.mock.MockDispatcherFactory;
import org.jboss.resteasy.mock.MockHttpRequest;
import org.jboss.resteasy.mock.MockHttpResponse;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import javax.ws.rs.core.Response;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import static java.util.Arrays.asList;
import static javax.ws.rs.core.Response.Status.NOT_FOUND;
import static javax.ws.rs.core.Response.Status.OK;
import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class NoticiaServiceTest {

    public static final String ERROR_DESTACADA_NO_ENCONTRADA = "NO001";
    public static final String NO_003ERROR_GENERALES_NO_ENCONTRADAS = "NO003";
    public static final String ERROR_NOTICIA_NO_ENCONTRADA = "NO005";
    @InjectMocks
    private NoticiaService noticiaService;

    @Mock
    private NoticiaBean noticiaBean;
    @Mock
    private RespuestaErrorFactory respuestaErrorFactory;

    private Dispatcher dispatcher;
    private Noticia noticia;
    private NoticiaResumen noticiaResumen;

    @Before
    public void init() {
        MockitoAnnotations.initMocks(this);
        dispatcher = MockDispatcherFactory.createDispatcher();
        dispatcher.getRegistry().addSingletonResource(noticiaService);
        noticia = new Noticia(1L, new Date(), "titulo", "contenido", true, 1);
        noticiaResumen = new NoticiaResumen(1L, new Date(), "titulo");
        final DetalleError errorDestacadaNoEncontrada = new DetalleError(ERROR_DESTACADA_NO_ENCONTRADA, "");
        final DetalleError errorGeneralesNoEncontradas = new DetalleError(NO_003ERROR_GENERALES_NO_ENCONTRADAS, "");
        final DetalleError errorNoticiaNoEncontrada = new DetalleError(ERROR_NOTICIA_NO_ENCONTRADA, "");
        final Response respuestaDestacadasNoEncontradas = Response.status(NOT_FOUND).entity(errorDestacadaNoEncontrada).build();
        final Response respuestaGeneralesNoEncontradas = Response.status(NOT_FOUND).entity(errorGeneralesNoEncontradas).build();
        final Response respuestaNoticiaNoEncontrada = Response.status(NOT_FOUND).entity(errorNoticiaNoEncontrada).build();
        when(respuestaErrorFactory.noEncontradoConCodigo(ERROR_DESTACADA_NO_ENCONTRADA)).thenReturn(respuestaDestacadasNoEncontradas);
        when(respuestaErrorFactory.noEncontradoConCodigo(NO_003ERROR_GENERALES_NO_ENCONTRADAS)).thenReturn(respuestaGeneralesNoEncontradas);
        when(respuestaErrorFactory.noEncontradoConCodigo(ERROR_NOTICIA_NO_ENCONTRADA)).thenReturn(respuestaNoticiaNoEncontrada);
    }

    @Test
    public void debeRetornar404CuandoNoHayNoticiasDestacadas() throws URISyntaxException, IOException {
        final MockHttpRequest request = MockHttpRequest.get("v1.0/noticias/destacadas");
        final MockHttpResponse response = new MockHttpResponse();
        when(noticiaBean.obtenerNoticiasDestacadas()).thenReturn(Collections.<Noticia>emptyList());

        dispatcher.invoke(request, response);

        assertEquals(NOT_FOUND.getStatusCode(), response.getStatus());
        validarDestacadasNoEncontrado(response.getContentAsString());
    }

    @Test
    public void debeRetornarLasNoticiasDestacadas() throws URISyntaxException, IOException {
        final MockHttpRequest request = MockHttpRequest.get("v1.0/noticias/destacadas");
        final MockHttpResponse response = new MockHttpResponse();
        when(noticiaBean.obtenerNoticiasDestacadas()).thenReturn(asList(noticia, noticia));

        dispatcher.invoke(request, response);

        assertEquals(OK.getStatusCode(), response.getStatus());
        validarEstadoObjetoRetornado(response.getContentAsString());
    }

    @Test
    public void debeRetornar404CuandoNoHayNoticiasGenerales() throws URISyntaxException, IOException {
        final MockHttpRequest request = MockHttpRequest.get(String.format("v1.0/noticias?desde=%d&cantidad=%d", 1, 5));
        final MockHttpResponse response = new MockHttpResponse();
        when(noticiaBean.obtenerNoticiasResumen(1, 5)).thenReturn(Collections.<NoticiaResumen>emptyList());

        dispatcher.invoke(request, response);

        assertEquals(NOT_FOUND.getStatusCode(), response.getStatus());
        validarNoticiasGeneralesNoEncontradas(response.getContentAsString());
    }

    @Test
    public void debeRetornarLasNoticiasGenerales() throws URISyntaxException, IOException {
        final MockHttpRequest request = MockHttpRequest.get(String.format("v1.0/noticias?desde=%d&cantidad=%d", 1, 5));
        final MockHttpResponse response = new MockHttpResponse();
        when(noticiaBean.obtenerNoticiasResumen(0, 5)).thenReturn(asList(noticiaResumen, noticiaResumen));

        dispatcher.invoke(request, response);

        assertEquals(OK.getStatusCode(), response.getStatus());
        validarEstadoObjetoRetornado(response.getContentAsString());
    }

    @Test
    public void debeRetornar404CuandoNoHayNoticia() throws URISyntaxException, IOException {
        final MockHttpRequest request = MockHttpRequest.get(String.format("v1.0/noticias/%d", 1L));
        final MockHttpResponse response = new MockHttpResponse();
        when(noticiaBean.obtenerNoticia(1L)).thenReturn(Optional.<Noticia>absent());

        dispatcher.invoke(request, response);

        assertEquals(NOT_FOUND.getStatusCode(), response.getStatus());
        validarNoticiaNoEncontrada(response.getContentAsString());
    }

    @Test
    public void debeRetornarLaNoticia() throws URISyntaxException, IOException {
        final MockHttpRequest request = MockHttpRequest.get(String.format("v1.0/noticias/%d", 1L));
        final MockHttpResponse response = new MockHttpResponse();
        when(noticiaBean.obtenerNoticia(1L)).thenReturn(Optional.of(noticia));

        dispatcher.invoke(request, response);

        assertEquals(OK.getStatusCode(), response.getStatus());
    }

    private void validarDestacadasNoEncontrado(final String respuesta) throws IOException {
        final ObjectMapper mapper = new ObjectMapper();
        final DetalleError errorRespuesta = mapper.readValue(respuesta, DetalleError.class);
        verify(respuestaErrorFactory, Mockito.times(1)).noEncontradoConCodigo(ERROR_DESTACADA_NO_ENCONTRADA);
        assertEquals(ERROR_DESTACADA_NO_ENCONTRADA, errorRespuesta.getCodigo());
        assertEquals("", errorRespuesta.getMensaje());
    }

    private void validarNoticiasGeneralesNoEncontradas(final String respuesta) throws IOException {
        final ObjectMapper mapper = new ObjectMapper();
        final DetalleError errorRespuesta = mapper.readValue(respuesta, DetalleError.class);
        verify(respuestaErrorFactory, Mockito.times(1)).noEncontradoConCodigo(NO_003ERROR_GENERALES_NO_ENCONTRADAS);
        assertEquals(NO_003ERROR_GENERALES_NO_ENCONTRADAS, errorRespuesta.getCodigo());
        assertEquals("", errorRespuesta.getMensaje());
    }

    private void validarNoticiaNoEncontrada(final String respuesta) throws IOException {
        final ObjectMapper mapper = new ObjectMapper();
        final DetalleError errorRespuesta = mapper.readValue(respuesta, DetalleError.class);
        verify(respuestaErrorFactory, Mockito.times(1)).noEncontradoConCodigo(ERROR_NOTICIA_NO_ENCONTRADA);
        assertEquals(ERROR_NOTICIA_NO_ENCONTRADA, errorRespuesta.getCodigo());
        assertEquals("", errorRespuesta.getMensaje());
    }

    private void validarEstadoObjetoRetornado(final String respuesta) throws IOException {
        final ObjectMapper mapper = new ObjectMapper();
        final List noticias = mapper.readValue(respuesta, List.class);
        assertEquals(2, noticias.size());
    }
}
