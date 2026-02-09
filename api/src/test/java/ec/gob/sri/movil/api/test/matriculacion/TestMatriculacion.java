package ec.gob.sri.movil.api.test.matriculacion;

import static org.junit.Assert.assertEquals;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.junit.Test;

import ec.gob.sri.movil.api.comun.Rubro;
import ec.gob.sri.movil.api.matriculacion.Deuda;
import ec.gob.sri.movil.api.matriculacion.Matricula;
import ec.gob.sri.movil.api.matriculacion.Vehiculo;

public class TestMatriculacion {

    private static final String tmp = "get";

    private static final Short val = 1;

    private static final Float val2 = 1F;

    private static final Date date = new Date();

    private static final List<Deuda> deudas = new ArrayList<Deuda>();

    private static final List<Rubro> rubros = new ArrayList<Rubro>();

    @Test
    public void deberiaProbarObjetosMatriculacion() {
        //Objeto Matricula
        Matricula matricula = new Matricula();
        matricula.setCantonMatricula(tmp);
        assertEquals(tmp, matricula.getCantonMatricula());
        matricula.setFechaCaducidadMatricula(date);
        assertEquals(date, matricula.getFechaCaducidadMatricula());
        matricula.setFechaUltimaMatricula(date);
        assertEquals(date, matricula.getFechaUltimaMatricula());
        //Objeto Vehiculo
        Vehiculo vehiculo = new Vehiculo();
        vehiculo.setAnioModelo(val);
        assertEquals(val, vehiculo.getAnioModelo());
        vehiculo.setAnioUltimoPago(val);
        assertEquals(val, vehiculo.getAnioUltimoPago());
        vehiculo.setCilindraje(val2);
        assertEquals(val2, vehiculo.getCilindraje());
        vehiculo.setClase(tmp);
        assertEquals(tmp, vehiculo.getClase());
        vehiculo.setInformacion(tmp);
        assertEquals(tmp, vehiculo.getInformacion());
        vehiculo.setFechaCompra(date);
        assertEquals(date, vehiculo.getFechaCompra());
        vehiculo.setFechaRevision(date);
        assertEquals(date, vehiculo.getFechaRevision());
        vehiculo.setMarca(tmp);
        assertEquals(tmp, vehiculo.getMarca());
        vehiculo.setModelo(tmp);
        assertEquals(tmp, vehiculo.getModelo());
        vehiculo.setPaisFabricacion(tmp);
        assertEquals(tmp, vehiculo.getPaisFabricacion());
        vehiculo.setPlaca(tmp);
        assertEquals(tmp, vehiculo.getPlaca());
        vehiculo.setCamvCpn(tmp);
        assertEquals(tmp, vehiculo.getCamvCpn());
        vehiculo.setServicio(tmp);
        assertEquals(tmp, vehiculo.getServicio());
        vehiculo.setTipoUso(tmp);
        assertEquals(tmp, vehiculo.getTipoUso());
        vehiculo.setDeudas(deudas);
        assertEquals(deudas, vehiculo.getDeudas());
        vehiculo.setTotal(BigDecimal.ZERO);
        assertEquals(BigDecimal.ZERO, vehiculo.getTotal());
        //Objeto Deuda
        Deuda deuda = new Deuda();
        deuda.setDescripcion(tmp);
        assertEquals(tmp, deuda.getDescripcion());
        deuda.setRubros(rubros);
        assertEquals(rubros, deuda.getRubros());
    }

}
