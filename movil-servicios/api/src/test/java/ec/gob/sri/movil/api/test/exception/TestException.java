package ec.gob.sri.movil.api.test.exception;

import static org.junit.Assert.assertNotNull;

import org.junit.Test;

import ec.gob.sri.movil.api.excepcion.NoResultadosException;

public class TestException {

    private static final String tmp = "get";

    @Test
    public void deberiaArrojarExcepcion() {
        NoResultadosException exception = new NoResultadosException(tmp);
        assertNotNull(exception);
        exception = new NoResultadosException(tmp, new Exception());
        assertNotNull(exception);
    }
}
