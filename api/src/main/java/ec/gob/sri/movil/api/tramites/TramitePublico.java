package ec.gob.sri.movil.api.tramites;

import com.wordnik.swagger.annotations.ApiModel;
import com.wordnik.swagger.annotations.ApiModelProperty;

import java.util.Date;

@ApiModel(value = "Trámite Público")
public class TramitePublico {

    @ApiModelProperty(value = "Numero de tramite")
    private String numeroTramite;
    @ApiModelProperty(value = "Fecha de ingreso del tramite")
    private Date fechaIngreso;
    @ApiModelProperty(value = "Descripcion del estado actual")
    private String estado;
    @ApiModelProperty(value = "Detalle del estado actual")
    private String detalle;
    @ApiModelProperty(value = "Fecha de corte del estado del tramite")
    private Date fechaCorte;

    private TramitePublico() {
        // Requerido por Jackson
    }

    public TramitePublico(final String numeroTramite, final Date fechaIngreso, final String estado, final String detalle, Date fechaCorte) {
        this.numeroTramite = numeroTramite;
        this.fechaIngreso = fechaIngreso;
        this.estado = estado;
        this.detalle = detalle;
        this.fechaCorte = fechaCorte;
    }

    public String getNumeroTramite() {
        return numeroTramite;
    }

    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    public String getEstado() {
        return estado;
    }

    public String getDetalle() {
        return detalle;
    }

    public Date getFechaCorte() {
        return fechaCorte;
    }
}
