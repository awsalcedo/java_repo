package ec.gob.sri.movil.core.service;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.mockito.Matchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import ec.gob.sri.deudafirme.model.DeudaRemision;
import ec.gob.sri.deudafirme.model.Item;
import ec.gov.sri.facturacion.exception.ServicioException;
import ec.gov.sri.renta.servicio.ServicioConsultasRentaRemote;
import ec.gov.sri.ruc.ejb.entity.RucContribuyenteValue;

public class DeudasFirmesBeanTest {

    @InjectMocks
    private DeudasFirmesBean deudasFirmesBean;
    @Mock
    private ServicioConsultasRentaRemote servicioConsultasRentaRemote;


    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void deberiaEjecutarExitosamenteObtenerDeudasFirmes() throws ServicioException {
        //Verifico servicio por Identificacion
        //Valido sin resultados
        assertNull(deudasFirmesBean.obtenerDeudasFirmesPorIdentificacion(null, null));
        assertNull(deudasFirmesBean.obtenerDeudasFirmesPorIdentificacion("", null));
        List<RucContribuyenteValue> rucContribuyentes = new ArrayList<>();
        rucContribuyentes.add(mock(RucContribuyenteValue.class));
        when(servicioConsultasRentaRemote.obtenerPorNumeroRucSociedades(anyString())).thenReturn(rucContribuyentes);
        when(servicioConsultasRentaRemote.obtenerPorNumeroRucNaturales(anyString())).thenReturn(rucContribuyentes);
        when(servicioConsultasRentaRemote.calcularDeudaRemision(anyString())).thenReturn(mock(DeudaRemision.class));
        //Valido con resultados
        assertNotNull(deudasFirmesBean.obtenerDeudasFirmesPorIdentificacion("", ""));
        assertNotNull(deudasFirmesBean.obtenerDeudasFirmesPorIdentificacion("", "N"));
        assertNotNull(deudasFirmesBean.obtenerDeudasFirmesPorIdentificacion("1102434584001", "N"));
        assertNull(deudasFirmesBean.obtenerDeudasFirmesPorIdentificacion("", "J"));
        Collection<Item> items = new ArrayList<>();
        Item item = mock(Item.class);
        when(item.getDeudaFirme()).thenReturn("10.00 USD");
        items.add(item);
        items.add(item);
        when(servicioConsultasRentaRemote.obtenerDeudaPorRuc(anyString())).thenReturn(items);
        assertNull(deudasFirmesBean.obtenerDeudasFirmesPorIdentificacion("0910339498", "J"));
        //Verifico servicio por denominacion
        //Valido sin resultados
        assertNull(deudasFirmesBean.obtenerDeudasFirmesPorDenominacion("", "J"));
        assertNull(deudasFirmesBean.obtenerDeudasFirmesPorDenominacion("", "N"));
        //Valido con resultados
        when(servicioConsultasRentaRemote.obtenerPorNombre(anyString())).thenReturn(rucContribuyentes);
        assertNotNull(deudasFirmesBean.obtenerDeudasFirmesPorDenominacion("", "N"));
        when(servicioConsultasRentaRemote.obtenerPorRazonSocialSociedades(anyString())).thenReturn(rucContribuyentes);
        assertNotNull(deudasFirmesBean.obtenerDeudasFirmesPorDenominacion("", "J"));
    }

}
