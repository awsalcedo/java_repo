package ec.gob.sri.movil.core.service;

import ec.gob.sri.movil.api.banner.Banner;
import ec.gob.sri.movil.api.excepcion.NoResultadosException;
import ec.gob.sri.movil.core.util.ImagenUtil;
import ec.gob.sri.movil.persistencia.dao.BannerMovilStore;
import ec.gob.sri.movil.persistencia.entidad.BannerMovil;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.core.Is.is;
import static org.junit.Assert.assertThat;
import static org.mockito.Mockito.*;

public class BannerMovilBeanTest {

    @InjectMocks
    private BannerMovilBean bannerMovilBean;
    @Mock
    private BannerMovilStore bannerMovilStore;
    @Mock
    private BannerMovil bannerMovil;
    @Mock
    private ImagenUtil imagenUtil;
    private String tipoContenido;
    private byte[] imagen;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @After
    public void tearDown() {
        reset(bannerMovilStore, bannerMovil, imagenUtil);
    }

    @Test
    public void debeRetornarBannerPredeterminadoCuandoNoHayBanner() throws NoResultadosException {
        final NoResultadosException excepcion = mock(NoResultadosException.class);
        when(bannerMovilStore.obtenerBannerVigente()).thenThrow(excepcion);
        final Banner bannerPredeterminado = bannerMovilBean.obtenerBanner();
        assertThat(bannerPredeterminado.isPredeterminado(), is(true));
    }

    @Test
    public void debeRetornarBannerSinImagenCuandoNoHayTipoContenido() throws NoResultadosException {
        when(bannerMovilStore.obtenerBannerVigente()).thenReturn(bannerMovil);
        tipoContenido = null;
        imagen = new byte[0];
        when(bannerMovil.getContentType()).thenReturn(tipoContenido);
        when(bannerMovil.getImagen()).thenReturn(imagen);
        final Banner banner = bannerMovilBean.obtenerBanner();
        assertThat(banner.getImagen64(), is(nullValue()));
        assertThat(banner.isPredeterminado(), is(false));
        verify(imagenUtil, times(0)).dataUri(any(String.class), any(byte[].class));
    }

    @Test
    public void debeRetornarBannerSinImagenCuandoNoHayImagen() throws NoResultadosException {
        when(bannerMovilStore.obtenerBannerVigente()).thenReturn(bannerMovil);
        tipoContenido = "";
        imagen = null;
        when(bannerMovil.getContentType()).thenReturn(tipoContenido);
        when(bannerMovil.getImagen()).thenReturn(imagen);
        final Banner banner = bannerMovilBean.obtenerBanner();
        assertThat(banner.getImagen64(), is(nullValue()));
        assertThat(banner.isPredeterminado(), is(false));
        verify(imagenUtil, times(0)).dataUri(any(String.class), any(byte[].class));
    }

    @Test
    public void debeRetornarBannerConImagenCuandoSiHayTipoContenidoConImagen() throws NoResultadosException {
        when(bannerMovilStore.obtenerBannerVigente()).thenReturn(bannerMovil);
        tipoContenido = "";
        imagen = new byte[0];
        when(bannerMovil.getContentType()).thenReturn(tipoContenido);
        when(bannerMovil.getImagen()).thenReturn(imagen);
        when(imagenUtil.dataUri(tipoContenido, imagen)).thenReturn("");
        final Banner banner = bannerMovilBean.obtenerBanner();
        assertThat(banner.getImagen64(), is(notNullValue()));
        assertThat(banner.isPredeterminado(), is(false));
        verify(imagenUtil, times(1)).dataUri(tipoContenido, imagen);
    }
}