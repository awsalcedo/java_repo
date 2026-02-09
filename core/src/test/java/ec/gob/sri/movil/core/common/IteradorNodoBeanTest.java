package ec.gob.sri.movil.core.common;

import com.google.common.base.Optional;
import ec.gov.sri.parametroambiente.model.ParametroAmbiente;
import ec.gov.sri.parametroambiente.service.ParametroAmbienteService;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class IteradorNodoBeanTest {

    @SuppressWarnings("PMD.AvoidUsingHardCodedIP")
    private static final Nodo NODO_1 = new Nodo("127.0.0.1", 1000);
    @SuppressWarnings("PMD.AvoidUsingHardCodedIP")
    private static final Nodo NODO_2 = new Nodo("127.0.0.2", 1000);
    private static final String PARAMETRO_FACTURACION = "RMI_FACTURACION";
    private static final String APLICACION_MOVIL = "MOV";

    @InjectMocks
    private IteradorNodoBean iteradorNodoBean;
    @Mock
    private ParametroAmbienteService parametroAmbienteService;

    @Before
    public void init() {
        MockitoAnnotations.initMocks(this);
        final ParametroAmbiente primerParametroFacturacion = crearParametroAmbiente(PARAMETRO_FACTURACION, NODO_1.toString());
        final ParametroAmbiente segundoParametroFacturacion = crearParametroAmbiente(PARAMETRO_FACTURACION, NODO_2.toString());
        final List<ParametroAmbiente> parametros = Arrays.asList(primerParametroFacturacion, segundoParametroFacturacion);
        Mockito.when(parametroAmbienteService.obtenerParametrosAmbientePorAplicacion(APLICACION_MOVIL)).thenReturn(parametros);
    }

    private ParametroAmbiente crearParametroAmbiente(final String nombreParametro, final String valor) {
        final ParametroAmbiente primerParametroFacturacion = new ParametroAmbiente();
        primerParametroFacturacion.setNombreParametro(nombreParametro);
        primerParametroFacturacion.setValor(valor);
        return primerParametroFacturacion;
    }

    @After
    public void after() {
        Mockito.reset(parametroAmbienteService);
    }

    @Test
    public void debeIterarLosNodosExistentes() {
        iteradorNodoBean.cargarNodos();
        Optional<Nodo> nodoOpcional = iteradorNodoBean.siguienteNodoPara(Sistema.FACTURACION);
        Assert.assertEquals(NODO_1, nodoOpcional.get());

        nodoOpcional = iteradorNodoBean.siguienteNodoPara(Sistema.FACTURACION);
        Assert.assertEquals(NODO_2, nodoOpcional.get());

        nodoOpcional = iteradorNodoBean.siguienteNodoPara(Sistema.FACTURACION);
        Assert.assertEquals(NODO_1, nodoOpcional.get());
    }

    @Test
    public void debeRetornarVacioCuandoNoHayNodos() {
        iteradorNodoBean.cargarNodos();
        Optional<Nodo> nodoOpcional = iteradorNodoBean.siguienteNodoPara(Sistema.MATRICULACION);
        Assert.assertFalse(nodoOpcional.isPresent());

        nodoOpcional = iteradorNodoBean.siguienteNodoPara(Sistema.MATRICULACION);
        Assert.assertFalse(nodoOpcional.isPresent());
    }

    @Test
    public void debeRetornarVacioCuandoParametrosAmbienteNoRetornoElementos() {
        Mockito.reset(parametroAmbienteService);
        Mockito.when(parametroAmbienteService.obtenerParametrosAmbientePorAplicacion(APLICACION_MOVIL)).thenReturn(new ArrayList<ParametroAmbiente>());

        iteradorNodoBean.cargarNodos();
        Optional<Nodo> nodoOpcional = iteradorNodoBean.siguienteNodoPara(Sistema.MATRICULACION);
        Assert.assertFalse(nodoOpcional.isPresent());

        nodoOpcional = iteradorNodoBean.siguienteNodoPara(Sistema.MATRICULACION);
        Assert.assertFalse(nodoOpcional.isPresent());
    }

}