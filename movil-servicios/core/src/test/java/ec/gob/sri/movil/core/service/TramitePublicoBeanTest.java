package ec.gob.sri.movil.core.service;

import com.google.common.base.Optional;
import ec.gob.sri.movil.api.tramites.TramitePublico;
import ec.gob.sri.movil.core.util.FechaUtil;
import ec.gob.sri.tramites.api.consulta.TramitePublicoRemoto;
import ec.gob.sri.tramites.api.dto.TramiteDTO;
import ec.gob.sri.tramites.api.enumeracion.EstadoTramiteEnum;
import ec.gob.sri.tramites.api.excepcion.NoResultadosException;
import org.joda.time.DateTime;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.Date;

import static java.util.Arrays.asList;

public class TramitePublicoBeanTest {

    public static final Date AYER = DateTime.now().minusDays(1).toDate();
    private static final String NUMERO_TRAMITE = "001";
    private static final String NUMERO_TRAMITE_NO_EXISTENTE = "002";
    private static final Date FECHA_INGRESO = new Date();
    private static final EstadoTramiteEnum ESTADO_TRAMITE = EstadoTramiteEnum.FIN;
    @InjectMocks
    private TramitePublicoBean tramitePublicoBean;
    @Mock
    private TramitePublicoRemoto tramitePublicoRemoto;
    @Mock
    private FechaUtil fechaUtil;

    @Before
    public void init() throws NoResultadosException {
        MockitoAnnotations.initMocks(this);
        final TramiteDTO tramiteDTO = Mockito.mock(TramiteDTO.class);
        Mockito.when(tramiteDTO.getNumeroTramite()).thenReturn(NUMERO_TRAMITE);
        Mockito.when(tramiteDTO.getFechaIngreso()).thenReturn(FECHA_INGRESO);
        Mockito.when(tramiteDTO.getCodigoEstado()).thenReturn(ESTADO_TRAMITE);
        Mockito.when(tramitePublicoRemoto.obtenerTramitePublicoRemoto(NUMERO_TRAMITE)).thenReturn(asList(tramiteDTO));
        Mockito.when(fechaUtil.ayer()).thenReturn(AYER);
    }

    @Test
    public void debeRetornarElTramiteConLaDataRetornadaPorElServicioRemoto() {
        final Optional<TramitePublico> tramitePublicoOpcional = tramitePublicoBean.obtenerTramite(NUMERO_TRAMITE);
        final TramitePublico tramitePublico = tramitePublicoOpcional.get();
        Assert.assertEquals(NUMERO_TRAMITE, tramitePublico.getNumeroTramite());
        Assert.assertEquals(FECHA_INGRESO, tramitePublico.getFechaIngreso());
        Assert.assertEquals(ESTADO_TRAMITE.getDESCRIPCION(), tramitePublico.getEstado());
        Assert.assertEquals(ESTADO_TRAMITE.getDETALLE(), tramitePublico.getDetalle());
        Assert.assertEquals(AYER, tramitePublico.getFechaCorte());
    }

    @Test
    public void debeRetornarVacioCuandoNoHayTramite() {
        final Optional<TramitePublico> tramitePublicoOpcional = tramitePublicoBean.obtenerTramite(NUMERO_TRAMITE_NO_EXISTENTE);
        Assert.assertFalse(tramitePublicoOpcional.isPresent());
    }
}
