package ec.gob.sri.movil.core.service;

import ec.gob.sri.movil.api.turnos.CoutaCacheAgencia;

import org.apache.log4j.Logger;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static ec.gob.sri.movil.core.util.FormatoLogger.logDebug;

/**
 * Created by Victor Valencia on 21/10/2015.
 */
public class CoutasDiariasTest {

	private static final Logger LOGGER = Logger.getLogger(CoutasDiariasTest.class);
	
    @Test
    public void pruebaGenerarCoutasHorasAgencia(){
        final int coutaDiaria =53;
        int coutaHora = coutaDiaria / 8;
        int residuo =  coutaDiaria % 8;
        int idAgenciaTurnos =1;
        String horasResiduoStr= "10,11,14,15";


        Integer[] horasResiduo= convertirTextoEnArrayEntera(horasResiduoStr,",");
        Map<String,CoutaCacheAgencia> resultado = new HashMap<>();

        //System.out.println("La entera couta por hora es:"+ coutaHora);
        logDebug(LOGGER, "La entera couta por hora es:"+ coutaHora);
        //System.out.println("El residuo es:"+ residuo);
        logDebug(LOGGER, "El residuo es:"+ residuo);

        for(int i=8; i<17;i++) {
            CoutaCacheAgencia objetoCouta = crearCoutaCacheAgencia(i);
            objetoCouta.setCouta(coutaHora);
            resultado.put(objetoCouta.toString(),objetoCouta);
        }

        while(residuo>0) {
            for (int horaResiduo : horasResiduo) {
                CoutaCacheAgencia objetoCoutaResiduo = resultado.get(idAgenciaTurnos + " - " + horaResiduo);
                if(residuo>0) {
                    objetoCoutaResiduo.setCouta(objetoCoutaResiduo.getCouta() + 1);
                    residuo--;
                }else{
                    break;
                }
            }
        }
        for(CoutaCacheAgencia objetoCoutaMapa:resultado.values()){
            //System.out.println("Resultado de la couta:" + objetoCoutaMapa +" couta "+ objetoCoutaMapa.getCouta());
            logDebug(LOGGER, "Resultado de la couta:" + objetoCoutaMapa +" couta "+ objetoCoutaMapa.getCouta());
        }

    }

	private CoutaCacheAgencia crearCoutaCacheAgencia(int i) {
		return new CoutaCacheAgencia(1,i);
	}

    public Integer[] convertirTextoEnArrayEntera(String texto, String separador){

        String[] partesTexto = texto.split(separador);
        Integer[] resultado = new Integer[partesTexto.length];

        for(int y=0; y<partesTexto.length;y++){

            resultado[y] = Integer.parseInt(partesTexto[y]);
            //System.out.print(resultado[y]);
            logDebug(LOGGER, resultado[y].toString());
            //System.out.print(", ");
            logDebug(LOGGER, ", ");

        }
        return resultado;
    }
}
