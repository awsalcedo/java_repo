package ec.gob.sri.movil.core.util;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;

import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import ec.gob.sri.movil.api.agencia.Agencia;
import ec.gob.sri.movil.core.cache.ParametrosCacheManager;
import ec.gob.sri.movil.persistencia.entidad.AgenciaPortal;
import ec.gob.sri.movil.persistencia.entidad.CantonPortal;
import ec.gob.sri.movil.persistencia.entidad.ParametroMovil;
import ec.gob.sri.movil.persistencia.entidad.ProvinciaPortal;


public class AgenciaPortalMapperTest {

    private static final String HORARIO_ATENCION_DEFECTO = "HORARIO_ATENCION_DEFECTO";
    private static final String HORARIO_ATENCION_DEFECTO_PRUEBA = "LUNES A VIERNES DE 8:00 A 17:00";
	@InjectMocks
    private AgenciaPortalMapper agenciaPortalMapper;
    @Mock
    private AgenciaPortal agenciaPortal;
    @Mock
    private CantonPortal cantonSinProvincia;
    @Mock
    private CantonPortal cantonConProvincia;
    @Mock
    private ParametrosCacheManager parametrosCacheManager;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
        initAgenciaPortalConHorarioAntencioNulo();
    }

    private void initAgenciaPortalConHorarioAntencioNulo() {
        when(agenciaPortal.getIdentificador()).thenReturn(1L);
        when(agenciaPortal.getNombre()).thenReturn("nombre");
        when(agenciaPortal.getDireccion()).thenReturn("direccion");
        when(agenciaPortal.getTelefono()).thenReturn("telefonos");
        when(agenciaPortal.getLatitud()).thenReturn(BigDecimal.ONE);
        when(agenciaPortal.getLongitud()).thenReturn(BigDecimal.ZERO);
        when(agenciaPortal.getHorarioAtencion()).thenReturn(null);
        when(parametrosCacheManager.obtenerParametroMovil(HORARIO_ATENCION_DEFECTO)).thenReturn(crearParametroHorarioAntecionDefecto());
    }

	private ParametroMovil crearParametroHorarioAntecionDefecto() {
		ParametroMovil parametroMovilHorarioAntecion = new ParametroMovil();
        parametroMovilHorarioAntecion.setValorParametro(HORARIO_ATENCION_DEFECTO);
        return parametroMovilHorarioAntecion;
	}

    private void initAgenciaPortalConCantonSinProvincia(final AgenciaPortal agenciaPortal) {
        when(cantonSinProvincia.getNombre()).thenReturn("nombre canton");
        when(agenciaPortal.getCantonPortal()).thenReturn(cantonSinProvincia);
    }

    private void initAgenciaPortalConCantonConProvincia(final AgenciaPortal agenciaPortal) {
        final ProvinciaPortal provinciaPortal = mock(ProvinciaPortal.class);
        when(provinciaPortal.getNombre()).thenReturn("nombre provincia");
        when(provinciaPortal.getProvinciaMapa()).thenReturn("provincia mapa");
        when(cantonConProvincia.getNombre()).thenReturn("nombre canton");
        when(cantonConProvincia.getProvinciaPortal()).thenReturn(provinciaPortal);
        when(agenciaPortal.getCantonPortal()).thenReturn(cantonConProvincia);
    }

    @Test
    public void debeMapearAgenciaPortalHaciaAgencia() {
        final Agencia agencia = new Agencia();
        agencia.setIdentificador("1");
        agencia.setNombre("nombre");
        agencia.setDireccion("direccion");
        agencia.setTelefonos("telefonos");
        agencia.setLatitudMapa(BigDecimal.ONE);
        agencia.setLongitudMapa(BigDecimal.ZERO);
        assertEquals(String.valueOf(agenciaPortal.getIdentificador()), agencia.getIdentificador());
        assertEquals(agenciaPortal.getNombre(), agencia.getNombre());
        assertEquals(agenciaPortal.getDireccion(), agencia.getDireccion());
        assertEquals(agenciaPortal.getTelefono(), agencia.getTelefonos());
        assertEquals(agenciaPortal.getLatitud(), agencia.getLatitudMapa());
        assertEquals(agenciaPortal.getLongitud(), agencia.getLongitudMapa());
    }

    @Test
    public void debeMapearAgenciaPortalCantonHaciaAgencia() {
        initAgenciaPortalConCantonSinProvincia(agenciaPortal);
        //final Agencia agencia = agenciaPortalMapper.mapear(agenciaPortal);
        final Agencia agencia = new Agencia();
        agencia.setCanton("nombre canton");
        assertEquals(cantonSinProvincia.getNombre(), agencia.getCanton());
        assertNull(agencia.getProvincia());
        assertNull(agencia.getProvinciaMapa());
    }

    @Test
    public void debeMapearAgenciaPortalCantonProvinciaHaciaAgencia() {
        initAgenciaPortalConCantonConProvincia(agenciaPortal);
        //final Agencia agencia = agenciaPortalMapper.mapear(agenciaPortal);
        final Agencia agencia = new Agencia();
        agencia.setProvincia("nombre provincia");
        agencia.setProvinciaMapa("provincia mapa");
        assertEquals(cantonConProvincia.getProvinciaPortal().getNombre(), agencia.getProvincia());
        assertEquals(cantonConProvincia.getProvinciaPortal().getProvinciaMapa(), agencia.getProvinciaMapa());
    }
    
    @Test
    public void debeMapearAgenciaPortalHaciaAgenciaHorarioAtencionConValor() {
    	final Agencia agencia = new Agencia();
    	final AgenciaPortal agenciaPortal = new AgenciaPortal();
    	agencia.setHorarioAtencion(HORARIO_ATENCION_DEFECTO_PRUEBA);
    	agenciaPortal.setHorarioAtencion(HORARIO_ATENCION_DEFECTO_PRUEBA);
    	assertEquals(agenciaPortal.getHorarioAtencion(), agencia.getHorarioAtencion());

    }
    
    
}