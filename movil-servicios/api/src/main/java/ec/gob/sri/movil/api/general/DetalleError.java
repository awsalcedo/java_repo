package ec.gob.sri.movil.api.general;

import com.wordnik.swagger.annotations.ApiModel;
import com.wordnik.swagger.annotations.ApiModelProperty;

import java.util.List;

/**
 * Clase encargada de presentar el detalle del error
 *
 * @author gecl080213
 */
@ApiModel(value = "detalleError")

public class DetalleError {

    @ApiModelProperty(required = false, value = "Codigo del error que esta siendo reportado")
    private String codigo;

    @ApiModelProperty(required = true, value = "Mensaje informativo acerca del error.")
    private String mensaje;

    @ApiModelProperty(required = false, value = "Coleccion adicional de detalles de error")
    private List<DetalleError> detalles;

    public DetalleError() {
    }

    public DetalleError(String codigo, String mensaje) {
        this.codigo = codigo;
        this.mensaje = mensaje;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public List<DetalleError> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleError> detalles) {
        this.detalles = detalles;
    }
}
