package ec.gob.sri.movil.api.facturacion;

import java.util.List;

import com.wordnik.swagger.annotations.ApiModel;
import com.wordnik.swagger.annotations.ApiModelProperty;

@ApiModel(value = "obligacion")
public class Obligacion {

    @ApiModelProperty(required = true, value = "Texto descriptivo de la obligacion")
    private String descripcion;

    @ApiModelProperty(required = false, value = "Periodos en los cuales aplica la oblicacion")
    private List<String> periodos;

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public List<String> getPeriodos() {
        return periodos;
    }

    public void setPeriodos(List<String> periodos) {
        this.periodos = periodos;
    }
}
