package ec.gob.sri.movil.api.matriculacion;

import java.math.BigDecimal;
import java.util.List;

import com.wordnik.swagger.annotations.ApiModel;
import com.wordnik.swagger.annotations.ApiModelProperty;

@ApiModel(value = "tasa")
public class Tasa {

    @ApiModelProperty(required = true, value = "Tipo de tasa aplicada; Nacional o Seccional")
    private String descripcion;

    @ApiModelProperty(required = false, value = "Listado de deudas")
    private List<Deuda> deudas;

    @ApiModelProperty(required = true, value = "Total por tasa en base a las deudas")
    private BigDecimal subtotal;

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public List<Deuda> getDeudas() {
        return deudas;
    }

    public void setDeudas(List<Deuda> deudas) {
        this.deudas = deudas;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }
}
