package ec.gob.sri.movil.core.service;

import ec.gov.sri.vehiculos.excepcion.ConsultaRecaudacionNoEncontradaException;
import ec.gov.sri.vehiculos.excepcion.ConsultaValoresPagarException;
import ec.gov.sri.vehiculos.excepcion.VehiculoDuplicadoException;
import ec.gov.sri.vehiculos.excepcion.VehiculoNoEncontradoException;
import ec.gov.sri.vehiculos.modelo.*;
import ec.gov.sri.vehiculos.web.servicio.ServicioConsultaValoresPagar;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.runners.MockitoJUnitRunner;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.mockito.Matchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class MatriculacionBeanTest {

    @InjectMocks
    private MatriculacionBean matriculacionBean;
    @Mock
    private ServicioConsultaValoresPagar servicioConsultaValoresPagar;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    @Ignore
    public void deberiaEjecutarExitosamente() throws ConsultaValoresPagarException, VehiculoNoEncontradoException, VehiculoDuplicadoException, ConsultaRecaudacionNoEncontradaException {
        //Valido el objeto consultaRecaudacion en null
        assertNull(matriculacionBean.obtenerVehiculo(null));
        //Valido el objeto consultaRecaudacion not null
        ConsultaRecaudacion consultaRecaudacion = mock(ConsultaRecaudacion.class);
        when(servicioConsultaValoresPagar.obtenerObjetoConsultaValoresPagarMovil(anyString())).thenReturn(consultaRecaudacion);
        Vehiculo vehiculo = mock(Vehiculo.class);
        when(consultaRecaudacion.getVehiculo()).thenReturn(vehiculo);
        assertNotNull(matriculacionBean.obtenerVehiculo(null));
        //Valido el objeto ConsultaRubros en null
        when(consultaRecaudacion.getConsultaRubros()).thenReturn(null);
        assertNotNull(matriculacionBean.obtenerVehiculo(null));
        //Valido el objeto ConsultaRubros con valor
        List<ConsultaRubro> consultasRubro = new ArrayList<ConsultaRubro>();
        when(consultaRecaudacion.getConsultaRubros()).thenReturn(consultasRubro);
        assertNotNull(matriculacionBean.obtenerVehiculo(null));
        //Valido con el objeto consultaRubro con una lista
        ConsultaRubro consultaRubro = mock(ConsultaRubro.class);
        consultasRubro.add(consultaRubro);
        consultasRubro.add(consultaRubro);
        when(consultaRecaudacion.getConsultaRubros()).thenReturn(consultasRubro);
        assertNotNull(matriculacionBean.obtenerVehiculo(null));
        //Valido con el tipo de rubro en la lista
        consultasRubro = new ArrayList<ConsultaRubro>();
        TipoRubro tipoRubro = mock(TipoRubro.class);
        consultaRubro.setTipoRubro(tipoRubro);
        consultasRubro.add(consultaRubro);
        consultasRubro.add(consultaRubro);
        when(consultaRecaudacion.getConsultaRubros()).thenReturn(consultasRubro);
        assertNotNull(matriculacionBean.obtenerVehiculo(null));
        //Valido con el tipo de deuda en la lista
        consultasRubro = new ArrayList<ConsultaRubro>();
        TipoDeuda tipoDeuda = mock(TipoDeuda.class);
        consultaRubro.setTipoDeuda(tipoDeuda);
        consultasRubro.add(consultaRubro);
        consultasRubro.add(consultaRubro);
        when(consultaRecaudacion.getConsultaRubros()).thenReturn(consultasRubro);
        when(consultaRubro.getTipoDeuda()).thenReturn(tipoDeuda);
        assertNotNull(matriculacionBean.obtenerVehiculo(null));
        //Valido con tipo de deuda
        consultasRubro = new ArrayList<ConsultaRubro>();
        tipoRubro.setDescripcionTipoRubro("get");
        consultaRubro.setValorRubro(1F);
        consultasRubro.add(consultaRubro);
        consultasRubro.add(consultaRubro);
        when(consultaRecaudacion.getConsultaRubros()).thenReturn(consultasRubro);
        when(consultaRubro.getTipoDeuda()).thenReturn(tipoDeuda);
        assertNotNull(matriculacionBean.obtenerVehiculo(null));
        //Valido con un tipo de deuda y descripcion
        when(tipoDeuda.getDescripcion()).thenReturn("get");
        when(consultaRubro.getTipoRubro()).thenReturn(tipoRubro);
        assertNotNull(matriculacionBean.obtenerVehiculo(null));
        //Valido el mapeo de subcategoria
        SubCategoria subCategoria = mock(SubCategoria.class);
        when(vehiculo.getSubCategoria()).thenReturn(subCategoria);
        when(subCategoria.getCategoria()).thenReturn(mock(Categoria.class));
        assertNotNull(matriculacionBean.obtenerVehiculo(null));
        //Valido el metodo convertToShort
        when(vehiculo.getAnioDAU()).thenReturn(1);
        assertNotNull(matriculacionBean.obtenerVehiculo(null));
    }

    @Test
    public void testExceptionConsultaValoresPagarException() throws ConsultaValoresPagarException, VehiculoNoEncontradoException, VehiculoDuplicadoException, ConsultaRecaudacionNoEncontradaException {
        when(servicioConsultaValoresPagar.obtenerObjetoConsultaValoresPagarMovil(anyString())).thenThrow(mock(ConsultaValoresPagarException.class));
    }

    @Test
    public void testExceptionVehiculoDuplicadoException() throws ConsultaValoresPagarException, VehiculoNoEncontradoException, VehiculoDuplicadoException, ConsultaRecaudacionNoEncontradaException {
        when(servicioConsultaValoresPagar.obtenerObjetoConsultaValoresPagarMovil(anyString())).thenThrow(mock(VehiculoDuplicadoException.class));
    }

    @Test
    public void testExceptionConsultaRecaudacionNoEncontradaException() throws ConsultaValoresPagarException, VehiculoNoEncontradoException, VehiculoDuplicadoException, ConsultaRecaudacionNoEncontradaException {
        when(servicioConsultaValoresPagar.obtenerObjetoConsultaValoresPagarMovil(anyString())).thenThrow(mock(ConsultaRecaudacionNoEncontradaException.class));
    }

    @Test
    public void testExceptionVehiculoNoEncontradoException() throws ConsultaValoresPagarException, VehiculoNoEncontradoException, VehiculoDuplicadoException, ConsultaRecaudacionNoEncontradaException {
        when(servicioConsultaValoresPagar.obtenerObjetoConsultaValoresPagarMovil(anyString())).thenThrow(mock(VehiculoNoEncontradoException.class));
    }

}
