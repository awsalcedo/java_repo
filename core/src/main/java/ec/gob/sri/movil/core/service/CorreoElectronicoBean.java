package ec.gob.sri.movil.core.service;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;

import ec.gob.sri.movil.core.cache.ParametrosCacheManager;
import ec.gob.sri.movil.core.exception.ControladaException;
import ec.gob.sri.movil.core.exception.CorreoNoEnviadoException;
import ec.gob.sri.movil.core.util.Constantes;
import ec.gob.sri.movil.core.util.ImagenUtil;
import ec.gov.sri.parametroambiente.model.ParametroAmbiente;

@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class CorreoElectronicoBean {

	@Inject
	private IntegracionPlantillasDocumentosBean integracionPlantillasDocumentosBean; 
	
	@Inject
	private IntegracionMensajesBean integracionMensajesBean;
	
	@Inject
    private ParametrosCacheManager parametrosCacheManager;
	
	@Inject
    private ImagenUtil imagenUtil;
	
	private static final String EXTENSION_ADJUNTO = "jpg";
	
	
	public void enviarCorreoElectronicoContribuyente (Map<String, Object> mapaContenidoCorreo, String tipoAcuseRecibo) 
			throws ControladaException, CorreoNoEnviadoException {
		
		
		ParametroAmbiente ipOpenOffice = parametrosCacheManager.obtenerParametroAmbiente(Constantes.IP_MAQ_SER_OPENOFFICE);
		ParametroAmbiente puertoOpenOffice = parametrosCacheManager.obtenerParametroAmbiente(Constantes.PUERTO_MAQ_SER_OPENOFFICE);
		
		String nombrePlantilla = null;
		String identificadorMensaje = null;
		switch (tipoAcuseRecibo) {
		case "DA":
			nombrePlantilla = Constantes.MOV_DENUNCIA_ADMINISTRATIVA;
			identificadorMensaje = Constantes.IDENTIFICADOR_MENSAJE_ADMINISTRATIVA;
			break;
		case "DT":
			nombrePlantilla = Constantes.MOV_DENUNCIA_TRIBUTARIA;
			identificadorMensaje = Constantes.IDENTIFICADOR_MENSAJE_TRIBUTARIA;
			break;
		case "QJ":
			nombrePlantilla = Constantes.MOV_QUEJA;
			identificadorMensaje = Constantes.IDENTIFICADOR_MENSAJE_QUEJA;
			break;
		case "SG":
			nombrePlantilla = Constantes.MOV_SUGERENCIA;
			identificadorMensaje = Constantes.IDENTIFICADOR_MENSAJE_SUGERENCIA;
			break;
		case "FL":
			nombrePlantilla = Constantes.MOV_FELICITACION;
			identificadorMensaje = Constantes.IDENTIFICADOR_MENSAJE_FELICITACION;
			break;
		default:
			nombrePlantilla = Constantes.MOV_FELICITACION;
			identificadorMensaje = Constantes.IDENTIFICADOR_MENSAJE_FELICITACION;
			break;
		}
		
		//OBTIENE LA PLANTILLA DE LA BDD 
		
		String[] parametrosOpenOffice = {ipOpenOffice.getValor(), puertoOpenOffice.getValor()};
		
		ByteArrayOutputStream archivoTextoSimple = generarPlantillaParaEnvioCorreo(parametrosOpenOffice, nombrePlantilla,  
				Constantes.FORMATO_HTML, mapaContenidoCorreo);
		List<String> listaDirecciones = new ArrayList<String>();
		String correoElectronico = (String) mapaContenidoCorreo.get(Constantes.EMAIL);
		listaDirecciones.add(correoElectronico);
		integracionMensajesBean.enviarCorreo(identificadorMensaje, archivoTextoSimple.toByteArray(), 
				listaDirecciones,identificadorMensaje, listaDirecciones, null, null);

	}
	
	public void enviarCorreoElectronicoZonal (Map<String, Object> mapaContenidoCorreo, String tipoAcuseRecibo, String adjunto) 
			throws ControladaException, CorreoNoEnviadoException {
		
		ParametroAmbiente ipOpenOffice = parametrosCacheManager.obtenerParametroAmbiente(Constantes.IP_MAQ_SER_OPENOFFICE);
		ParametroAmbiente puertoOpenOffice = parametrosCacheManager.obtenerParametroAmbiente(Constantes.PUERTO_MAQ_SER_OPENOFFICE);

		String nombrePlantilla = null;
		String identificadorMensaje = null;
		switch (tipoAcuseRecibo) {
		case "DA":
			nombrePlantilla = Constantes.MOV_ZONAL_DENUNCIA_ADMINISTRATIVA;
			identificadorMensaje = Constantes.IDENTIFICADOR_MENSAJE_ZONAL_ADMINISTRATIVA;
			break;
		case "DT":
			nombrePlantilla = Constantes.MOV_ZONAL_DENUNCIA_TRIBUTARIA;
			identificadorMensaje = Constantes.IDENTIFICADOR_MENSAJE_ZONAL_TRIBUTARIA;
			break;
		case "QJ":
			nombrePlantilla = Constantes.MOV_ZONAL_QUEJA;
			identificadorMensaje = Constantes.IDENTIFICADOR_MENSAJE_ZONAL_QUEJA;
			break;
		case "SG":
			nombrePlantilla = Constantes.MOV_ZONAL_SUGERENCIA;
			identificadorMensaje = Constantes.IDENTIFICADOR_MENSAJE_ZONAL_SUGERENCIA;
			break;
		case "FL":
			nombrePlantilla = Constantes.MOV_ZONAL_FELICITACION;
			identificadorMensaje = Constantes.IDENTIFICADOR_MENSAJE_ZONAL_FELICITACION;
			break;
		default:
			nombrePlantilla = Constantes.MOV_ZONAL_FELICITACION;
			identificadorMensaje = Constantes.IDENTIFICADOR_MENSAJE_ZONAL_FELICITACION;
			break;
		}
		
		String[] parametrosOpenOffice = {ipOpenOffice.getValor(), puertoOpenOffice.getValor()};
		
		ByteArrayOutputStream archivoTextoSimple = generarPlantillaParaEnvioCorreo(parametrosOpenOffice, nombrePlantilla,  
				Constantes.FORMATO_HTML, mapaContenidoCorreo);
		
		List<String> listaDirecciones = new ArrayList<String>();
		String correoElectronico = (String) mapaContenidoCorreo.get(Constantes.EMAIL);
		listaDirecciones.add(correoElectronico);
		
		String extensionAdjunto = null;
		byte[] imagenAdjunta = null;
		if(adjunto != null){
			
			//Recibo sin la codificacion base64 en jpeg
			extensionAdjunto = EXTENSION_ADJUNTO;
			imagenAdjunta = imagenUtil.base64AImage(adjunto);   
			  
		}
		
		integracionMensajesBean.enviarCorreo(identificadorMensaje, archivoTextoSimple.toByteArray(), 
				listaDirecciones,identificadorMensaje, listaDirecciones, imagenAdjunta, extensionAdjunto);
		
	}
	 
	public ByteArrayOutputStream generarPlantillaParaEnvioCorreo(String[] parametrosOpenOffice, String nombrePlantilla, String formatoArchivo, 
			Map<String, Object> mapaContenidoCorreo) 
			throws ControladaException {
		ConcurrentHashMap<String, Object> mapaParametrosPlantilla = new ConcurrentHashMap<String, Object>();
		mapaParametrosPlantilla = setearParametrosPlantillaDocumento(mapaParametrosPlantilla, parametrosOpenOffice[0], parametrosOpenOffice[1]);
		
		ByteArrayOutputStream plantilla = new ByteArrayOutputStream();
		try {
			plantilla = generarDocumento(nombrePlantilla, mapaContenidoCorreo, formatoArchivo, mapaParametrosPlantilla);
		} catch (ControladaException e) {
			throw new ControladaException(
					String.format("Error al generar la plantilla de acuse de recibo para la identificacion %s", 
							(String) mapaContenidoCorreo.get(Constantes.EMAIL)), e);
		}
		return plantilla;
	}
	
	public ConcurrentHashMap<String, Object> setearParametrosPlantillaDocumento(ConcurrentHashMap<String, Object> mapaParametrosPlantilla, String IP, String puerto){
		mapaParametrosPlantilla.put(Constantes.IP_MAQ_SER_OPENOFFICE, IP);
		mapaParametrosPlantilla.put(Constantes.PUERTO_MAQ_SER_OPENOFFICE, Integer.parseInt(puerto));
		return mapaParametrosPlantilla;
	}
	
	public ByteArrayOutputStream generarDocumento(String abreviacionPlantilla, Map<String, Object> mapaContenidoCorreo, String formatoArchivo,
			Map<String, Object> mapaParametrosPlantilla) throws ControladaException {
		ByteArrayOutputStream plantilla = new ByteArrayOutputStream();
		try {
			//nombre de la plantilla, datos a insertar en la plantilla, formato pdf, ip open, puerto open
			plantilla = integracionPlantillasDocumentosBean.generarDocumento(abreviacionPlantilla, 
					mapaContenidoCorreo, 
					formatoArchivo, 
					mapaParametrosPlantilla.get(Constantes.IP_MAQ_SER_OPENOFFICE).toString(), 
					Integer.valueOf(mapaParametrosPlantilla.get(Constantes.PUERTO_MAQ_SER_OPENOFFICE).toString()));
		} catch (ControladaException e) {
			throw new ControladaException(e.getMessage(), e);
		}
		return plantilla;
	}
	
}
