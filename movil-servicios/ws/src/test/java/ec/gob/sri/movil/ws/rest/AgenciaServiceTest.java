package ec.gob.sri.movil.ws.rest;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import ec.gob.sri.movil.api.agencia.Agencia;
import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.core.cache.TurnosCacheManager;
import ec.gob.sri.movil.core.service.AgenciaMovilBean;
import ec.gob.sri.movil.ws.util.RespuestaErrorFactory;
import org.jboss.resteasy.core.Dispatcher;
import org.jboss.resteasy.mock.*;
import org.json.JSONException;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import javax.ws.rs.core.Response;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URISyntaxException;
import java.util.Collections;
import java.util.List;

import static java.util.Collections.singletonList;
import static javax.ws.rs.core.Response.Status.NOT_FOUND;
import static javax.ws.rs.core.Response.Status.OK;
import static org.hamcrest.CoreMatchers.is;
import static org.junit.Assert.assertThat;
import static org.mockito.Mockito.when;
import static org.skyscreamer.jsonassert.JSONAssert.assertEquals;
import static org.skyscreamer.jsonassert.JSONCompareMode.NON_EXTENSIBLE;

public class AgenciaServiceTest {

    private static final ObjectMapper MAPPER = new ObjectMapper();
    private static final String ERROR_NO_AGENCIAS = "AG002";
    private static final String ERROR_NO_AGENCIAS_PROVINCIA = "AG001";
    private static final String END_POINT = "v1.0/agencias";
    private static final String AGENCIA_ID = "1";
    private static final String PROVINCIA = "provincia";
    private static final String NOMBRE = "nombre";
    private static final String CANTON = "canton";
    private static final String DIRECCION = "direccion";
    private static final String FONOS = "fonos";
    private static final String PROVINCIA_MAPA = "mapa";
    private static final String CODIGO_POSTAL = "170705";
    private static final String HORARIO_ATENCION = "LUNES, MIERCOLES Y VIERNES DE 07:00 A 12:00";
    private static final String ISLA_WEB = "SI";

    @InjectMocks
    private AgenciaService agenciaService;
    @Mock
    private AgenciaMovilBean agenciaMovilBean;
    @Mock
    private TurnosCacheManager turnosCacheManager;
    @Mock
    private RespuestaErrorFactory respuestaErrorFactory;
    private Dispatcher dispatcher;
    private Agencia agencia;

    @Before
    public void init() {
        MockitoAnnotations.initMocks(this);
        dispatcher = MockDispatcherFactory.createDispatcher();
        dispatcher.getRegistry().addSingletonResource(agenciaService);
        agencia = new Agencia();
        agencia.setIdentificador(AGENCIA_ID);
        agencia.setNombre(NOMBRE);
        agencia.setProvincia(PROVINCIA);
        agencia.setCanton(CANTON);
        agencia.setDireccion(DIRECCION);
        agencia.setTelefonos(FONOS);
        agencia.setLatitudMapa(BigDecimal.ONE);
        agencia.setLongitudMapa(BigDecimal.ZERO);
        agencia.setProvinciaMapa(PROVINCIA_MAPA);
        agencia.setCodigoPostal(CODIGO_POSTAL);
        agencia.setHorarioAtencion(HORARIO_ATENCION);
        agencia.setIslaWeb(ISLA_WEB);
    }

    @Test
    public void debeRetornarTodasLasAgencias() throws URISyntaxException, IOException, JSONException {
        final MockHttpRequest request = MockHttpRequest.get(END_POINT);
        final MockHttpResponse response = new MockHttpResponse();
        final List<Agencia> agencias = singletonList(agencia);
        when(turnosCacheManager.obtenerListaAgenciasUnificadas()).thenReturn(agencias);
        dispatcher.invoke(request, response);
        assertThat(response.getStatus(), is(OK.getStatusCode()));
        assertEquals(response.getContentAsString(), MAPPER.writeValueAsString(agencias), NON_EXTENSIBLE);
    }

    @Test
    public void debeRetornar404CuandoNoExistenAgencias() throws URISyntaxException, JsonProcessingException, JSONException {
        final MockHttpRequest request = MockHttpRequest.get(END_POINT);
        final MockHttpResponse response = new MockHttpResponse();
        when(agenciaMovilBean.obtenerTodasAgencias()).thenReturn(Collections.<Agencia>emptyList());

        final DetalleError agenciasNoEncontradas = new DetalleError(ERROR_NO_AGENCIAS, "error");
        final Response respuestaNoEncontradas = Response.status(NOT_FOUND).entity(agenciasNoEncontradas).build();
        when(respuestaErrorFactory.noEncontradoConCodigo(ERROR_NO_AGENCIAS)).thenReturn(respuestaNoEncontradas);

        dispatcher.invoke(request, response);
        assertThat(response.getStatus(), is(NOT_FOUND.getStatusCode()));
        assertEquals(response.getContentAsString(), MAPPER.writeValueAsString(agenciasNoEncontradas), NON_EXTENSIBLE);
    }

    @Test
    public void debeRetornarLasAgenciasPorProvincia() throws URISyntaxException, IOException, JSONException {
        final MockHttpRequest request = MockHttpRequest.get(String.format(END_POINT + "/%s", PROVINCIA));
        final MockHttpResponse response = new MockHttpResponse();
        final List<Agencia> agencias = singletonList(agencia);
        when(agenciaMovilBean.obtenerAgencias(PROVINCIA)).thenReturn(agencias);
        dispatcher.invoke(request, response);
        assertThat(response.getStatus(), is(OK.getStatusCode()));
        assertEquals(response.getContentAsString(), MAPPER.writeValueAsString(agencias), NON_EXTENSIBLE);
    }

    @Test
    public void debeRetornar404CuandoNoExistenAgenciasParaProvincia() throws URISyntaxException, JsonProcessingException, JSONException {
        final MockHttpRequest request = MockHttpRequest.get(String.format(END_POINT + "/%s", PROVINCIA));
        final MockHttpResponse response = new MockHttpResponse();
        when(agenciaMovilBean.obtenerTodasAgencias()).thenReturn(Collections.<Agencia>emptyList());

        final DetalleError agenciasNoEncontradas = new DetalleError(ERROR_NO_AGENCIAS_PROVINCIA, "error");
        final Response respuestaNoEncontradas = Response.status(NOT_FOUND).entity(agenciasNoEncontradas).build();
        when(respuestaErrorFactory.noEncontradoConCodigo(ERROR_NO_AGENCIAS_PROVINCIA)).thenReturn(respuestaNoEncontradas);

        dispatcher.invoke(request, response);
        assertThat(response.getStatus(), is(NOT_FOUND.getStatusCode()));
        assertEquals(response.getContentAsString(), MAPPER.writeValueAsString(agenciasNoEncontradas), NON_EXTENSIBLE);
    }
}
