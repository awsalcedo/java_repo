package ec.gob.sri.movil.api.facturacion;

import java.util.Date;
import java.util.List;

import com.wordnik.swagger.annotations.ApiModel;
import com.wordnik.swagger.annotations.ApiModelProperty;

@ApiModel(value = "documento")
public class Documento {

    @ApiModelProperty(required = true, value = "Nombre del documento")
    private String nombreDocumento;

    @ApiModelProperty(required = true, value = "Numero de serie del documento; Formato xxx-xxx-xxxxxxxxxx")
    private String serie;

    @ApiModelProperty(required = false, value = "Fecha de incio de validez documento; Milisegundos, De interes cuando exista documentos para feria")
    private Date fechaIncio;

    @ApiModelProperty(required = false, value = "Fecha fin de validez documento; Milisegundos, De interes cuando exista documentos para feria o temporales")
    private Date fechaValidez;

    @ApiModelProperty(required = false, value = "Lugar del evento donde se emite el documento")
    private String lugarEvento;

    @ApiModelProperty(required = false, value = "Motivos por lo que se dio de baja o se utiliza temporalmente")
    private List<String> motivos;

    public String getNombreDocumento() {
        return nombreDocumento;
    }

    public void setNombreDocumento(String nombreDocumento) {
        this.nombreDocumento = nombreDocumento;
    }

    public String getSerie() {
        return serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public Date getFechaIncio() {
        return fechaIncio;
    }

    public void setFechaIncio(Date fechaIncio) {
        this.fechaIncio = fechaIncio;
    }

    public Date getFechaValidez() {
        return fechaValidez;
    }

    public void setFechaValidez(Date fechaValidez) {
        this.fechaValidez = fechaValidez;
    }

    public String getLugarEvento() {
        return lugarEvento;
    }

    public void setLugarEvento(String lugarEvento) {
        this.lugarEvento = lugarEvento;
    }

    public List<String> getMotivos() {
        return motivos;
    }

    public void setMotivos(List<String> motivos) {
        this.motivos = motivos;
    }
}
