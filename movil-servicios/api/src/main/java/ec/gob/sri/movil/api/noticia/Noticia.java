package ec.gob.sri.movil.api.noticia;

import com.wordnik.swagger.annotations.ApiModel;
import com.wordnik.swagger.annotations.ApiModelProperty;
import org.apache.commons.codec.binary.Base64;

import java.util.Date;

@ApiModel(value = "noticia")
public class Noticia extends NoticiaResumen {

    private static final String URL_NOTICIA_PORTAL = "http://www.sri.gob.ec/web/guest/detalle?idnoticia=";
    private static final String DEFAULT_CONTENT_TYPE = "image/jpg";
    private static final String IMAGE_PARAMETER = "image?id=";

    @ApiModelProperty(required = true, value = "Texto completo de la noticia")
    private String contenido;

    @ApiModelProperty(required = false, value = "URL de acceso a la noticia completa publicada en el portal del SRI")
    private String urlNoticiaPortal;

    @ApiModelProperty(required = false, value = "URL de acceso a la imagen de portada")
    private String urlImagenPortada;

    @ApiModelProperty(required = false, value = "Imagen codificada en Base64 para desplegar sin servlet")
    private String base64ImagenPortada;

    @ApiModelProperty(required = true, value = "Identificador si la imagen es destacada")
    private boolean destacada;

    // usando en noticia movil
    public Noticia(final Long identificacion, final Date fecha, final String titulo, final String contenido,
                   final Boolean presentarNoticiaPortal, final Integer destacada) {
        super(identificacion, fecha, titulo);
        this.contenido = contenido;
        this.urlImagenPortada = IMAGE_PARAMETER + identificacion;
        if (presentarNoticiaPortal) {
            this.urlNoticiaPortal = URL_NOTICIA_PORTAL + identificacion;
        }
        this.destacada = (destacada == 1) ? Boolean.TRUE : Boolean.FALSE;
    }

    // usado en noticia portal
    public Noticia(final Long identificacion, final Date fecha, final String titulo, final String contenido,
                   final Integer destacada) {
        this(identificacion, fecha, titulo, contenido, Boolean.FALSE, destacada);
    }

    // usando en destacadas movil
    public Noticia(final Long identificacion, final Date fecha, final String titulo, final String contenido,
                   final Boolean presentarNoticiaPortal, final String tipoContenidoMovil, final byte[] imagenMovil,
                   final byte[] imagenPortal, final Integer destacada) {
        this(identificacion, fecha, titulo, contenido, presentarNoticiaPortal, destacada);
        final String tipoContenido = (tipoContenidoMovil == null) ? DEFAULT_CONTENT_TYPE : tipoContenidoMovil;
        if (imagenMovil == null) {
            if (imagenPortal == null) {
                return;
            }
            final Base64 base64 = new Base64();
            this.base64ImagenPortada = "data:" + tipoContenido + ";base64," + base64.encodeAsString(imagenPortal);
        } else {
            final Base64 base64 = new Base64();
            this.base64ImagenPortada = "data:" + tipoContenido + ";base64," + base64.encodeAsString(imagenMovil);
        }
    }

    // usando en destacadas portal
    public Noticia(final Long identificacion, final Date fecha, final String titulo, final String contenido,
                   final byte[] imagenPortal, final Integer destacada) {
        this(identificacion, fecha, titulo, contenido, Boolean.FALSE, null, null, imagenPortal, destacada);
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public String getUrlNoticiaPortal() {
        return urlNoticiaPortal;
    }

    public void setUrlNoticiaPortal(String urlNoticiaPortal) {
        this.urlNoticiaPortal = urlNoticiaPortal;
    }

    public String getUrlImagenPortada() {
        return urlImagenPortada;
    }

    public void setUrlImagenPortada(String urlImagenPortada) {
        this.urlImagenPortada = urlImagenPortada;
    }

    public String getBase64ImagenPortada() {
        return base64ImagenPortada;
    }

    public void setBase64ImagenPortada(String base64ImagenPortada) {
        this.base64ImagenPortada = base64ImagenPortada;
    }

    public boolean isDestacada() {
        return destacada;
    }

    public void setDestacada(boolean destacada) {
        this.destacada = destacada;
    }
}
