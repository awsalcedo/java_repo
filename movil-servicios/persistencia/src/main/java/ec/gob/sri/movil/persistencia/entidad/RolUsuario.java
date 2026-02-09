/*
 * RolUsuario.java
 *
 * Copyright (c) 2006 Servicio de Rentas Internas.
 * Todos los derechos reservados.
 */

package ec.gob.sri.movil.persistencia.entidad;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

/**
 */
@Entity
@Table(name = "AWB_ROLES_USUARIOS")
@SequenceGenerator(name = "AWB_SEQ_ROL_USUARIO", sequenceName = "AWB_SEQ_ROL_USUARIO", allocationSize = 1)
public class RolUsuario implements Serializable {

	private static final long serialVersionUID = 7476462290755413703L;

	private Long codigoUsuarioRol;
	private Date fechaInicio;
	private Date fechaFin;
	private String userNameIngresa;
	private String userNameActualiza;
	private Usuario usuario;
	private Rol rol;

	/**
	 * Contructor por defecto
	 */
	public RolUsuario() {
	}

	/**
	 * @return Returns the codigoRol.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "AWB_SEQ_ROL_USUARIO")
	@Column(name = "CODIGO_USUARIO_ROL")
	public Long getCodigoUsuarioRol() {
		return codigoUsuarioRol;
	}

	/**
	 * @param codigoUsuarioRol The codigoUsuarioRol to set.
	 */
	public void setCodigoUsuarioRol(Long codigoUsuarioRol) {
		this.codigoUsuarioRol = codigoUsuarioRol;
	}

	/**
	 * @return Returns the fechaFin.
	 */
	@Column(name = "FECHA_FIN")
	public Date getFechaFin() {
		return fechaFin;
	}

	/**
	 * @param fechaFin The fechaFin to set.
	 */
	public void setFechaFin(Date fechaFin) {
		this.fechaFin = fechaFin;
	}

	/**
	 * @return Returns the fechaInicio.
	 */
	@Column(name = "FECHA_INICIO")
	public Date getFechaInicio() {
		return fechaInicio;
	}

	/**
	 * @param fechaInicio The fechaInicio to set.
	 */
	public void setFechaInicio(Date fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	/**
	 * @return Returns the userNameActualiza.
	 */
	@Column(name = "USERNAME_ACTUALIZA")
	public String getUserNameActualiza() {
		return userNameActualiza;
	}

	/**
	 * @param userNameActualiza The userNameActualiza to set.
	 */
	public void setUserNameActualiza(String userNameActualiza) {
		this.userNameActualiza = userNameActualiza;
	}

	/**
	 * @return Returns the userNameIngresa.
	 */
	@Column(name = "USERNAME_INGRESA")
	public String getUserNameIngresa() {
		return userNameIngresa;
	}

	/**
	 * @param userNameIngresa The userNameIngresa to set.
	 */
	public void setUserNameIngresa(String userNameIngresa) {
		this.userNameIngresa = userNameIngresa;
	}

	/**
	 * @return Returns the rol.
	 */
	@ManyToOne()
	@JoinColumn(name = "CODIGO_ROL")
	public Rol getRol() {
		return rol;
	}

	/**
	 * @param rol The rol to set.
	 */
	public void setRol(Rol rol) {
		this.rol = rol;
	}

	/**
	 * @return Returns the usuario.
	 */
	@ManyToOne()
	@JoinColumn(name = "CODIGO_USUARIO")
	public Usuario getUsuario() {
		return usuario;
	}

	/**
	 * @param usuario The usuario to set.
	 */
	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}
}