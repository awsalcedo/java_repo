package ec.gob.sri.movil.api.tramites;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.Date;

public class TramitePublicoTest {

    private static final String NUMERO_TRAMITE = "001";
    private static final Date FECHA_INGRESO = new Date();
    private static final String DESCRIPCION = "Descripcion";
    private static final String DETALLE = "Detalle";
    private static final Date FECHA_CORTE = new Date();

    private TramitePublico tramitePublico;

    @Before
    public void init() {
        tramitePublico = new TramitePublico(NUMERO_TRAMITE, FECHA_INGRESO, DESCRIPCION, DETALLE, FECHA_CORTE);
    }

    @Test
    public void debeRetornarLosValoresDeLasPropiedadesAsignadosPorElContructor() {
        Assert.assertEquals(NUMERO_TRAMITE, tramitePublico.getNumeroTramite());
        Assert.assertEquals(FECHA_INGRESO, tramitePublico.getFechaIngreso());
        Assert.assertEquals(DESCRIPCION, tramitePublico.getEstado());
        Assert.assertEquals(DETALLE, tramitePublico.getDetalle());
        Assert.assertEquals(FECHA_CORTE, tramitePublico.getFechaCorte());
    }
}
