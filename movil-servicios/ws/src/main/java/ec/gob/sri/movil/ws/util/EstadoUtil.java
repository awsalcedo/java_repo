package ec.gob.sri.movil.ws.util;

import java.util.regex.Pattern;

public class EstadoUtil {

    private static final Pattern FUNCIONALIDADES = Pattern.compile("DF001|ET001|IR001|MV001|VD001");

    public boolean esFuncionalidadNueva(final String funcionalidad) {
        return !FUNCIONALIDADES.matcher(funcionalidad).matches();
    }
}
