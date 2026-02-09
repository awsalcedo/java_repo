package ec.gob.sri.movil.api.comun;

import java.math.BigDecimal;

import com.wordnik.swagger.annotations.ApiModel;
import com.wordnik.swagger.annotations.ApiModelProperty;

/**
 * @author gecl080213
 */
@ApiModel(value = "detalleRubro")
public class DetalleRubro {

    @ApiModelProperty(required = true, value = "Descripcion del detalle del rubro o impuesto")
    private String descripcion;

    @ApiModelProperty(required = true, value = "Anio correspondiente al detalle del rubro presentado")
    private Integer anio;

    @ApiModelProperty(required = true, value = "Valor del rubro presentado")
    private BigDecimal valor;

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

}
