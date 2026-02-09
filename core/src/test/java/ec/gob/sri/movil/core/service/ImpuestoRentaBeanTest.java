package ec.gob.sri.movil.core.test.service;

import ec.gob.sri.movil.core.service.ImpuestoRentaBean;
import ec.gov.sri.facturacion.exception.ServicioException;
import ec.gov.sri.renta.modelo.RentaJuridicos;
import ec.gov.sri.renta.modelo.RentaNaturalesAnexos;
import ec.gov.sri.renta.servicio.ServicioConsultasRentaRemote;
import ec.gov.sri.ruc.ejb.entity.RucContribuyenteValue;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.mockito.Matchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class ImpuestoRentaBeanTest {

    @InjectMocks
    private ImpuestoRentaBean impuestoRentaBean;
    @Mock
    private ServicioConsultasRentaRemote servicioConsultasRentaRemote;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void deberiaEjecutarExitosamenteObtenerContribuyentes() throws ServicioException {
        assertNull(impuestoRentaBean.obtenerContribuyentes(null, null));
        assertNull(impuestoRentaBean.obtenerContribuyentes("", null));
        //Sin retorno de contribuyentes
        assertNull(impuestoRentaBean.obtenerContribuyentes(null, ""));
        assertNull(impuestoRentaBean.obtenerContribuyentes("", ""));
        //Con retorno de contribuyentes
        List<RucContribuyenteValue> rucContribuyentes = new ArrayList<RucContribuyenteValue>();
        rucContribuyentes.add(mock(RucContribuyenteValue.class));
        when(servicioConsultasRentaRemote.obtenerPorNombre(anyString())).thenReturn(rucContribuyentes);
        assertNotNull(impuestoRentaBean.obtenerContribuyentes("", null));
        when(servicioConsultasRentaRemote.obtenerPorRazonSocialSociedades(anyString())).thenReturn(rucContribuyentes);
        assertNotNull(impuestoRentaBean.obtenerContribuyentes(null, ""));
    }

    @Test
    public void deberiaEjecutarExitosamenteObtenerImpuestoRenta() throws ServicioException {
        assertNull(impuestoRentaBean.obtenerImpuestoRenta(null, null, null));
        assertNull(impuestoRentaBean.obtenerImpuestoRenta(null, "", null));
        assertNull(impuestoRentaBean.obtenerImpuestoRenta("", null, null));
        assertNull(impuestoRentaBean.obtenerImpuestoRenta(null, null, ""));
        assertNull(impuestoRentaBean.obtenerImpuestoRenta(null, "", ""));
        assertNull(impuestoRentaBean.obtenerImpuestoRenta("", null, ""));
        assertNull(impuestoRentaBean.obtenerImpuestoRenta("", "", null));
        assertNull(impuestoRentaBean.obtenerImpuestoRenta("", "", ""));
        //Con retorno de contribuyente natural
        List<RucContribuyenteValue> rucContribuyentes = new ArrayList<RucContribuyenteValue>();
        RucContribuyenteValue rucContribuyenteValue = mock(RucContribuyenteValue.class);
        rucContribuyentes.add(rucContribuyenteValue);
        when(servicioConsultasRentaRemote.obtenerPorNumeroRucNaturales(anyString())).thenReturn(rucContribuyentes);
        assertNotNull(impuestoRentaBean.obtenerImpuestoRenta("1234567890001", "R", "N"));
        //Caso con data erronea
        assertNull(impuestoRentaBean.obtenerImpuestoRenta("", "R", "M"));
        //Caso sin contribuyentes
        assertNull(impuestoRentaBean.obtenerImpuestoRenta("", "R", "J"));
        //Con retorno de contribuyente juridico
        List<RentaJuridicos> rentaJuridicos = new ArrayList<RentaJuridicos>();
        RentaJuridicos rentaJuridico = new RentaJuridicos();
        rentaJuridico.setAnioFiscal(2012);
        rentaJuridico.setImpuestoCausado(new BigDecimal(-1));
        rentaJuridicos.add(rentaJuridico);
        rentaJuridico = new RentaJuridicos();
        rentaJuridico.setAnioFiscal(2013);
        rentaJuridico.setImpuestoCausado(new BigDecimal(2));
        rentaJuridicos.add(rentaJuridico);
        rentaJuridicos.add(mock(RentaJuridicos.class));
        when(servicioConsultasRentaRemote.obtenerPorNumeroRucSociedades(anyString())).thenReturn(rucContribuyentes);
        when(servicioConsultasRentaRemote.obtenerPorRuc(anyString(), anyString())).thenReturn(rentaJuridicos);
        assertNull(impuestoRentaBean.obtenerImpuestoRenta("", "R", "J"));
        assertNotNull(impuestoRentaBean.obtenerImpuestoRenta("1234567890001", "R", "J"));
        when(servicioConsultasRentaRemote.obtenerPorIdentificacion(anyString())).thenReturn(rucContribuyentes);
        when(rucContribuyenteValue.getNumeroRuc()).thenReturn("1111111111111");
        assertNotNull(impuestoRentaBean.obtenerImpuestoRenta("1234567890001", "R", "J"));
        List<RentaNaturalesAnexos> rentaNaturales = new ArrayList<RentaNaturalesAnexos>();
        RentaNaturalesAnexos rentaNatural = new RentaNaturalesAnexos();
        rentaNatural.setExisteRenta(true);
        rentaNatural.setExisteDivisa(true);
        rentaNatural.setExisteAnexo(true);
        rentaNatural.setAnioFiscal(2010);
        rentaNaturales.add(rentaNatural);
        rentaNatural = new RentaNaturalesAnexos();
        rentaNatural.setExisteRenta(false);
        rentaNatural.setExisteDivisa(true);
        rentaNatural.setExisteAnexo(false);
        rentaNatural.setAnioFiscal(2011);
        rentaNaturales.add(rentaNatural);
        when(servicioConsultasRentaRemote.obtenerPorIdentificacion(anyString(), anyString())).thenReturn(rentaNaturales);
        assertNotNull(impuestoRentaBean.obtenerImpuestoRenta("1111111111114", "R", "N"));
        when(rucContribuyenteValue.getNumeroRuc()).thenReturn("1111111111");
        assertNotNull(impuestoRentaBean.obtenerImpuestoRenta("", "C", "N"));
        assertNotNull(impuestoRentaBean.obtenerImpuestoRenta("0908813512", "C", "N"));
        when(rucContribuyenteValue.getNumeroRuc()).thenReturn("ASXJA348239");
        assertNotNull(impuestoRentaBean.obtenerImpuestoRenta("", "P", "N"));
    }
}
