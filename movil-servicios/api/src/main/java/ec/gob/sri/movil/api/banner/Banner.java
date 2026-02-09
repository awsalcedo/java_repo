package ec.gob.sri.movil.api.banner;

import java.io.Serializable;

import com.wordnik.swagger.annotations.ApiModel;
import com.wordnik.swagger.annotations.ApiModelProperty;

/**
 * @author gecl080213
 */
@ApiModel(value = "banner")
public class Banner implements Serializable {

    /**
     * Codigo de Serializacion
     */
    private static final long serialVersionUID = 3797017895615948897L;

    @ApiModelProperty(required = false, value = "imagen codificada en base64")
    private String imagen64;

    @ApiModelProperty(required = false, value = "url a la que apunta el banner")
    private String url;

    @ApiModelProperty(required = true, value = "identificador si la imagen que se renderiza es la predeterminada")
    private boolean predeterminado;

    public String getImagen64() {
        return imagen64;
    }

    public void setImagen64(String imagen64) {
        this.imagen64 = imagen64;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public boolean isPredeterminado() {
        return predeterminado;
    }

    public void setPredeterminado(boolean predeterminado) {
        this.predeterminado = predeterminado;
    }

}
