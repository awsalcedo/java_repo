package ec.gob.sri.movil.ws.rest;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.base.Optional;
import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.api.tramites.TramitePublico;
import ec.gob.sri.movil.core.service.TramitePublicoBean;
import ec.gob.sri.movil.ws.util.RespuestaErrorFactory;
import org.jboss.resteasy.core.Dispatcher;
import org.jboss.resteasy.mock.MockDispatcherFactory;
import org.jboss.resteasy.mock.MockHttpRequest;
import org.jboss.resteasy.mock.MockHttpResponse;
import org.joda.time.DateTime;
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
import java.util.Date;

public class TramitePublicoServiceTest {

    public static final DateTime AYER = DateTime.now().minusDays(1);
    private static final String NUMERO_TRAMITE = "001";
    private static final Date FECHA_INGRESO = new Date();
    private static final String DESCRIPCION = "Descripcion";
    private static final String DETALLE = "Detalle";
    private static final String CODIGO_ERROR_GENERICO = "NA001";
    private static final String MENSAJE_ERROR_NO_ECONTRADO = "Trámite no encontrado";

    @InjectMocks
    private TramitePublicoService tramitePublicoService;
    @Mock
    private TramitePublicoBean tramitePublicoBean;
    @Mock
    private RespuestaErrorFactory respuestaErrorFactory;

    private Dispatcher dispatcher;
    private TramitePublico tramitePublico;

    @Before
    public void init() {
        MockitoAnnotations.initMocks(this);
        dispatcher = MockDispatcherFactory.createDispatcher();
        dispatcher.getRegistry().addSingletonResource(tramitePublicoService);
        tramitePublico = new TramitePublico(NUMERO_TRAMITE, FECHA_INGRESO, DESCRIPCION, DETALLE, AYER.toDate());
        final DetalleError detalleError = new DetalleError(CODIGO_ERROR_GENERICO, MENSAJE_ERROR_NO_ECONTRADO);
        final Response respuesta = Response.status(Response.Status.NOT_FOUND).entity(detalleError).build();
        Mockito.when(respuestaErrorFactory.noEncontradoConMensaje(MENSAJE_ERROR_NO_ECONTRADO)).thenReturn(respuesta);
    }

    @Test
    public void debeRetornar404CuandoNoHayTramites() throws URISyntaxException, IOException {
        final MockHttpRequest request = MockHttpRequest.get(String.format("v1.0/tramites/%s", NUMERO_TRAMITE));
        final MockHttpResponse response = new MockHttpResponse();
        Mockito.when(tramitePublicoBean.obtenerTramite(NUMERO_TRAMITE)).thenReturn(Optional.<TramitePublico>absent());

        dispatcher.invoke(request, response);

        Assert.assertEquals(Response.Status.NOT_FOUND.getStatusCode(), response.getStatus());
        validarNoEncontrado(new String(response.getContentAsString().getBytes(), "UTF8"));
    }

    @Test
    public void debeRetornar200CuandoSiHayTramites() throws URISyntaxException, IOException {
        final MockHttpRequest request = MockHttpRequest.get(String.format("v1.0/tramites/%s", NUMERO_TRAMITE));
        final MockHttpResponse response = new MockHttpResponse();
        Mockito.when(tramitePublicoBean.obtenerTramite(NUMERO_TRAMITE)).thenReturn(Optional.of(tramitePublico));

        dispatcher.invoke(request, response);

        Assert.assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        validarEstadoObjetoRetornado(response.getContentAsString());
    }

    @Test
    public void debeRetornarLaFechaDeIngresoEnElFormatoMilisegundos() throws URISyntaxException, IOException {
        final MockHttpRequest request = MockHttpRequest.get(String.format("v1.0/tramites/%s", NUMERO_TRAMITE));
        final MockHttpResponse response = new MockHttpResponse();
        Mockito.when(tramitePublicoBean.obtenerTramite(NUMERO_TRAMITE)).thenReturn(Optional.of(tramitePublico));

        dispatcher.invoke(request, response);

        validarFechaIngresoEnJson(response.getContentAsString());
    }

    private void validarNoEncontrado(final String respuesta) throws IOException {
        final ObjectMapper mapper = new ObjectMapper();
        final DetalleError errorRespuesta = mapper.readValue(respuesta, DetalleError.class);
        Mockito.verify(respuestaErrorFactory, Mockito.times(1)).noEncontradoConMensaje(MENSAJE_ERROR_NO_ECONTRADO);
        Assert.assertEquals(CODIGO_ERROR_GENERICO, errorRespuesta.getCodigo());
        Assert.assertEquals(MENSAJE_ERROR_NO_ECONTRADO, errorRespuesta.getMensaje());
    }

    private void validarEstadoObjetoRetornado(final String respuesta) throws IOException {
        final ObjectMapper mapper = new ObjectMapper();
        final TramitePublico tramitePublicoRespuesta = mapper.readValue(respuesta, TramitePublico.class);
        Assert.assertEquals(NUMERO_TRAMITE, tramitePublicoRespuesta.getNumeroTramite());
        Assert.assertEquals(FECHA_INGRESO, tramitePublicoRespuesta.getFechaIngreso());
        Assert.assertEquals(DESCRIPCION, tramitePublicoRespuesta.getEstado());
        Assert.assertEquals(DETALLE, tramitePublicoRespuesta.getDetalle());
    }

    private void validarFechaIngresoEnJson(final String respuesta) throws IOException {
        final JsonParser jsonParser = new JsonFactory().createJsonParser(respuesta);
        long fechaIngresoMseg = -1L;
        while (jsonParser.nextToken() != JsonToken.END_OBJECT) {
            if (jsonParser.getCurrentToken() == JsonToken.FIELD_NAME && "fechaIngreso".equals(jsonParser.getText())) {
                fechaIngresoMseg = jsonParser.nextLongValue(-1L);
                break;
            }
        }
        Assert.assertEquals(FECHA_INGRESO.getTime(), fechaIngresoMseg);
    }
}
