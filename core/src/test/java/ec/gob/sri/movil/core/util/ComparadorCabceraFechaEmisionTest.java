package ec.gob.sri.movil.core.util;

import static org.junit.Assert.assertEquals;

import org.joda.time.DateTime;
import org.junit.Test;

import ec.gob.sri.movil.api.comprobantes.ComprobanteRecibidoCabecera;

/**
 * Created by vovm010815 on 28/04/2016.
 */
public class ComparadorCabceraFechaEmisionTest {

    private ComprobanteRecibidoCabecera recibidoHoy, recibidoAyer;

    @Test
    public void debeCompararFechaEmision(){
        DateTime hoy = DateTime.now();
        DateTime ayer = DateTime.now().minusDays(1);

        ComparadorCabceraFechaEmision comparador = new ComparadorCabceraFechaEmision();
        ComparadorCabceraFechaEmision comparadorInverso = new ComparadorCabceraFechaEmision(true);

        recibidoHoy = new ComprobanteRecibidoCabecera("11", "12", hoy.toDate(),"001",
                "Factura",4 ,1L);

        recibidoAyer = new ComprobanteRecibidoCabecera("10", "11", ayer.toDate(),"001",
                "Factura",4 ,2L);

         int resultadoUno = comparador.compare(recibidoHoy,recibidoAyer);
         int resultadoDos = comparadorInverso.compare(recibidoHoy,recibidoAyer);

        assertEquals(resultadoUno,1);
        assertEquals(resultadoDos,-1);


        }

    }

