package ec.gob.sri.movil.api.test.enumeracion;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import ec.gob.sri.movil.api.enumeracion.Estado;

public class TestEstado {

    @Test
    public void deberiaProbarEnumeracion() {
        assertEquals("ACT", Estado.ACT.getCODIGO());
        assertEquals("ACTIVO", Estado.ACT.getDESCRIPCION());
        assertEquals("INA", Estado.INA.getCODIGO());
        assertEquals("INACTIVO", Estado.INA.getDESCRIPCION());
    }

}
