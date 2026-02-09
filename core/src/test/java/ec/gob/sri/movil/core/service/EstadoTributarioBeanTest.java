package ec.gob.sri.movil.core.service;

import ec.gob.sri.movil.api.facturacion.EstadoTributario;
import ec.gob.sri.movil.api.facturacion.Obligacion;
import ec.gov.sri.facturacion.comun.model.Contribuyente;
import ec.gov.sri.facturacion.comun.model.MotivoListaBlanca;
import ec.gov.sri.facturacion.comun.servicio.ServicioConsultas;
import ec.gov.sri.facturacion.comun.servicio.ServicioContribuyente;
import ec.gov.sri.facturacion.exception.ServicioException;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static ec.gov.sri.facturacion.util.global.Constantes.OBLIGACIONES_PENDIENTES;

public class EstadoTributarioBeanTest {

    private static final String RUC = "1800000001001";
    private static final String RAZON_SOCIAL = "razon social";
    private static final String VALIDEZ_AUTORIZACION = "validez autorizacion";
    private static final String NOMBRE_CLASE_CONTRIBUYENTE = "nombre clase contribuyente";
    private static final String MOTIVO_A = "Motivo A";
    private static final String MOTIVO_B = "Motivo B";
    private static final String PERIODO_2000 = "2000";
    private static final String PERIODO_2005 = "2005";
    private static final String PERIODO_2010 = "2010";

    @InjectMocks
    private EstadoTributarioBean estadoTributarioBean;

    @Mock
    private ServicioContribuyente servicioContribuyente;
    @Mock
    private ServicioConsultas servicioConsultas;
    @Mock
    private Contribuyente contribuyente;
    @Mock
    private MotivoListaBlanca motivoListaBlanca2000;
    @Mock
    private MotivoListaBlanca motivoListaBlanca2005;
    @Mock
    private MotivoListaBlanca motivoListaBlanca2010;

    @Before
    public void init() throws ServicioException {
        MockitoAnnotations.initMocks(this);
        inicializarContribuyente();
        inicializarMotivos();
        Mockito.when(servicioContribuyente.obtenerDatosContribuyente(RUC)).thenReturn(contribuyente);
        Mockito.when(servicioConsultas.consultarMotivosNoListaBlanca(RUC)).thenReturn(null);
    }

    private void inicializarContribuyente() {
        Mockito.when(contribuyente.getRazonSocial()).thenReturn(RAZON_SOCIAL);
        Mockito.when(contribuyente.getValidezAutorizacion()).thenReturn(VALIDEZ_AUTORIZACION);
        Mockito.when(contribuyente.getNombreClaseContribuyente()).thenReturn(NOMBRE_CLASE_CONTRIBUYENTE);
    }

    private void inicializarMotivos() {
        Mockito.when(motivoListaBlanca2000.getMensaje()).thenReturn(MOTIVO_A);
        Mockito.when(motivoListaBlanca2000.getPeriodo()).thenReturn(PERIODO_2000);
        Mockito.when(motivoListaBlanca2005.getMensaje()).thenReturn(MOTIVO_B);
        Mockito.when(motivoListaBlanca2005.getPeriodo()).thenReturn(PERIODO_2005);
        Mockito.when(motivoListaBlanca2010.getMensaje()).thenReturn(MOTIVO_A);
        Mockito.when(motivoListaBlanca2010.getPeriodo()).thenReturn(PERIODO_2010);
    }

    @Test
    public void debeRetornarElEstadoTributarioConLosDatosDelContribuyente() {
        final EstadoTributario estadoTributario = estadoTributarioBean.obtenerEstadoTributario(RUC);
        Assert.assertEquals(RUC, estadoTributario.getRuc());
        Assert.assertEquals(contribuyente.getRazonSocial(), estadoTributario.getRazonSocial());
        Assert.assertEquals(contribuyente.getValidezAutorizacion(), estadoTributario.getPlazoVigenciaDoc());
        Assert.assertEquals(contribuyente.getNombreClaseContribuyente(), estadoTributario.getClaseContribuyente());
    }

    @Test
    public void debeRetornarElEstadoTributarioDeListaBlanca() {
        Mockito.when(contribuyente.getListaBlanca()).thenReturn("SI");
        final EstadoTributario estadoTributario = estadoTributarioBean.obtenerEstadoTributario(RUC);
        Assert.assertEquals("AL DIA EN SUS OBLIGACIONES", estadoTributario.getDescripcion());
    }

