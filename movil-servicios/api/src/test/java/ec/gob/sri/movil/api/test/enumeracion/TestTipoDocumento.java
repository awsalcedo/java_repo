package ec.gob.sri.movil.api.test.enumeracion;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import ec.gob.sri.movil.api.enumeracion.TipoDocumento;

public class TestTipoDocumento {

    @Test
    public void deberiaProbarEnumeracion() {
        assertEquals(Integer.valueOf(1), TipoDocumento.FAC.getCODIGO());
        assertEquals(Integer.valueOf(2), TipoDocumento.NDV.getCODIGO());
        assertEquals(Integer.valueOf(3), TipoDocumento.LCB.getCODIGO());
        assertEquals(Integer.valueOf(4), TipoDocumento.NDC.getCODIGO());
        assertEquals(Integer.valueOf(5), TipoDocumento.NDD.getCODIGO());
        assertEquals(Integer.valueOf(6), TipoDocumento.GDR.getCODIGO());
        assertEquals(Integer.valueOf(7), TipoDocumento.CDR.getCODIGO());
        assertEquals(Integer.valueOf(8), TipoDocumento.BEP.getCODIGO());
        assertEquals(Integer.valueOf(294), TipoDocumento.LCM.getCODIGO());
    }
}
