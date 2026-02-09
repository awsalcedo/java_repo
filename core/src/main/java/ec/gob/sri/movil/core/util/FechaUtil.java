package ec.gob.sri.movil.core.util;

import org.joda.time.DateTime;
import org.joda.time.DateTimeConstants;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class FechaUtil {
    public static final int DIA_SEMANA = 0;
    public static final int HORA_DIA = 0;
    public static final int MINUTO_HORA = 0;
    public static final int MINUTOS_RESTAR = 30;
    public static final int LONGITUD_CARACTERES = 2;

    public Date ayer() {
        return DateTime.now().minusDays(1).toDate();
    }

    /**
     * Metodo que permite verificar el horario de atencion que tiene una agencia para poder proporcionar 
     * turnos diarios
     * @param fechaHoy
     * @param listaHoraInicioFinAtencionAgencia
     * @return
     */
    public String verificarHorarioPedirTurno(DateTime fechaHoy, List<String> listaHoraInicioFinAtencionAgencia){
    	
        int hora = fechaHoy.getHourOfDay();
        int minutohora = fechaHoy.getMinuteOfHour();
        
        List<DateTime> listaFechasAgencia = obtenerFechasInicialFinalAgencia(listaHoraInicioFinAtencionAgencia, fechaHoy);

        int horaInicialAgencia = listaFechasAgencia.get(0).getHourOfDay();
        int minutoInicialAgencia = listaFechasAgencia.get(0).getMinuteOfHour();
               
        StringBuilder cadenaMinutoInicialAgencia= new StringBuilder();
        
        if(String.valueOf(minutoInicialAgencia).length() < LONGITUD_CARACTERES){
        	cadenaMinutoInicialAgencia.append('0');
			cadenaMinutoInicialAgencia.append(String.valueOf(minutoInicialAgencia));
        }else{
			cadenaMinutoInicialAgencia.append(String.valueOf(minutoInicialAgencia));
		}
        
        int horaFinalAgencia = listaFechasAgencia.get(1).getHourOfDay();
        int minutoFinalAgencia = listaFechasAgencia.get(1).getMinuteOfHour();
        
        StringBuilder cadenaMinutoFinalAgencia= new StringBuilder();
        
        if(String.valueOf(minutoFinalAgencia).length() < LONGITUD_CARACTERES){
        	cadenaMinutoFinalAgencia.append('0');
        	cadenaMinutoFinalAgencia.append(String.valueOf(minutoFinalAgencia));
        }else{
        	cadenaMinutoFinalAgencia.append(String.valueOf(minutoFinalAgencia));
        }
        
        final String mensajeFueraHorario="El servicio se encuentra disponible de lunes a viernes de " + 
        		horaInicialAgencia + ":" + cadenaMinutoInicialAgencia + " a " + horaFinalAgencia + ":" + cadenaMinutoFinalAgencia;
        
        if(fechaHoy.getDayOfWeek() > DateTimeConstants.FRIDAY){
            return mensajeFueraHorario;
        }else{
            if(hora<horaInicialAgencia || hora>horaFinalAgencia){
                return mensajeFueraHorario;
            }else if(hora==horaFinalAgencia && minutohora>minutoFinalAgencia){
                return mensajeFueraHorario;
            }else{
                return "OK";
            }
        }

    }
    
    /**
     * Metodo que obtiene una lista que contiene la fecha inicial de atencion y la fecha final de atencion restada 30 minutos
     * @param horas
     * @param fechaHora TODO
     * @return
     */
    public List<DateTime> obtenerFechasInicialFinalAgencia(List<String> horas, DateTime fechaHora){
    	
    	final List<DateTime> listaFechas = new ArrayList<DateTime>();
		
    	int minutoInicio = Integer.parseInt(horas.get(0).substring(horas.get(0).trim().length() - 2));
    	int horaInicio = Integer.parseInt(horas.get(0).substring(0,2).replace(":", ""));
    	
    	int minutoFin = Integer.parseInt(horas.get(1).substring(horas.get(1).trim().length() -2 ));
    	int horaFin = Integer.parseInt(horas.get(1).substring(0,2).replace(":", ""));
    	        
        final DateTime dtInicio = new DateTime(fechaHora.getYear(), fechaHora.getMonthOfYear(), fechaHora.getDayOfMonth(), horaInicio, minutoInicio,0,0);
		
		final DateTime dtHoraFin = new DateTime(fechaHora.getYear(), fechaHora.getMonthOfYear(), fechaHora.getDayOfMonth(), horaFin, minutoFin,0,0).minusMinutes(MINUTOS_RESTAR);

        listaFechas.add(dtInicio);
		listaFechas.add(dtHoraFin);
        
        return listaFechas;
    }
}
