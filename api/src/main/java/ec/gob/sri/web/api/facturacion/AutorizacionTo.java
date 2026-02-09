/**
 * Clase AutorizacionTo.java 14 de may. de 2018
 * Copyright 2018 Servicio de Rentas Internas.
 * Todos los derechos reservados.
 */
package ec.gob.sri.web.api.facturacion;



/**
 * @author mesg071113
 *
 */
public class AutorizacionTo {
	
	private String textoValidezDocumento;
	private Boolean esDocumentoCategorizado;
	private Boolean regimenSEPS;

	public String getTextoValidezDocumento() {
		return textoValidezDocumento;
	}
	public void setTextoValidezDocumento(String textoValidezDocumento) {
		this.textoValidezDocumento = textoValidezDocumento;
	}
	public Boolean getEsDocumentoCategorizado() {
		return esDocumentoCategorizado;
	}
	public void setEsDocumentoCategorizado(Boolean esDocumentoCategorizado) {
		this.esDocumentoCategorizado = esDocumentoCategorizado;
	}
	public Boolean getRegimenSEPS() {
		return regimenSEPS;
	}
	public void setRegimenSEPS(Boolean regimenSEPS) {
		this.regimenSEPS = regimenSEPS;
	}

	

	
	
	
	
}
