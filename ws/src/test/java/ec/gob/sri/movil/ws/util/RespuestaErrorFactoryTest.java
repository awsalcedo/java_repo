package ec.gob.sri.movil.ws.util;

import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.core.service.MotivoErrorBean;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import javax.ws.rs.core.Response;

public class RespuestaErrorFactoryTest {

    private static final String CODIGO_GENERICO = "NA001";
    private static final String MENSAJE_DE_ERROR = "Mensaje de error";
    private static final String CODIGO_ESPECIFICO = "ET001";
    private static final String MENSAJE_DE_ERROR_ESPECIFICO = "Mensaje de error";

    @InjectMocks
    private RespuestaErrorFactory respuestaErrorFactory;

    @Mock
    private MotivoErrorBean motivoErrorBean;

    @Before
    public void init() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void debeRetornarUnaRespuestaConCodigoGenericoYMensajeDelCliente() {
        final Response respuesta = respuestaErrorFactory.noEncontradoConMensaje(MENSAJE_DE_ERROR);

        final DetalleError detalleError = (DetalleError) respuesta.getEntity();
        Assert.assertEquals(CODIGO_GENERICO, detalleError.getCodigo());
        Assert.assertEquals(MENSAJE_DE_ERROR, detalleError.getMensaje());
    }

    @Test
    public void debeRetornarUnaRespuestaConCodigoDelClienteYMensajeObtenidoDesdeElServicio() {
        Mockito.when(motivoErrorBean.obtenerDetalleError(CODIGO_ESPECIFICO)).thenReturn(MENSAJE_DE_ERROR_ESPECIFICO);

        final Response respuesta = respuestaErrorFactory.noEncontradoConCodigo(CODIGO_ESPECIFICO);

        final DetalleError detalleError = (DetalleError) respuesta.getEntity();
        Assert.assertEquals(CODIGO_ESPECIFICO, detalleError.getCodigo());
        Assert.assertEquals(MENSAJE_DE_ERROR_ESPECIFICO, detalleError.getMensaje());
    }

    @Test
    public void debeRetornarUnaRespuestaConCodigoYEstadoDelClienteYMensajeObtenidoDesdeElServicio() {
        Mockito.when(motivoErrorBean.obtenerDetalleError(CODIGO_ESPECIFICO)).thenReturn(MENSAJE_DE_ERROR_ESPECIFICO);

        final Response respuesta = respuestaErrorFactory.conCodigo(CODIGO_ESPECIFICO, Response.Status.NOT_ACCEPTABLE);

        final DetalleError detalleError = (DetalleError) respuesta.getEntity();
        Assert.assertEquals(CODIGO_ESPECIFICO, detalleError.getCodigo());
        Assert.assertEquals(MENSAJE_DE_ERROR_ESPECIFICO, detalleError.getMensaje());
        Assert.assertEquals(Response.Status.NOT_ACCEPTABLE.getStatusCode(), respuesta.getStatus());
    }
}