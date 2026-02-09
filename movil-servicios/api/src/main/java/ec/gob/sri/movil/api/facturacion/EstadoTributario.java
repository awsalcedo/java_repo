package ec.gob.sri.movil.api.facturacion;

import java.util.List;

import com.wordnik.swagger.annotations.ApiModel;
import com.wordnik.swagger.annotations.ApiModelProperty;

@ApiModel(value = "estadoConsulta")
public class EstadoTributario {

    @ApiModelProperty(required = true, value = "Numero de RUC del contribuyente")
    private String ruc;

    @ApiModelProperty(required = true, value = "Razon social del contribuyente")
    private String razonSocial;

    @ApiModelProperty(required = true, value = "Mensaje que explica el estado tributario del contribuyente")
    private String descripcion;

    @ApiModelProperty(required = true, value = "Tiempo de vigencia autorizado para los documentos emitidos por el contribuyente")
    private String plazoVigenciaDoc;

    @ApiModelProperty(required = true, value = "Tipo del contribuyente segun el SRI")
    private String claseContribuyente;

    @ApiModelProperty(required = false, value = "Coleccion de obligaciones pendientes del contribuyente")
    private List<Obligacion> obligacionesPendientes;

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getPlazoVigenciaDoc() {
        return plazoVigenciaDoc;
    }

    public void setPlazoVigenciaDoc(String plazoVigenciaDoc) {
        this.plazoVigenciaDoc = plazoVigenciaDoc;
    }

    public String getClaseContribuyente() {
        return claseContribuyente;
    }

    public void setClaseContribuyente(String claseContribuyente) {
        this.claseContribuyente = claseContribuyente;
    }

    public List<Obligacion> getObligacionesPendientes() {
        return obligacionesPendientes;
    }

    public void setObligacionesPendientes(List<Obligacion> obligacionesPendientes) {
        this.obligacionesPendientes = obligacionesPendientes;
    }
}
