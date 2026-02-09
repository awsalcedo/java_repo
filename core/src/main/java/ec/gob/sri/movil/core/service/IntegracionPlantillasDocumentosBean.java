package ec.gob.sri.movil.core.service;

import java.io.ByteArrayOutputStream;
import java.util.Map;

import javax.ejb.EJB;
import javax.ejb.EJBTransactionRolledbackException;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;

import ec.gob.sri.movil.core.exception.ControladaException;
import ec.gob.sri.movil.core.exception.ErrorAplicacionException;
import ec.gob.sri.movil.core.util.Constantes;
import ec.gov.sri.plantillas.modelo.PlantillaDocumento;
import ec.gov.sri.plantillas.servicio.ServicioAdministracionDocumentosObtenerLocal;
import ec.gov.sri.plantillas.servicio.ServicioAdministracionGeneralLocal;

@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class IntegracionPlantillasDocumentosBean {

	@EJB(lookup = "java:global/genPlantillasDocumentos/ServicioAdministracionGeneralBean!ec.gov.sri.plantillas.servicio.ServicioAdministracionGeneralLocal")
	private ServicioAdministracionGeneralLocal servicioAdministracionGeneral;
	
	@EJB(lookup = "java:global/genPlantillasDocumentos/ServicioAdministracionDocumentosObtenerBean!ec.gov.sri.plantillas.servicio.ServicioAdministracionDocumentosObtenerLocal")	
	private ServicioAdministracionDocumentosObtenerLocal servicioAdministracionDocumentos;

	/**
	 * generar documento
	 * @param nombrePlantilla
	 * @param valores
	 * @param extensionArchivo
	 * @param ipServidorOpenOffice
	 * @param puertoServidorOpenOffice
	 * @return
	 * @throws ControladaException
	 */
	public ByteArrayOutputStream generarDocumento(String nombrePlantilla, Map<String, Object> valores, String extensionArchivo,
			String ipServidorOpenOffice, int puertoServidorOpenOffice) throws ControladaException {
		byte[] archivo = obtenerArchivoDePlantillaDocumento(nombrePlantilla);
		try {
			return servicioAdministracionGeneral.generarDocumento(valores,
					extensionArchivo, ipServidorOpenOffice,
					puertoServidorOpenOffice, archivo);
		} catch (EJBTransactionRolledbackException e) {
			throw new ErrorAplicacionException(Constantes.ERROR_GENERAR_DOCUMENTO,e);
		}
	}


	public byte[] obtenerArchivoDePlantillaDocumento(String nombrePlantilla) {
		PlantillaDocumento plantilla = servicioAdministracionDocumentos.obtenerPlantillasDocumentosPorAbreviacion(nombrePlantilla);
		return plantilla.getArchivoPlantillaDocumento();		
	}
	
}
