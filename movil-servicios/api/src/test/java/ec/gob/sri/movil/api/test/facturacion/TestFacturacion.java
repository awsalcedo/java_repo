package ec.gob.sri.movil.api.test.facturacion;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.junit.Test;

import ec.gob.sri.movil.api.comun.Tributario;
import ec.gob.sri.movil.api.facturacion.Documento;
import ec.gob.sri.movil.api.facturacion.EstadoTributario;
import ec.gob.sri.movil.api.facturacion.InfoDocumento;
import ec.gob.sri.movil.api.facturacion.Obligacion;

public class TestFacturacion {

    private static final String tmp = "get";

    private static final Date date = new Date();

    private static final List<Obligacion> obligaciones = new ArrayList<Obligacion>();

    private static final List<String> periodos = new ArrayList<String>();

    @Test
    public void deberiaProbarObjetosFacturacion() {
        Tributario contribuyente = new Tributario();
        List<Documento> documentos = new ArrayList<Documento>();
        //Objeto EstadoTributario
        EstadoTributario estadoTributario = new EstadoTributario();
        estadoTributario.setClaseContribuyente(tmp);
        assertEquals(tmp, estadoTributario.getClaseContribuyente());
        estadoTributario.setDescripcion(tmp);
        assertEquals(tmp, estadoTributario.getDescripcion());
        estadoTributario.setObligacionesPendientes(obligaciones);
        assertEquals(obligaciones, estadoTributario.getObligacionesPendientes());
        estadoTributario.setPlazoVigenciaDoc(tmp);
        assertEquals(tmp, estadoTributario.getPlazoVigenciaDoc());
        estadoTributario.setRazonSocial(tmp);
        assertEquals(tmp, estadoTributario.getRazonSocial());
        estadoTributario.setRuc(tmp);
        assertEquals(tmp, estadoTributario.getRuc());
        //Objeto InfoDocumento
        InfoDocumento infoDocumento = new InfoDocumento();
        infoDocumento.setCodigoImprenta(tmp);
        assertEquals(tmp, infoDocumento.getCodigoImprenta());
        infoDocumento.setContribuyente(contribuyente);
        assertEquals(contribuyente, infoDocumento.getContribuyente());
        infoDocumento.setDireccionEstablecimiento(tmp);
        assertEquals(tmp, infoDocumento.getDireccionEstablecimiento());
        infoDocumento.setEstado(tmp);
        assertEquals(tmp, infoDocumento.getEstado());
        infoDocumento.setFechaCaducidad(date);
        assertEquals(date, infoDocumento.getFechaCaducidad());
        infoDocumento.setNegociable(true);
        assertTrue(infoDocumento.getNegociable());
        infoDocumento.setDocumentosTemporales(documentos);
        assertEquals(documentos, infoDocumento.getDocumentosTemporales());
        infoDocumento.setDocumentosFerias(documentos);
        assertEquals(documentos, infoDocumento.getDocumentosFerias());
        //Objeto Obligacion
        Obligacion obligacion = new Obligacion();
        obligacion.setDescripcion(tmp);
        assertEquals(tmp, obligacion.getDescripcion());
        obligacion.setPeriodos(periodos);
        assertEquals(periodos, obligacion.getPeriodos());
        //Objeto Documento
        Documento documento = new Documento();
        documento.setFechaIncio(date);
        assertEquals(date, documento.getFechaIncio());
        documento.setFechaValidez(date);
        assertEquals(date, documento.getFechaValidez());
        documento.setLugarEvento(tmp);
        assertEquals(tmp, documento.getLugarEvento());
        documento.setNombreDocumento(tmp);
        assertEquals(tmp, documento.getNombreDocumento());
        documento.setSerie(tmp);
        assertEquals(tmp, documento.getSerie());
        documento.setMotivos(periodos);
        assertEquals(periodos, documento.getMotivos());
    }

}
