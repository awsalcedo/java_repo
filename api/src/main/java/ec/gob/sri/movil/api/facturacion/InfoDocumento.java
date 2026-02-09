package ec.gob.sri.movil.api.facturacion;


import com.wordnik.swagger.annotations.ApiModel;
import com.wordnik.swagger.annotations.ApiModelProperty;
import ec.gob.sri.movil.api.comun.Tributario;
import ec.gob.sri.web.api.facturacion.AutorizacionTo;

import java.util.Date;
import java.util.List;

@ApiModel(value = "infoDocumento")
public class InfoDocumento {

    @ApiModelProperty(required = true, value = "Texto descriptivo de la obligación")
    private String estado;

    @ApiModelProperty(required = false, value = "Información del contribuyente que emite el documento")
    private Tributario contribuyente;

    @ApiModelProperty(required = true, value = "Indica si el documento se puede considerar como negociable o no")
    private Boolean negociable;

    @ApiModelProperty(required = false, value = "Fecha de caducidad de la autorización para la emision de documentos; Milisegundos")
    private Date fechaCaducidad;

    @ApiModelProperty(required = false, value = "Dirección donde se encuentra ubicado el establecimiento que emitió el documento")
    private String direccionEstablecimiento;

    @ApiModelProperty(required = false, value = "Código de la imprenta que elaboró los documentos")
    private String codigoImprenta;

    @ApiModelProperty(required = true, value = "Tipo de documento consultado: FAC -> 'FACTURA', NDV -> 'NOTA DE VENTA', " +
            "LCB -> 'LIQUIDACION DE COMPRA DE BIENES O PRESTACION DE SERVICIOS', NDC -> 'NOTAS DE CREDITO', NDD -> 'NOTAS DE DEBITO', " +
            "GDR -> 'GUIAS DE REMISION', CDR -> 'COMPROBANTE DE RETENCION', BEP -> 'BOLETOS O ENTRADAS A ESPECTACULOS PUBLICOS', " +
            "LCM -> 'LIQUIDACION DE COMPRA DE BIENES MUEBLES USADOS'")
    private String tipoDocumento;

    @ApiModelProperty(required = false, value = "Informacion del documento temporal")
    private List<Documento> documentosTemporales;

    @ApiModelProperty(required = false, value = "Informacion del documento de feria")
    private List<Documento> documentosFerias;
    
    @ApiModelProperty(required = false, value = "Documento válido")
    private Boolean documentoValido;
    
    @ApiModelProperty(required = false, value = "Fecha caducidad")
	private String fechaCaducidadDocumento;
    
    @ApiModelProperty(required = false, value = "Autorización")
	private AutorizacionTo autorizacionTo;
    

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Tributario getContribuyente() {
        return contribuyente;
    }

    public void setContribuyente(Tributario tributario) {
        this.contribuyente = tributario;
    }

    public Boolean getNegociable() {
        return negociable;
    }

    public void setNegociable(Boolean negociable) {
        this.negociable = negociable;
    }

    public Date getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(Date fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    public String getDireccionEstablecimiento() {
        return direccionEstablecimiento;
    }

    public void setDireccionEstablecimiento(String direccionEstablecimiento) {
        this.direccionEstablecimiento = direccionEstablecimiento;
    }

    public String getCodigoImprenta() {
        return codigoImprenta;
    }

    public void setCodigoImprenta(String codigoImprenta) {
        this.codigoImprenta = codigoImprenta;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public List<Documento> getDocumentosTemporales() {
        return documentosTemporales;
    }

    public void setDocumentosTemporales(List<Documento> documentosTemporales) {
        this.documentosTemporales = documentosTemporales;
    }

    public List<Documento> getDocumentosFerias() {
        return documentosFerias;
    }

    public void setDocumentosFerias(List<Documento> documentosFerias) {
        this.documentosFerias = documentosFerias;
    }

	public Boolean getDocumentoValido() {
		return documentoValido;
	}

	public void setDocumentoValido(Boolean documentoValido) {
		this.documentoValido = documentoValido;
	}

	public String getFechaCaducidadDocumento() {
		return fechaCaducidadDocumento;
	}

	public void setFechaCaducidadDocumento(String fechaCaducidadDocumento) {
		this.fechaCaducidadDocumento = fechaCaducidadDocumento;
	}

	public AutorizacionTo getAutorizacionTo() {
		return autorizacionTo;
	}

	public void setAutorizacionTo(AutorizacionTo autorizacionTo) {
		this.autorizacionTo = autorizacionTo;
	}
	
	

}
