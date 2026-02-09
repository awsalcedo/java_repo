package ec.gob.sri.movil.core.service;

import ec.gob.sri.movil.api.excepcion.NoResultadosException;
import ec.gob.sri.movil.persistencia.dao.MotivoErrorStore;
import ec.gob.sri.movil.persistencia.entidad.MotivoError;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.Mockito.when;

public class MotivoErrorBeanTest {

    public static final String CODIGO = "codigo";
    public static final String MENSAJE = "mensaje";
    @InjectMocks
    private MotivoErrorBean motivoErrorBean;
    @Mock
    private MotivoErrorStore motivoErrorStore;
    @Mock
    private MotivoError motivoError;
    @Mock
    private NoResultadosException excepcion;

    @Before
    public void init() throws NoResultadosException {
        MockitoAnnotations.initMocks(this);
        when(motivoErrorStore.porCodigo(CODIGO)).thenReturn(motivoError);
        when(motivoError.getMensaje()).thenReturn(MENSAJE);
    }

    @Test
    public void debeRetornarElMensajeDeErrorCorrespondiente() {
        final String mensaje = motivoErrorBean.obtenerDetalleError(CODIGO);
        Assert.assertEquals(MENSAJE, mensaje);
    }

    @Test
    public void debeRetornarNulCuandoNoSeEncontroElMensajeError() throws NoResultadosException {
        when(motivoErrorStore.porCodigo(CODIGO)).thenThrow(excepcion);
        final String mensaje = motivoErrorBean.obtenerDetalleError(CODIGO);
        Assert.assertNull(mensaje);
    }
}
