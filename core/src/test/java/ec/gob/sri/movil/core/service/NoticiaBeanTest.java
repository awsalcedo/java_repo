package ec.gob.sri.movil.core.service;

import com.google.common.base.Optional;
import ec.gob.sri.movil.api.comun.Imagen;
import ec.gob.sri.movil.api.excepcion.NoResultadosException;
import ec.gob.sri.movil.api.noticia.Noticia;
import ec.gob.sri.movil.api.noticia.NoticiaResumen;
import ec.gob.sri.movil.persistencia.dao.NoticiaMovilStore;
import ec.gob.sri.movil.persistencia.dao.NoticiaPortalStore;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Collections;
import java.util.List;

import static java.util.Arrays.asList;
import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.*;

public class NoticiaBeanTest {

    public static final int CANTIDAD = 4;
    public static final int MAXIMO_DESTACADAS = CANTIDAD;
    public static final int INICIO = 0;
    @InjectMocks
    private NoticiaBean noticiaBean;
    @Mock
    private NoticiaMovilStore noticiaMovilStore;
    @Mock
    private NoticiaPortalStore noticiaPortalStore;
    @Mock
    private Noticia noticia;
    @Mock
    private NoticiaResumen noticiaResumen;

    @Before
    public void init() {
        MockitoAnnotations.initMocks(this);

    }

    @Test
    public void debeObtenerLasNoticiasDestacadasDesdeMovil() {
        final List<Noticia> noticiasMovil = asList(noticia, noticia);
        when(noticiaMovilStore.obtenerDestacadas()).thenReturn(noticiasMovil);
        final List<Noticia> noticias = noticiaBean.obtenerNoticiasDestacadas();
        verify(noticiaMovilStore, times(1)).obtenerDestacadas();
        assertEquals(noticiasMovil, noticias);
    }

    @Test
    public void debeObtenerLasNoticiasDestacadasDesdePortal() {
        final List<Noticia> noticialPortal = asList(noticia, noticia);
        when(noticiaMovilStore.obtenerDestacadas()).thenReturn(Collections.<Noticia>emptyList());
        when(noticiaPortalStore.obtenerDestacadas(MAXIMO_DESTACADAS)).thenReturn(noticialPortal);
        final List<Noticia> noticias = noticiaBean.obtenerNoticiasDestacadas();
        verify(noticiaPortalStore, times(1)).obtenerDestacadas(MAXIMO_DESTACADAS);
        assertEquals(noticialPortal, noticias);
    }

    @Test
    public void debeObtenerLasNoticiasGeneralesDesdeMovil() {
        final List<NoticiaResumen> noticiasResumenMovil = asList(noticiaResumen, noticiaResumen);
        when(noticiaMovilStore.obtenerNoticias(INICIO, CANTIDAD)).thenReturn(noticiasResumenMovil);
        final List<NoticiaResumen> noticiasResumen = noticiaBean.obtenerNoticiasResumen(INICIO, CANTIDAD);
        verify(noticiaMovilStore, times(1)).obtenerNoticias(INICIO, CANTIDAD);
        assertEquals(noticiasResumenMovil, noticiasResumen);
    }

    @Test
    public void debeObtenerLasNoticiasGeneralesDesdePortal() {
        final List<Long> idsDestacadas = Collections.emptyList();
        final List<NoticiaResumen> noticiasResumenPortal = asList(noticiaResumen, noticiaResumen);
        when(noticiaPortalStore.obtenerIdsDestacadas(CANTIDAD)).thenReturn(idsDestacadas);
        when(noticiaPortalStore.obtenerNoticiasExcluyendoLaLista(idsDestacadas, INICIO, CANTIDAD)).thenReturn(noticiasResumenPortal);
        final List<NoticiaResumen> noticiasResumen = noticiaBean.obtenerNoticiasResumen(INICIO, CANTIDAD);
        verify(noticiaPortalStore, times(1)).obtenerIdsDestacadas(CANTIDAD);
        verify(noticiaPortalStore, times(1)).obtenerNoticiasExcluyendoLaLista(idsDestacadas, INICIO, CANTIDAD);
        assertEquals(noticiasResumenPortal, noticiasResumen);
    }

    @Test
    public void debeObtenerLaImagenDesdeMovil() throws NoResultadosException {
        final long identificador = 1L;
        final Imagen imagenMovil = mock(Imagen.class);
        when(noticiaMovilStore.obtenerImagen(identificador)).thenReturn(imagenMovil);
        final Optional<Imagen> imagenOptional = noticiaBean.obtenerImagenNoticia(identificador);
        verify(noticiaMovilStore, times(1)).obtenerImagen(identificador);
        assertEquals(imagenOptional.get(), imagenMovil);
    }

    @Test
    public void debeObtenerLaImagenDesdePortal() throws NoResultadosException {
        final long identificador = 1L;
        final Imagen imagenPortal = mock(Imagen.class);
        final NoResultadosException excepcion = mock(NoResultadosException.class);
        when(noticiaMovilStore.obtenerImagen(anyLong())).thenThrow(excepcion);
        when(noticiaPortalStore.obtenerImagen(identificador)).thenReturn(imagenPortal);
        final Optional<Imagen> imagenOptional = noticiaBean.obtenerImagenNoticia(identificador);
        verify(noticiaMovilStore, times(1)).obtenerImagen(identificador);
        assertEquals(imagenOptional.get(), imagenPortal);
    }

    @Test
    public void debeObtenerLaNoticiaDesdeMovil() throws NoResultadosException {
        final long identificador = 1L;
        final Noticia noticiaMovil = mock(Noticia.class);
        when(noticiaMovilStore.obtenerNoticia(identificador)).thenReturn(noticiaMovil);
        final Optional<Noticia> noticiaOptional = noticiaBean.obtenerNoticia(identificador);
        verify(noticiaMovilStore, times(1)).obtenerNoticia(identificador);
        assertEquals(noticiaOptional.get(), noticiaMovil);
    }

    @Test
    public void debeObtenerLaNoticiaDesdePortal() throws NoResultadosException {
        final long identificador = 1L;
        final Noticia noticiaPortal = mock(Noticia.class);
        final NoResultadosException excepcion = mock(NoResultadosException.class);
        when(noticiaMovilStore.obtenerNoticia(anyLong())).thenThrow(excepcion);
        when(noticiaPortalStore.obtenerNoticia(identificador)).thenReturn(noticiaPortal);
        final Optional<Noticia> noticiaOptional = noticiaBean.obtenerNoticia(identificador);
        verify(noticiaMovilStore, times(1)).obtenerNoticia(identificador);
        assertEquals(noticiaOptional.get(), noticiaPortal);
    }
}