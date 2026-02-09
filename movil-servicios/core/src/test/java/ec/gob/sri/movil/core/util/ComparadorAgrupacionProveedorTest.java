package ec.gob.sri.movil.core.util;

import ec.gob.sri.movil.api.comprobantes.AgrupacionProveedor;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

/**
 * Created by vovm010815 on 28/04/2016.
 */
public class ComparadorAgrupacionProveedorTest {

    @Test
    public void debeCompararAgrupacion() {
        AgrupacionProveedor a1;
        AgrupacionProveedor a2;
        ComparadorAgrupacionProveedor comparador;

        a1  = new AgrupacionProveedor("A");
        a2  = new AgrupacionProveedor("B");
        comparador = new ComparadorAgrupacionProveedor();

        int resultadoComparacion = comparador.compare(a1,a2);
        int resultadoComparacionInversa = comparador.compare(a2,a1);
        assertEquals(resultadoComparacion, -1);
        assertEquals(resultadoComparacionInversa, 1);
        
    }
}
