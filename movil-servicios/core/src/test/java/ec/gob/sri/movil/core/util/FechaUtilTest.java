package ec.gob.sri.movil.core.util;

import org.joda.time.DateTime;
import org.joda.time.DateTimeConstants;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

public class FechaUtilTest {

    public static final DateTime AYER = DateTime.now().minusDays(1);

    public static final String mensajeFueraHorario="El servicio se encuentra disponible de lunes a viernes de 8:00 a 16:30";

    @Test
    public void debeRetornarLaFechaAyer() {
        final FechaUtil fechaUtil = new FechaUtil();
        final Date ayer = fechaUtil.ayer();
        final DateTime ayerDateTime = new DateTime(ayer.getTime());
        assertEquals(AYER.getDayOfMonth(), ayerDateTime.getDayOfMonth());
        assertEquals(AYER.getMonthOfYear(), ayerDateTime.getMonthOfYear());
        assertEquals(AYER.getYear(), ayerDateTime.getYear());
    }

    @Test
    public void verificacionPedirTurnoFechaHora(){

        final FechaUtil fechaUtil = new FechaUtil();

		List<String> listaHoraAtencionInicioFinAgencia = new ArrayList<String>();
		listaHoraAtencionInicioFinAgencia.add("8:00");
		listaHoraAtencionInicioFinAgencia.add("17:00");
		
		DateTime fechaPruebaDentroHorario = new DateTime(2015, 11,
				DateTimeConstants.THURSDAY, 14, 30);
		assertEquals(fechaUtil.verificarHorarioPedirTurno(
				fechaPruebaDentroHorario, listaHoraAtencionInicioFinAgencia), "OK");

		DateTime fechaPruebaDentroHorario2 = new DateTime(2015, 11,
				DateTimeConstants.THURSDAY, 9, 30);
		assertEquals(fechaUtil.verificarHorarioPedirTurno(
				fechaPruebaDentroHorario2, listaHoraAtencionInicioFinAgencia), "OK");

		DateTime fechaPruebaDentroHorario1630 = new DateTime(2015, 11,
				DateTimeConstants.THURSDAY, 16, 30);
		assertEquals(fechaUtil.verificarHorarioPedirTurno(
				fechaPruebaDentroHorario1630, listaHoraAtencionInicioFinAgencia), "OK");

		DateTime fechaPruebaFueraHorarioDia = new DateTime(2015, 11,
				DateTimeConstants.SUNDAY, 14, 30);
		assertNotEquals(fechaUtil.verificarHorarioPedirTurno(
				fechaPruebaFueraHorarioDia, listaHoraAtencionInicioFinAgencia), "OK");
		assertEquals(fechaUtil.verificarHorarioPedirTurno(
				fechaPruebaFueraHorarioDia, listaHoraAtencionInicioFinAgencia), mensajeFueraHorario);

		DateTime fechaPruebaFueraHorarioHoraAntesOcho = new DateTime(2015, 11,
				DateTimeConstants.THURSDAY, 7, 30);
		assertNotEquals(fechaUtil.verificarHorarioPedirTurno(
				fechaPruebaFueraHorarioHoraAntesOcho, listaHoraAtencionInicioFinAgencia), "OK");
		assertEquals(fechaUtil.verificarHorarioPedirTurno(
				fechaPruebaFueraHorarioHoraAntesOcho, listaHoraAtencionInicioFinAgencia),
				mensajeFueraHorario);

		DateTime fechaPruebaFueraHorarioHoraDespues1630 = new DateTime(2015,
				02, DateTimeConstants.THURSDAY, 17, 30);
		assertNotEquals(fechaUtil.verificarHorarioPedirTurno(
				fechaPruebaFueraHorarioHoraDespues1630, listaHoraAtencionInicioFinAgencia), "OK");
		assertEquals(fechaUtil.verificarHorarioPedirTurno(
				fechaPruebaFueraHorarioHoraDespues1630, listaHoraAtencionInicioFinAgencia),
				mensajeFueraHorario);

		DateTime fechaPruebaFueraHorarioHoraDespues1630_2 = new DateTime(2015,
				02, DateTimeConstants.THURSDAY, 16, 35);
		assertNotEquals(fechaUtil.verificarHorarioPedirTurno(
				fechaPruebaFueraHorarioHoraDespues1630_2, listaHoraAtencionInicioFinAgencia), "OK");
		assertEquals(fechaUtil.verificarHorarioPedirTurno(
				fechaPruebaFueraHorarioHoraDespues1630_2, listaHoraAtencionInicioFinAgencia),
				mensajeFueraHorario);

	}

}