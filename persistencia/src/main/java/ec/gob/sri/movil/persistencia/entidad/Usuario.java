/*
 * Usuario.java
 *
 * Copyright (c) 2006 Servicio de Rentas Internas.
 * Todos los derechos reservados.
 */

package ec.gob.sri.movil.persistencia.entidad;

import java.io.Serializable;
import java.util.Collection;

import javax.persistence.*;


@Entity
@Table(name = "AWB_USUARIOS")
@NamedQueries({
@NamedQuery(name = "consultaUsuarioPorTipoYCedRUC", query="SELECT usr FROM Usuario usr WHERE usr.numeroRucCedula=:numeroRucCedula and usr.tipoUsuario=:tipoUsuario and usr.estado in (:estados) "),
@NamedQuery(name = "consultaEstadoUsuario", query="SELECT usr.estado FROM Usuario usr WHERE usr.codigoUsuario=:codigoUsuario"),
@NamedQuery(name = "consultaRolesUsuario", query="SELECT distinct r.rol.nombreRol FROM Usuario usr inner join usr.rolesUsuarios r WHERE usr.codigoUsuario=:codigoUsuario"),
@NamedQuery(name = "consultaUsuarioCodigo", query="SELECT usr FROM Usuario usr WHERE usr.codigoUsuario=:codigoUsuario")})
public class Usuario implements Serializable {

	private static final long serialVersionUID = 7476462290755413703L;

	@Id
	@Column(name = "CODIGO_USUARIO")
	private Long codigoUsuario;

	@Column(name = "NUMERO_RUC_CEDULA")
	private String numeroRucCedula;

	@Column(name = "CLAVE")
	private String clave;

	@Column(name = "TIPO_USUARIO")
	private String tipoUsuario;

	@Column(name = "ESTADO")
	private String estado;

	@OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	private Collection<RolUsuario> rolesUsuarios;

	@Column(name = "CODIGO_PERSONA")
	private Long codigoPersona;

	@Column(name = "IDENTIFICADOR_USUARIO_ADICIONA")
	private String identificadorUsuarioAdicional;

	@Column(name = "TIPO_IDENTIFICACION_ADICIONAL")
	private String tipoIdentificacionAdicional;

	public String toString(){

		return numeroRucCedula + "  "+codigoUsuario;

	}


	/**
	 * Contructor por defecto
	 */
	public Usuario() {
	}

	/**
	 * @return Returns the codigoUsuario.
	 */
	public Long getCodigoUsuario() {
		return codigoUsuario;
	}

	/**
	 * @param codigoUsuario The codigoUsuario to set.
	 */
	public void setCodigoUsuario(Long codigoUsuario) {
		this.codigoUsuario = codigoUsuario;
	}

	public String getNumeroRucCedula() {
		return numeroRucCedula;
	}

	public void setNumeroRucCedula(String numeroRucCedula) {
		this.numeroRucCedula = numeroRucCedula;
	}

	/**
	 * @return Returns the clave.
	 */
	public String getClave() {
		return clave;
	}

	/**
	 * @param clave The clave to set.
	 */
	public void setClave(String clave) {
		this.clave = clave;
	}

	/**
	 * @return Returns the estado.
	 */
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
	 * @return Returns the tipoUsuario.
	 */
	public String getTipoUsuario() {
		return tipoUsuario;
	}

	/**
	 * @param tipoUsuario The tipoUsuario to set.
	 */
	public void setTipoUsuario(String tipoUsuario) {
		this.tipoUsuario = tipoUsuario;
	}

	/**
	 * @return Returns the rolesUsuarios.
	 */
	public Collection<RolUsuario> getRolesUsuarios() {
		return rolesUsuarios;
	}

	/**
	 * @param rolesUsuarios The rolesUsuarios to set.
	 */
	public void setRolesUsuarios(Collection<RolUsuario> rolesUsuarios) {
		this.rolesUsuarios = rolesUsuarios;
	}

	/**
	 * @return el codigoPersona
	 */
	public Long getCodigoPersona() {
		return codigoPersona;
	}

	/**
	 * @param codigoPersona el codigoPersona a establecer
	 */
	public void setCodigoPersona(Long codigoPersona) {
		this.codigoPersona = codigoPersona;
	}

	/**
	 * @return el identificadorUsuarioAdicional
	 */
	public String getIdentificadorUsuarioAdicional() {
		return identificadorUsuarioAdicional;
	}

	/**
	 * @param identificadorUsuarioAdicional el identificadorUsuarioAdicional a establecer
	 */
	public void setIdentificadorUsuarioAdicional(String identificadorUsuarioAdicional) {
		this.identificadorUsuarioAdicional = identificadorUsuarioAdicional;
	}

	/**
	 * @return el tipoIdentificacionAdicional
	 */
	public String getTipoIdentificacionAdicional() {
		return tipoIdentificacionAdicional;
	}

	/**
	 * @param tipoIdentificacionAdicional el tipoIdentificacionAdicional a establecer
	 */
	public void setTipoIdentificacionAdicional(String tipoIdentificacionAdicional) {
		this.tipoIdentificacionAdicional = tipoIdentificacionAdicional;
	}


}