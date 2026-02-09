package ec.gob.sri.movil.ws.rest;

import ec.gob.sri.movil.api.facturacion.InfoDocumento;
import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.core.service.DocumentoAutorizadoBean;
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
import java.sql.Date;

import static javax.ws.rs.core.Response.Status.NOT_ACCEPTABLE;
import static javax.ws.rs.core.Response.Status.NOT_FOUND;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.Matchers.*;
import static org.mockito.Mockito.when;

public class DocumentoAutorizadoServiceTest {

    @InjectMocks
    private DocumentoAutorizadoService documentoAutorizadoService;
    @Mock
    private RespuestaErrorFactory respuestaErrorFactory;
    @Mock
    private DocumentoAutorizadoBean documentoAutorizadoBean;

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
    public void deberiaLlamarDocumentosAutorizadosWS() throws URISyntaxException {
        InfoDocumento infoDocumento = new InfoDocumento();
        Dispatcher dispatcher = MockDispatcherFactory.createDispatcher();
        dispatcher.getRegistry().addSingletonResource(documentoAutorizadoService);
        //Caso de estado retorno de null
        when(documentoAutorizadoBean.obtenerDocumentoAutorizado(anyString(), anyString(), anyString(),
                any(Date.class), anyString())).thenReturn(null);
        MockHttpRequest request = MockHttpRequest.get("v1.0/documentoValido/002-004-0000000001?tipoDocumento=FAC" +
                "&autorizacion=1102798727&emision=1034053200000&ruc=0100001882001");
        MockHttpResponse response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.NOT_FOUND.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
        //Caso de estado objeto
        when(documentoAutorizadoBean.obtenerDocumentoAutorizado(anyString(), anyString(), anyString(),
                any(Date.class), anyString())).thenReturn(infoDocumento);
        request = MockHttpRequest.get("v1.0/documentoValido/002-004-0000000001?tipoDocumento=FAC" +
                "&autorizacion=1102798727&emision=1034053200000&ruc=0100001882001");
        response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
        //Caso url mal formada
        request = MockHttpRequest.get("v1.0/documentoValido/002-004-0000000001?autorizacion=1102798727" +
                "&emision=1034053200000&ruc=0100001882001");
        response = new MockHttpResponse();
        dispatcher.invoke(request, response);
        assertEquals(Response.Status.NOT_ACCEPTABLE.getStatusCode(), response.getStatus());
        assertNotNull(response.getContentAsString());
    }
}
