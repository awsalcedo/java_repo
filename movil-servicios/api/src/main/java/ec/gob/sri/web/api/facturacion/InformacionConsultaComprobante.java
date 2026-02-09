/**
 * Clase InformacionConsultaComprobante.java 10 de may. de 2018
 * Copyright 2018 Servicio de Rentas Internas.
 * Todos los derechos reservados.
 */
package ec.gob.sri.web.api.facturacion;

/**
 * @author mesg071113
 *
 */
import java.util.Date;

/**
 * @author mesg071113
 *
 */
public class InformacionConsultaComprobante {
	
	private Date fechaEmision;
	private String numeroAutorizacion;
	private String ruc;
	private String tipoDocumento;
	private String numeroDocumento;
	private String establecimiento;
	private String puntoEmision;
	private String documento;
	private String fechaEmisionComprobante;
	private Long codigoTipoDocumento;


	public String getNumeroAutorizacion() {
		return numeroAutorizacion;
	}
	public void setNumeroAutorizacion(String numeroAutorizacion) {
		this.numeroAutorizacion = numeroAutorizacion;
	}
	
	public String getRuc() {
		return ruc;
	}
	public void setRuc(String ruc) {
		this.ruc = ruc;
	}
	
	public String getTipoDocumento() {
		return tipoDocumento;
	}
	public void setTipoDocumento(String tipoDocumento) {
		this.tipoDocumento = tipoDocumento;
	}
	
	public String getNumeroDocumento() {
		return numeroDocumento;
	}
	public void setNumeroDocumento(String numeroDocumento) {
		this.numeroDocumento = numeroDocumento;
	}
	public String getEstablecimiento() {
		return establecimiento;
	}
	public void setEstablecimiento(String establecimiento) {
		this.establecimiento = establecimiento;
	}
	public String getPuntoEmision() {
		return puntoEmision;
	}
	public void setPuntoEmision(String puntoEmision) {
		this.puntoEmision = puntoEmision;
	}
	public String getDocumento() {
		return documento;
	}
	public void setDocumento(String documento) {
		this.documento = documento;
	}
	public Date getFechaEmision() {
		return fechaEmision;
	}
	public void setFechaEmision(Date fechaEmision) {
		this.fechaEmision = fechaEmision;
	}
	public String getFechaEmisionComprobante() {
		return fechaEmisionComprobante;
	}
	public void setFechaEmisionComprobante(String fechaEmisionComprobante) {
		this.fechaEmisionComprobante = fechaEmisionComprobante;
	}
	public Long getCodigoTipoDocumento() {
		return codigoTipoDocumento;
	}
	public void setCodigoTipoDocumento(Long codigoTipoDocumento) {
		this.codigoTipoDocumento = codigoTipoDocumento;
	}

	
	
}