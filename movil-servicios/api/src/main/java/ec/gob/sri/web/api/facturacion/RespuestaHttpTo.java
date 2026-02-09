/**
 * Clase RespuestaHttpTo.java 10 de may. de 2018
 * Copyright 2018 Servicio de Rentas Internas.
 * Todos los derechos reservados.
 */
package ec.gob.sri.web.api.facturacion;

import java.io.Serializable;

import javax.ws.rs.core.Response.Status.Family;

/**
 * Mapeo de objeto que retorna el servicio Rest de Parametro Ambiete
 * 
 * @author djlu030215
 *
 */
public class RespuestaHttpTo implements Serializable {

	private static final long serialVersionUID = 1335108451758766546L;

	private String respuesta;
	private int codigoRespuesta;
	private Family tipoRespuesta;
	private String contenidoEntidad;
	private Object objetoDeserealizado;

	/**
	 * Constructor
	 */
	public RespuestaHttpTo() {
	}

	/**
	 * @return the respuesta
	 */
	public String getRespuesta() {
		return respuesta;
	}

	/**
	 * @param respuesta
	 *            the respuesta to set
	 */
	public void setRespuesta(String respuesta) {
		this.respuesta = respuesta;
	}

	/**
	 * @return the codigoRespuesta
	 */
	public int getCodigoRespuesta() {
		return codigoRespuesta;
	}

	/**
	 * @param codigoRespuesta
	 *            the codigoRespuesta to set
	 */
	public void setCodigoRespuesta(int codigoRespuesta) {
		this.codigoRespuesta = codigoRespuesta;
	}

	/**
	 * @return the tipoRespuesta
	 */
	public Family getTipoRespuesta() {
		return tipoRespuesta;
	}

	/**
	 * @param tipoRespuesta
	 *            the tipoRespuesta to set
	 */
	public void setTipoRespuesta(Family tipoRespuesta) {
		this.tipoRespuesta = tipoRespuesta;
	}

	/**
	 * @return the contenidoEntidad
	 */
	public String getContenidoEntidad() {
		return contenidoEntidad;
	}

	/**
	 * @param contenidoEntidad
	 *            the contenidoEntidad to set
	 */
	public void setContenidoEntidad(String contenidoEntidad) {
		this.contenidoEntidad = contenidoEntidad;
	}

	/**
	 * @return the objetoDeserealizado
	 */
	public Object getObjetoDeserealizado() {
		return objetoDeserealizado;
	}

	/**
	 * @param objetoDeserealizado
	 *            the objetoDeserealizado to set
	 */
	public void setObjetoDeserealizado(Object objetoDeserealizado) {
		this.objetoDeserealizado = objetoDeserealizado;
	}

}
