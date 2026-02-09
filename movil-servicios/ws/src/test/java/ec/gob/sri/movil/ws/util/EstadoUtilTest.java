package ec.gob.sri.movil.ws.util;

import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.MockitoAnnotations;

import static org.hamcrest.CoreMatchers.is;
import static org.junit.Assert.*;

public class EstadoUtilTest {

    private static final String[] FUNCIONALIDADES_PREXISTENTES = {"DF001", "ET001", "IR001", "MV001", "VD001"};

    @InjectMocks
    private EstadoUtil estadoUtil;

    @Before
    public void setUp() throws Exception {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void debeRetornarFalsoCuandoLaFuncionalidadNoEsNueva() {
        for (String funcionalidadPrexistente : FUNCIONALIDADES_PREXISTENTES) {
            final boolean esNueva = estadoUtil.esFuncionalidadNueva(funcionalidadPrexistente);
            assertThat(esNueva, is(false));
        }
    }

    @Test
    public void debeRetornarVerdaderoCuandoLaFuncionalidadEsNueva() {
        final boolean esNueva = estadoUtil.esFuncionalidadNueva("XY001");
        assertThat(esNueva, is(true));
    }
}