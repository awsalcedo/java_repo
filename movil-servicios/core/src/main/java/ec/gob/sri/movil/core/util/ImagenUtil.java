package ec.gob.sri.movil.core.util;

import org.apache.commons.codec.binary.Base64;

public class ImagenUtil {

    private static final String PREFIJO = "data:";
    private static final String CODIFICACION_BASE_64 = ";base64";

    public String dataUri(final String tipoContenido, final byte... imagen) {
        final Base64 base64 = new Base64();
        return PREFIJO + tipoContenido + CODIFICACION_BASE_64 + "," + base64.encodeAsString(imagen);
    }
    
    public byte[] base64AImage(final String base64String) {
    	return Base64.decodeBase64(base64String);
    }
}
