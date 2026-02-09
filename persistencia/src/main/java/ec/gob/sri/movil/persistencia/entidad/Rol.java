/*
 * Rol.java
 *
 * Copyright (c) 2006 Servicio de Rentas Internas.
 * Todos los derechos reservados.
 */

package ec.gob.sri.movil.persistencia.entidad;

import javax.persistence.*;
import java.io.Serializable;

/**
 * Clase que refleja la tabla AWB_CATALOGO_ROLES
 *
 */
@Entity
@Table(name = "AWB_CATALOGO_ROLES")
public class Rol implements Serializable {

	private static final long serialVersionUID = 7476462290755413703L;

	private Long codigoRol;
	private String nombreRol;
	private String descripcion;
	private String automatico;
	private String estado;

	/**
	 * Constructor por defecto
	 */
	public Rol() {
	}

	/**
	 * @return Returns the codigoRol.
	 */
	@Id
	@Column(name = "CODIGO_ROL")
	public Long getCodigoRol() {
		return codigoRol;
	}

	/**
	 * @param codigoRol The codigoRol to set.
	 */
	public void setCodigoRol(Long codigoRol) {
		this.codigoRol = codigoRol;
	}

	/**
	 * @return Returns the estado.
	 */
	@Column(name = "ESTADO")
	public String getEstado() {
		return estado;
	}

	/**
	 * @param estado The estado to set.
	 */
	public void setEstado(String estado) {
		this.estado = estado;
	}

	/**
	 * @return Returns the automatico.
	 */
	@Column(name = "AUTOMATICO")
	public String getAutomatico() {
		return automatico;
	}

	/**
	 * @param automatico The automatico to set.
	 */
	public void setAutomatico(String automatico) {
		this.automatico = automatico;
	}

	/**
	 * @return Returns the descripcion.
	 */
	@Column(name = "DESCRIPCION")
	public String getDescripcion() {
		return descripcion;
	}

	/**
	 * @param descripcion The descripcion to set.
	 */
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	/**
	 * @return Returns the nombreRol.
	 */
	@Column(name = "NOMBRE_ROL")
	public String getNombreRol() {
		return nombreRol;
	}

	/**
	 * @param nombreRol The nombreRol to set.
	 */
	public void setNombreRol(String nombreRol) {
		this.nombreRol = nombreRol;
	}

}