    @Test
    public void debeRetornarElEstadoTributarioDeContribuyenteConObligacionesPendientes() {
        Mockito.when(contribuyente.getEstadoContribuyenteNoActivo()).thenReturn(null);
        final EstadoTributario estadoTributario = estadoTributarioBean.obtenerEstadoTributario(RUC);
        Assert.assertEquals("OBLIGACIONES PENDIENTES", estadoTributario.getDescripcion());
    }

    @Test
    public void debeRetornarLosMotivosDeContribuyenteConObligacionesPendientes() {
        Mockito.when(contribuyente.getEstadoContribuyenteNoActivo()).thenReturn(OBLIGACIONES_PENDIENTES);
        Mockito.reset(servicioConsultas);
        Mockito.when(servicioConsultas.consultarMotivosNoListaBlanca(RUC)).thenReturn(Arrays.asList(
                motivoListaBlanca2000, motivoListaBlanca2005, motivoListaBlanca2010));
        final EstadoTributario estadoTributario = estadoTributarioBean.obtenerEstadoTributario(RUC);
        validarMotivosNoListaBlanca(estadoTributario);
    }

    @Test
    public void debeRetornarElEstadoTributarioDeContribuyenteNoActivo() {
        Mockito.when(contribuyente.getEstadoContribuyenteNoActivo()).thenReturn("estado contribuyente no activo");
        final EstadoTributario estadoTributario = estadoTributarioBean.obtenerEstadoTributario(RUC);
        Assert.assertEquals("estado contribuyente no activo", estadoTributario.getDescripcion());
    }

    @Test
    @Ignore
    public void debeRetornarLosMotivosDeContribuyenteNoActivo() {
        Mockito.when(contribuyente.getEstadoContribuyenteNoActivo()).thenReturn("estado contribuyente no activo");
        Mockito.reset(servicioConsultas);
        Mockito.when(servicioConsultas.consultarMotivosNoListaBlanca(RUC)).thenReturn(Arrays.asList(
                motivoListaBlanca2000, motivoListaBlanca2005, motivoListaBlanca2010));
        final EstadoTributario estadoTributario = estadoTributarioBean.obtenerEstadoTributario(RUC);
        validarMotivosNoListaBlanca(estadoTributario);
    }

    @Test
    public void debeRetornarNullCuandoNoExisteElContribuyente() throws ServicioException {
        Mockito.reset(servicioContribuyente);
        Mockito.when(servicioContribuyente.obtenerDatosContribuyente(RUC)).thenReturn(null);
        final EstadoTributario estadoTributario = estadoTributarioBean.obtenerEstadoTributario(RUC);
        Assert.assertNull(estadoTributario);
    }

    @Test
    public void debeRetornarNullCuandoElServicioRemotoLanzoExcepcionAlConsultarElContributente() throws ServicioException {
        Mockito.reset(servicioContribuyente);
        Mockito.when(servicioContribuyente.obtenerDatosContribuyente(RUC)).thenThrow(Mockito.mock(ServicioException.class));
        final EstadoTributario estadoTributario = estadoTributarioBean.obtenerEstadoTributario(RUC);
        Assert.assertNull(estadoTributario);
    }

    private void validarMotivosNoListaBlanca(final EstadoTributario estadoTributario) {
        final List<Obligacion> obligacionesPendientes = estadoTributario.getObligacionesPendientes();
        Assert.assertEquals(2, obligacionesPendientes.size());
        Assert.assertEquals(motivoListaBlanca2005.getMensaje(), obligacionesPendientes.get(0).getDescripcion());
        Assert.assertEquals(motivoListaBlanca2005.getPeriodo(), obligacionesPendientes.get(0).getPeriodos().get(0));
        Assert.assertEquals(motivoListaBlanca2000.getMensaje(), obligacionesPendientes.get(1).getDescripcion());
        Assert.assertEquals(motivoListaBlanca2000.getPeriodo(), obligacionesPendientes.get(1).getPeriodos().get(0));
        Assert.assertEquals(motivoListaBlanca2010.getPeriodo(), obligacionesPendientes.get(1).getPeriodos().get(1));
    }

}