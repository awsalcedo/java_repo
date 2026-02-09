package ec.gob.sri.movil.api.renta;

import java.math.BigDecimal;

import com.wordnik.swagger.annotations.ApiModel;
import com.wordnik.swagger.annotations.ApiModelProperty;

@ApiModel(value = "impuestoRenta")
public class ImpuestoRenta {

    @ApiModelProperty(required = true, value = "Anio de declaracion del impuesto")
    private Short anio;

    @ApiModelProperty(required = true, value = "Codigo del Formulario utilizado para declarar el impuesto")
    private String formulario;

    @ApiModelProperty(required = true, value = "Descripcion del tipo de declaracion realizada")
    private String tipoDeclaracion;

    @ApiModelProperty(required = false, value = "Mensaje informativo presentado en lugar del valor")
    private String mensaje;

    @ApiModelProperty(required = true, value = "Monto de impuesto a la renta registrado")
    private BigDecimal montoRenta;

    @ApiModelProperty(required = true, value = "Monto del impuesto a la salida de divisas registrado.")
    private BigDecimal montoSalidaDivisas;

    public Short getAnio() {
        return anio;
    }

    public void setAnio(Short anio) {
        this.anio = anio;
    }

    public String getFormulario() {
        return formulario;
    }

    public void setFormulario(String formulario) {
        this.formulario = formulario;
    }

    public String getTipoDeclaracion() {
        return tipoDeclaracion;
    }

    public void setTipoDeclaracion(String tipoDeclaracion) {
        this.tipoDeclaracion = tipoDeclaracion;
    }

    public BigDecimal getMontoRenta() {
        return montoRenta;
    }

    public void setMontoRenta(BigDecimal montoRenta) {
        this.montoRenta = montoRenta;
    }

    public BigDecimal getMontoSalidaDivisas() {
        return montoSalidaDivisas;
    }

    public void setMontoSalidaDivisas(BigDecimal montoSalidaDivisas) {
        this.montoSalidaDivisas = montoSalidaDivisas;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

}
