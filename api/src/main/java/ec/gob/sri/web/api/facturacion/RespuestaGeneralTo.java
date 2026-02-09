/**
 * Clase RespuestaGeneralTo.java 10 de may. de 2018
 * Copyright 2018 Servicio de Rentas Internas.
 * Todos los derechos reservados.
 */
package ec.gob.sri.web.api.facturacion;


import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Clase que representa la abstraccion de una respuesta generica
 */
public class RespuestaGeneralTo {
	
	public MensajeServidor mensajeServidor;
	public List<Object> data;
	public Object objeto;

	private final Map<String, Object> contenido;

	public RespuestaGeneralTo() {
		this.contenido = new ConcurrentHashMap<>();
	}

	public MensajeServidor getMensajeServidor() {
		return mensajeServidor;
	}

	public void setMensajeServidor(MensajeServidor mensajeServidor) {
		this.mensajeServidor = mensajeServidor;
	}

	public List<Object> getData() {
		return data;
	}

	public void setData(List<Object> data) {
		this.data = data;
	}

	public Object getObjeto() {
		return objeto;
	}

	public void setObjeto(Object objeto) {
		this.objeto = objeto;
	}

	public Map<String, Object> getContenido() {
		return contenido;
	}
	
}
