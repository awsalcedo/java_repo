package ec.gob.sri.movil.core.util;

import org.junit.Test;

import java.util.Arrays;

import static org.junit.Assert.assertEquals;

/**
 * Created by vovm010815 on 28/04/2016.
 */
public class CoutaTurnosUtilTest {

    @Test
    public void comprobarConversion(){
        String cadenaArray = "9,10,11,15";
        Integer[] resultadoEsperado = {9,10,11,15};
        Integer[] resultado;

        resultado = CoutaTurnosUtil.convertirTextoEnArrayEntera(cadenaArray,",");
        assertEquals(Arrays.equals(resultado, resultadoEsperado),true);

    }
}
