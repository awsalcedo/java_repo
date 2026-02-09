package ec.gob.sri.movil.ws.util;

import javax.ws.rs.core.MediaType;
import java.io.Serializable;

/**
 * Clase encargada de manejar el tipo de dato a devolver con la codificacion de caracteres
 *
 * @author gecl080213
 */
public final class MediaTypeRest implements Serializable {

    /**
     * Codigo de Serializacion
     */
    private static final long serialVersionUID = 3536052219249523569L;

    private static final String CHARSET = "; charset=utf-8";

    public static final String APPLICATION_JSON = MediaType.APPLICATION_JSON + CHARSET;

    private MediaTypeRest() {
        // constructor privado
    }

}
