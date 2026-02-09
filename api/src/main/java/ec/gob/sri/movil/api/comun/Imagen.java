package ec.gob.sri.movil.api.comun;

import java.io.Serializable;
import java.util.Arrays;

public class Imagen implements Serializable {

    private static final long serialVersionUID = 6204535096577952577L;
    private static final String DEFAULT_CONTENT_TYPE = "image/jpg";

    private String contentType;

    private byte[] photo;

    public Imagen(final String tipoContenidoMovil, final byte[] imagenMovil, final byte... imagenPortal) {
        final String tipoContenido = (tipoContenidoMovil == null) ? DEFAULT_CONTENT_TYPE : tipoContenidoMovil;
        if (imagenMovil == null) {
            if (imagenPortal == null) {
                return;
            }
            this.photo = Arrays.copyOf(imagenPortal, imagenPortal.length);
            contentType = tipoContenido;
        } else {
            this.photo = Arrays.copyOf(imagenMovil, imagenMovil.length);
            contentType = tipoContenido;
        }
    }

    public Imagen(final byte... imagenPortal) {
        if (imagenPortal != null) {
            this.photo = Arrays.copyOf(imagenPortal, imagenPortal.length);
            contentType = DEFAULT_CONTENT_TYPE;
        }
    }

    public String getContentType() {
        return contentType;
    }

    public byte[] getPhoto() {
        return photo;
    }

}
