package ec.gob.sri.movil.api.test.comun;

import ec.gob.sri.movil.api.comun.Imagen;
import ec.gob.sri.movil.api.comun.Rubro;
import ec.gob.sri.movil.api.comun.Tributario;
import org.junit.Test;

import java.math.BigDecimal;
import java.util.Date;

import static org.hamcrest.CoreMatchers.is;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThat;

public class TestComun {

    private static final String tmp = "get";

    private static final String val = "1";

    private static final Date date = new Date();

    private static final byte[] image = new byte[]{(byte) 0xe0, 0x4f, (byte) 0xd0,
            0x20, (byte) 0xea, 0x3a, 0x69, 0x10, (byte) 0xa2, (byte) 0xd8, 0x08, 0x00, 0x2b,
            0x30, 0x30, (byte) 0x9d};

    @Test
    public void deberiaProbarObjetoContribuyente() {
        //Objeto Contribuyente
        Tributario contribuyente = new Tributario();
        contribuyente.setResolucion(val);
        assertEquals(val, contribuyente.getResolucion());
        contribuyente.setClase(tmp);
        assertEquals(tmp, contribuyente.getClase());
        contribuyente.setDenominacion(tmp);
        assertEquals(tmp, contribuyente.getDenominacion());
        contribuyente.setDireccionMatriz(tmp);
        assertEquals(tmp, contribuyente.getDireccionMatriz());
        contribuyente.setFechaInformacion(date);
        assertEquals(date, contribuyente.getFechaInformacion());
        contribuyente.setIdentificacion(tmp);
        assertEquals(tmp, contribuyente.getIdentificacion());
        contribuyente.setNombreComercial(tmp);
        assertEquals(tmp, contribuyente.getNombreComercial());
        contribuyente.setTipo(tmp);
        assertEquals(tmp, contribuyente.getTipo());
        contribuyente.setMensaje(tmp);
        assertEquals(tmp, contribuyente.getMensaje());
        contribuyente.setTipoIdentificacion(tmp);
        assertEquals(tmp, contribuyente.getTipoIdentificacion());
        contribuyente.setEstado(tmp);
        assertEquals(tmp, contribuyente.getEstado());
    }

    @Test
    public void deberiaProbarObjetoRubro() {
        //Objeto Rubro
        Rubro rubro = new Rubro();
        rubro.setDescripcion(tmp);
        assertEquals(tmp, rubro.getDescripcion());
        rubro.setValor(BigDecimal.ZERO);
        assertEquals(BigDecimal.ZERO, rubro.getValor());
    }

    @Test
    public void deberiaProbarImagen() {
        //Objeto Imagen
        Imagen imagen = new Imagen(tmp, image, image);
        assertThat(imagen.getContentType(), is(tmp));
        assertThat(imagen.getPhoto(), is(image));
    }

}
