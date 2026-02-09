package ec.gob.sri.movil.api.matriculacion;

import java.math.BigDecimal;
import java.util.Date;

import com.wordnik.swagger.annotations.ApiModelProperty;

public class Matricula {

    @ApiModelProperty(required = false, value = "Fecha de la ultima matricula; Milisegundos")
    private Date fechaUltimaMatricula;

    @ApiModelProperty(required = false, value = "Fecha de caducidad de la matricula; Milisegundos")
    private Date fechaCaducidadMatricula;

    @ApiModelProperty(required = false, value = "Canton donde se efectuo la matriculacion")
    private String cantonMatricula;

    @ApiModelProperty(required = false, value = "Fecha de la ultima revision vehicular; Milisegundos")
    private Date fechaRevision;

    @ApiModelProperty(required = false, value = "Valor total de la matricula")
    private BigDecimal total;
    
    @ApiModelProperty(required = false, value = "Informacion adicional del vehiculo")
    private String informacion;
    
    @ApiModelProperty(required = true, value = "Estado del vehiculo")
    private String estadoAuto;
    
    @ApiModelProperty(required = true, value = "Mensaje motivo del vehiculo")
    private String mensajeMotivoAuto;

    public String getInformacion() {
		return informacion;
	}

	public void setInformacion(String informacion) {
		this.informacion = informacion;
	}

	public Date getFechaUltimaMatricula() {
        return fechaUltimaMatricula;
    }

    public void setFechaUltimaMatricula(Date fechaUltimaMatricula) {
        this.fechaUltimaMatricula = fechaUltimaMatricula;
    }

    public Date getFechaCaducidadMatricula() {
        return fechaCaducidadMatricula;
    }

    public void setFechaCaducidadMatricula(Date fechaCaducidadMatricula) {
        this.fechaCaducidadMatricula = fechaCaducidadMatricula;
    }

    public String getCantonMatricula() {
        return cantonMatricula;
    }

    public void setCantonMatricula(String cantonMatricula) {
        this.cantonMatricula = cantonMatricula;
    }

    public Date getFechaRevision() {
        return fechaRevision;
    }

    public void setFechaRevision(Date fechaRevision) {
        this.fechaRevision = fechaRevision;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }
    
    public String getEstadoAuto() {
		return estadoAuto;
	}

	public void setEstadoAuto(String estadoAuto) {
		this.estadoAuto = estadoAuto;
	}
	
	public String getMensajeMotivoAuto() {
		return mensajeMotivoAuto;
	}

	public void setMensajeMotivoAuto(String mensajeMotivoAuto) {
		this.mensajeMotivoAuto = mensajeMotivoAuto;
	}
}
