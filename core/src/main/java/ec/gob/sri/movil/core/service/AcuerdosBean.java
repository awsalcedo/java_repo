/*
 * AcuerdosService.java
 *
 * Copyright (c) 2013 Servicio de Rentas Internas.
 * Todos los derechos reservados.
 */

package ec.gob.sri.movil.core.service;

import ec.gob.sri.seguridad.claves.servicio.ejb3.EJB3ServicioAcuerdoMedios;
import ec.gob.sri.seguridad.claves.servicio.ejb3.EJB3ServicioDetalleAcuerdoMedios;

import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.persistence.NoResultException;
import static java.util.logging.Level.*;
import java.util.logging.Logger;

/**
 * Servicio de Integraion con Acuerdos Electronicos
 * 
 * @author rxvc120809
 * 
 */
@Stateless
@LocalBean
public class AcuerdosBean {

	private static final Logger LOGGER = Logger.getLogger(AcuerdosBean.class.getName());

	@EJB(mappedName = "java:global/acuerdos/EJB3ServicioAcuerdoMedios!ec.gob.sri.seguridad.claves.servicio.ejb3.EJB3ServicioAcuerdoMedios")
	private EJB3ServicioAcuerdoMedios servicioAcuerdoMedios;
	@EJB(mappedName = "java:global/acuerdos/EJB3ServicioDetalleAcuerdoMedios!ec.gob.sri.seguridad.claves.servicio.ejb3.EJB3ServicioDetalleAcuerdoMedios")
	private EJB3ServicioDetalleAcuerdoMedios servicioDetalleAcuerdo;

	/**
	 * Metodo verifica un Contribuyente ha aceptado los acuerdos electronocos.
	 * 
	 * @param codigoUsuario
	 * @return
	 */
	public boolean verificarAcuerdoFirmado(Long codigoUsuario) {
		long codigoDetalleAcuerdo = 0L;
		try {
			codigoDetalleAcuerdo = this.servicioDetalleAcuerdo.buscarAcuerdoVigente().getCodigoDetalleAcuerdo();
			LOGGER.log(FINE,"Codigo Detalle Ultimo Acuerdo: "+ codigoDetalleAcuerdo);
			LOGGER.log(FINE,"Codigo Usuario: " +codigoUsuario);
			boolean aceptoUltimo= this.servicioAcuerdoMedios.validarAceptacionActual(codigoUsuario, codigoDetalleAcuerdo);
			LOGGER.log(FINE,"Aceptacion Ultimo: " +aceptoUltimo);

			if (aceptoUltimo) {
				return true;
			}
		} catch (NoResultException e) {
			return false;
		}
		return false;
	}

	/**
	 * @param servicioAcuerdoMedios the servicioAcuerdoMedios to set
	 */
	public void setServicioAcuerdoMedios(EJB3ServicioAcuerdoMedios servicioAcuerdoMedios) {
		this.servicioAcuerdoMedios = servicioAcuerdoMedios;
	}

	/**
	 * @param servicioDetalleAcuerdo the servicioDetalleAcuerdo to set
	 */
	public void setServicioDetalleAcuerdo(EJB3ServicioDetalleAcuerdoMedios servicioDetalleAcuerdo) {
		this.servicioDetalleAcuerdo = servicioDetalleAcuerdo;
	}


}
