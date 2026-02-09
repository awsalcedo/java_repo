package ec.gob.sri.movil.api.test.general;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.junit.Test;

import ec.gob.sri.movil.api.general.DetalleError;
import ec.gob.sri.movil.api.general.EstadoConsulta;
import ec.gob.sri.movil.api.general.EstadoSistema;

public class TestGeneral {

    private static final String tmp = "get";

    @Test
    public void deberiaProbarGettersYSettersDetalleError() {
        DetalleError detalleError = new DetalleError();
        List<DetalleError> detallesError = new ArrayList<DetalleError>();
        detalleError.setCodigo(tmp);
        assertEquals(tmp, detalleError.getCodigo());
        detalleError.setMensaje(tmp);
        assertEquals(tmp, detalleError.getMensaje());
        detalleError.setDetalles(detallesError);
        assertEquals(detallesError, detalleError.getDetalles());
    }

    @Test
    public void deberiaProbarGettersYSettersEstadoConsulta() {
        EstadoConsulta estadoConsulta = new EstadoConsulta();
        estadoConsulta.setHabilitada(true);
        assertTrue(estadoConsulta.isHabilitada());
        estadoConsulta.setIdConsulta(tmp);
        assertEquals(tmp, estadoConsulta.getIdConsulta());
        estadoConsulta.setMensajeSecundario(tmp);
        assertEquals(tmp, estadoConsulta.getMensajeSecundario());
    }

    @Test
    public void deberiaProbarGettersYSettersEstadoSistema() {
        Date date = new Date();
        EstadoSistema estadoSistema = new EstadoSistema();
        List<EstadoConsulta> estadosConsultas = new ArrayList<EstadoConsulta>();
        estadoSistema.setEstadoConsultas(estadosConsultas);
        assertEquals(estadosConsultas, estadoSistema.getEstadoConsultas());
        estadoSistema.setFechaEstado(date);
        assertEquals(date, estadoSistema.getFechaEstado());
        estadoSistema.setFechaInfoAgencias(date);
        assertEquals(date, estadoSistema.getFechaInfoAgencias());
        estadoSistema.setHabilitado(true);
        assertTrue(estadoSistema.isHabilitado());
        estadoSistema.setMensajeDestacado(true);
        assertTrue(estadoSistema.isMensajeDestacado());
        estadoSistema.setMensajeGeneral(tmp);
        assertEquals(tmp, estadoSistema.getMensajeGeneral());
    }

}
