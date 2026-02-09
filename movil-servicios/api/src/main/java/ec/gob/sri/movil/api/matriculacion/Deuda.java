package ec.gob.sri.movil.api.matriculacion;

import java.math.BigDecimal;
import java.util.List;

import com.wordnik.swagger.annotations.ApiModel;
import com.wordnik.swagger.annotations.ApiModelProperty;

import ec.gob.sri.movil.api.comun.Rubro;

@ApiModel(value = "deuda")
public class Deuda {

    @ApiModelProperty(required = true, value = "Descripcion de la deuda; Traspaso de Dominio, Valor Matricula, etc")
    private String descripcion;

    @ApiModelProperty(required = true, value = "Listado de Rubros a pagar")
    private List<Rubro> rubros;

    @ApiModelProperty(required = true, value = "Total por deuda de los rubros")
    private BigDecimal subtotal;

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public List<Rubro> getRubros() {
        return rubros;
    }

    public void setRubros(List<Rubro> rubros) {
        this.rubros = rubros;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }
}
