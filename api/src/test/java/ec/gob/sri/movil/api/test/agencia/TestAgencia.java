package ec.gob.sri.movil.api.test.agencia;

import static org.junit.Assert.assertEquals;

import java.math.BigDecimal;

import org.junit.Test;

import ec.gob.sri.movil.api.agencia.Agencia;

public class TestAgencia {

    private static final String tmp = "get";

    @Test
    public void deberiaProbarGettersYSetters() {
        Agencia agencia = new Agencia();
        agencia.setIdentificador(tmp);
        assertEquals(tmp, agencia.getIdentificador());
        agencia.setCanton(tmp);
        assertEquals(tmp, agencia.getCanton());
        agencia.setDireccion(tmp);
        assertEquals(tmp, agencia.getDireccion());
        agencia.setLatitudMapa(BigDecimal.ZERO);
        assertEquals(BigDecimal.ZERO, agencia.getLatitudMapa());
        agencia.setLongitudMapa(BigDecimal.ZERO);
        assertEquals(BigDecimal.ZERO, agencia.getLongitudMapa());
        agencia.setNombre(tmp);
        assertEquals(tmp, agencia.getNombre());
        agencia.setProvincia(tmp);
        assertEquals(tmp, agencia.getProvincia());
        agencia.setTelefonos(tmp);
        assertEquals(tmp, agencia.getTelefonos());
        agencia.setProvinciaMapa(tmp);
        assertEquals(tmp, agencia.getProvinciaMapa());
        agencia.setHorarioAtencion(tmp);
        assertEquals(tmp, agencia.getHorarioAtencion());
        agencia.setIslaWeb(tmp);
        assertEquals(tmp,agencia.getIslaWeb());
        agencia.setCodigoPostal(tmp);
        assertEquals(tmp, agencia.getCodigoPostal());
    }

}
