package ec.gob.sri.movil.api.renta;

import com.wordnik.swagger.annotations.ApiModel;
import com.wordnik.swagger.annotations.ApiModelProperty;

import ec.gob.sri.movil.api.comun.Rubro;
import ec.gob.sri.movil.api.comun.Tributario;

@ApiModel(value = "infoDeuda")
public class InfoDeuda {

    @ApiModelProperty(required = true, value = "Objeto con informacion del contribuyente")
    private Tributario contribuyente;

    @ApiModelProperty(required = false, value = "Rubro por deudas")
    private Rubro deuda;

    @ApiModelProperty(required = false, value = "Rubro por impugnaciones")
    private Rubro impugnacion;
    private Remision remision;

    public Tributario getContribuyente() {
        return contribuyente;
    }

    public void setContribuyente(Tributario contribuyente) {
        this.contribuyente = contribuyente;
    }

    public Rubro getDeuda() {
        return deuda;
    }

    public void setDeuda(Rubro deuda) {
        this.deuda = deuda;
    }

    public Rubro getImpugnacion() {
        return impugnacion;
    }

    public void setImpugnacion(Rubro impugnacion) {
        this.impugnacion = impugnacion;
    }

    public void setRemision(Remision remision) {
        this.remision = remision;
    }

    public Remision getRemision() {
        return remision;
    }
}
