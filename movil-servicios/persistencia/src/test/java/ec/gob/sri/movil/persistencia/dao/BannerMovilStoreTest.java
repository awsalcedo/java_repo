package ec.gob.sri.movil.persistencia.dao;

import ec.gob.sri.movil.api.excepcion.NoResultadosException;
import ec.gob.sri.movil.persistencia.entidad.BannerMovil;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.Query;

public class BannerMovilStoreTest {

    private static final BannerMovil RESULTADO = new BannerMovil();
    @InjectMocks
    protected BannerMovilStore bannerMovilStore;
    @Mock
    private EntityManager gestorEntidades;
    @Mock
    private Query consulta;

    @Before
    public void init() {
        MockitoAnnotations.initMocks(this);
        Mockito.when(gestorEntidades.createNamedQuery("BannerMovil.obtenerBannerVigente")).thenReturn(consulta);
        Mockito.when(consulta.getSingleResult()).thenReturn(RESULTADO);
    }

    @Test
    public void debeTenerElGestorEntidadesInicializado() {
        Assert.assertEquals(gestorEntidades, bannerMovilStore.getGestorEntidades());
    }

    @Test
    public void debeIndicarElTipoEntidad() {
        Assert.assertEquals(BannerMovil.class, bannerMovilStore.getTipoEntidad());
    }

    @Test
    public void debeObtenerElBannerVigente() throws NoResultadosException {
        final BannerMovil bannerMovil = bannerMovilStore.obtenerBannerVigente();
        Mockito.verify(consulta, Mockito.times(1)).getSingleResult();
        Mockito.verify(consulta, Mockito.times(1)).setMaxResults(1);
        Assert.assertEquals(RESULTADO, bannerMovil);
    }

    @Test(expected = NoResultadosException.class)
    public void debeLanzarExcepcionCuandoNoHayBannerVigente() throws NoResultadosException {
        Mockito.reset(consulta);
        Mockito.when(consulta.getSingleResult()).thenThrow(Mockito.mock(NoResultException.class));
        bannerMovilStore.obtenerBannerVigente();
    }
}
