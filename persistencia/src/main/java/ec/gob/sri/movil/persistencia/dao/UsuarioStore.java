/*
 * UsuarioDao.java
 *
 * Copyright (c) 2013 Servicio de Rentas Internas.
 * Todos los derechos reservados.
 */

package ec.gob.sri.movil.persistencia.dao;


import ec.gob.sri.movil.persistencia.entidad.Usuario;
import javax.ejb.Stateless;
import javax.persistence.*;
import java.util.List;

/**
 *
 * 
 * @author mapp190413
 * 
 */

@Stateless
public class UsuarioStore extends BaseCrudStore<Usuario, Long> {


	@PersistenceContext(unitName = "AdminWebPU")
	protected EntityManager gestorEntidadesAdmWeb;


	public String buscarEstadoUsuario(Long codigoUsuario) throws NoResultException {
		TypedQuery<String> query = gestorEntidadesAdmWeb.createNamedQuery("consultaEstadoUsuario", String.class);
		query.setParameter("codigoUsuario", codigoUsuario);
		return query.getSingleResult();
	}

	public List<String> buscarRolesUsuario(Long codigoUsuario) throws NoResultException {

		TypedQuery<String> query = gestorEntidadesAdmWeb.createNamedQuery("consultaRolesUsuario",String.class);
		query.setParameter("codigoUsuario", codigoUsuario);
		return query.getResultList();
	}

	public Usuario buscarUsuarioPorCodigo(Long codigoUsuario) throws NoResultException {
		TypedQuery<Usuario> query = gestorEntidadesAdmWeb.createNamedQuery("consultaUsuarioCodigo",Usuario.class);
		query.setParameter("codigoUsuario", codigoUsuario);
		return query.getSingleResult();
	}

	@Override
	protected EntityManager getGestorEntidades() {
		return gestorEntidadesAdmWeb;
	}

	@Override
	protected Class<Usuario> getTipoEntidad() {
		return Usuario.class;
	}
}
