package ec.gob.sri.movil.api.test.renta;

import static org.junit.Assert.assertEquals;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.junit.Test;

import ec.gob.sri.movil.api.comun.Tributario;
import ec.gob.sri.movil.api.renta.ImpuestoRenta;
import ec.gob.sri.movil.api.renta.InfoImpuesto;

public class TestRenta {

    private static final String tmp = "get";

    private static final Short val = 1;

    private static final BigDecimal valor = BigDecimal.ZERO;

    private static final Tributario contribuyente = new Tributario();

    private static final List<ImpuestoRenta> impuestos = new ArrayList<ImpuestoRenta>();

    @Test
    public void deberiaProbarObjetosRenta() {
        //Objeto ImpuetoRenta
        ImpuestoRenta impuestoRenta = new ImpuestoRenta();
        impuestoRenta.setAnio(val);
        assertEquals(val, impuestoRenta.getAnio());
        impuestoRenta.setFormulario(tmp);
        assertEquals(tmp, impuestoRenta.getFormulario());
        impuestoRenta.setMontoRenta(valor);
        assertEquals(valor, impuestoRenta.getMontoRenta());
        impuestoRenta.setMontoSalidaDivisas(valor);
        assertEquals(valor, impuestoRenta.getMontoSalidaDivisas());
        impuestoRenta.setTipoDeclaracion(tmp);
        assertEquals(tmp, impuestoRenta.getTipoDeclaracion());
        impuestoRenta.setMensaje(tmp);
        assertEquals(tmp, impuestoRenta.getMensaje());

        //Objeto InfoImpuesto
        InfoImpuesto infoImpuesto = new InfoImpuesto();
        infoImpuesto.setContribuyente(contribuyente);
        assertEquals(contribuyente, infoImpuesto.getContribuyente());
        infoImpuesto.setImpuestos(impuestos);
        assertEquals(impuestos, infoImpuesto.getImpuestos());
    }

}
