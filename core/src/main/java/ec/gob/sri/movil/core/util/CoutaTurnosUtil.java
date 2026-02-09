package ec.gob.sri.movil.core.util;

/**
 * Created by vovm010815 on 21/10/2015.
 */
public final class CoutaTurnosUtil {

    private CoutaTurnosUtil(){

    }

    public static Integer[] convertirTextoEnArrayEntera(String texto, String separador){

        String[] partesTexto = texto.split(separador);
        Integer[] resultado = new Integer[partesTexto.length];

        for(int y=0; y<partesTexto.length;y++){
            resultado[y] = Integer.parseInt(partesTexto[y]);
        }
        return resultado;
    }

}
