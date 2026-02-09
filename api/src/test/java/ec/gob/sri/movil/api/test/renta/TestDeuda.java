package ec.gob.sri.movil.api.test.renta;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import ec.gob.sri.movil.api.comun.Rubro;
import ec.gob.sri.movil.api.comun.Tributario;
import ec.gob.sri.movil.api.renta.InfoDeuda;

public class TestDeuda {

    private static final Tributario contribuyente = new Tributario();

    private static final Rubro rubro = new Rubro();

    @Test
    public void deberiaProbarObjetosDeuda() {
        //Objeto InfoDeuda
        InfoDeuda infoDeuda = new InfoDeuda();
        infoDeuda.setContribuyente(contribuyente);
        assertEquals(contribuyente, infoDeuda.getContribuyente());
        infoDeuda.setDeuda(rubro);
        assertEquals(rubro, infoDeuda.getDeuda());
        infoDeuda.setImpugnacion(rubro);
        assertEquals(rubro, infoDeuda.getImpugnacion());
    }

}
