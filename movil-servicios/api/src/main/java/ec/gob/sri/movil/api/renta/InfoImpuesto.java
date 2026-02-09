package ec.gob.sri.movil.api.renta;

import java.util.List;

import com.wordnik.swagger.annotations.ApiModel;
import com.wordnik.swagger.annotations.ApiModelProperty;

import ec.gob.sri.movil.api.comun.Tributario;

@ApiModel(value = "infoImpuesto")
public class InfoImpuesto {

    @ApiModelProperty(required = true, value = "Objeto con informacion del contribuyente")
    private Tributario contribuyente;

    @ApiModelProperty(required = false, value = "Arreglo de objetos con informacion de los impuestos declarados por el contribuyente")
    private List<ImpuestoRenta> impuestos;

    public Tributario getContribuyente() {
        return contribuyente;
    }

    public void setContribuyente(Tributario contribuyente) {
        this.contribuyente = contribuyente;
    }

    public List<ImpuestoRenta> getImpuestos() {
        return impuestos;
    }

    public void setImpuestos(List<ImpuestoRenta> impuestos) {
        this.impuestos = impuestos;
    }

}
