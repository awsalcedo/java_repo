package ec.gob.sri.movil.core.service;

import ec.gob.sri.movil.api.agencia.Agencia;
import ec.gob.sri.movil.core.util.AgenciaPortalMapper;
import ec.gob.sri.movil.persistencia.dao.AgenciaPortalStore;
import ec.gob.sri.movil.persistencia.entidad.AgenciaPortal;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Collections;
import java.util.List;

import static java.util.Collections.singletonList;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class AgenciaMovilBeanTest {

    private static final String PROVINCIA = "provincia";

    @InjectMocks
    private AgenciaMovilBean agenciaMovilBean;
    @Mock
    private AgenciaPortalStore agenciaPortalStore;
    @Mock
    private AgenciaPortalMapper agenciaPortalMapper;
    @Mock
    private AgenciaPortal agenciaPortal;
    @Mock
    private Agencia agencia;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
        when(agenciaPortalMapper.mapear(agenciaPortal)).thenReturn(agencia);
    }

    @Test
    public void debeRetornarVacioCuandoNoExistenAgenciasPorProvincia() {
        final List<AgenciaPortal> listaVacia = Collections.emptyList();
        when(agenciaPortalStore.obtenerAgenciasProvincia(PROVINCIA)).thenReturn(listaVacia);
        final List<Agencia> agencias = agenciaMovilBean.obtenerAgencias(PROVINCIA);
        verify(agenciaPortalStore, times(1)).obtenerAgenciasProvincia(PROVINCIA);
        verify(agenciaPortalMapper, times(listaVacia.size())).mapear(agenciaPortal);
        assertTrue(agencias.isEmpty());
    }

    @Test
    public void debeRetornarAgenciasPorProvincia() {
        final List<AgenciaPortal> listaResultados = singletonList(agenciaPortal);
        when(agenciaPortalStore.obtenerAgenciasProvincia(PROVINCIA)).thenReturn(listaResultados);
        final List<Agencia> agencias = agenciaMovilBean.obtenerAgencias(PROVINCIA);
        verify(agenciaPortalStore, times(1)).obtenerAgenciasProvincia(PROVINCIA);
        verify(agenciaPortalMapper, times(listaResultados.size())).mapear(agenciaPortal);
        assertEquals(1, agencias.size());
    }

    @Test
    public void debeRetornarVacioCuandoNoExistenAgencias() {
        final List<AgenciaPortal> listaVacia = Collections.emptyList();
        when(agenciaPortalStore.todos()).thenReturn(listaVacia);
        final List<Agencia> agencias = agenciaMovilBean.obtenerTodasAgencias();
        verify(agenciaPortalStore, times(1)).todos();
        verify(agenciaPortalMapper, times(listaVacia.size())).mapear(agenciaPortal);
        assertTrue(agencias.isEmpty());
    }

    @Test
    public void debeRetornarAgencias() {
        List<AgenciaPortal> listaResultados = singletonList(agenciaPortal);
        when(agenciaPortalStore.todos()).thenReturn(listaResultados);
        final List<Agencia> agencias = agenciaMovilBean.obtenerTodasAgencias();
        verify(agenciaPortalStore, times(1)).todos();
        verify(agenciaPortalMapper, times(listaResultados.size())).mapear(agenciaPortal);
        assertEquals(1, agencias.size());
    }

}
