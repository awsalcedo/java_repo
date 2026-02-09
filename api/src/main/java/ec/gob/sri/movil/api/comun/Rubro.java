package ec.gob.sri.movil.api.comun;

import java.math.BigDecimal;
import java.util.List;

import com.wordnik.swagger.annotations.ApiModel;
import com.wordnik.swagger.annotations.ApiModelProperty;

/**
 * @author gecl080213
 */
@ApiModel(value = "rubro")
public class Rubro {

    @ApiModelProperty(required = true, value = "Descripcion del rubro por el cual se carga un valor")
    private String descripcion;

    @ApiModelProperty(required = true, value = "Valor del rubro o impuesto")
    private BigDecimal valor;

    @ApiModelProperty(required = true, value = "Periodo fiscal al que pertenece el impuesto")
    private String periodoFiscal;

    @ApiModelProperty(required = false, value = "Beneficiario del impuesto")
    private String beneficiario;

    @ApiModelProperty(required = false, value = "Listado de detalles en los que se basa el rubro")
    private List<DetalleRubro> detallesRubro;

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public String getPeriodoFiscal() {
        return periodoFiscal;
    }

    public void setPeriodoFiscal(String periodoFiscal) {
        this.periodoFiscal = periodoFiscal;
    }

    public String getBeneficiario() {
        return beneficiario;
    }

    public void setBeneficiario(String beneficiario) {
        this.beneficiario = beneficiario;
    }

    public List<DetalleRubro> getDetallesRubro() {
        return detallesRubro;
    }

    public void setDetallesRubro(List<DetalleRubro> detallesRubro) {
        this.detallesRubro = detallesRubro;
    }
}
