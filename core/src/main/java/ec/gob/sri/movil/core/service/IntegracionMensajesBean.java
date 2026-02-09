package ec.gob.sri.movil.core.service;

import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;

import ec.gob.sri.movil.core.exception.CorreoNoEnviadoException;
import ec.gov.sri.mensajes.gestion.servicio.ServicioMensajesInternetLocal;
import ec.gov.sri.mensajes.util.exception.MailInicializarException;
import ec.gov.sri.mensajes.util.exception.MailNoEnviadoException;

@Stateless
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class IntegracionMensajesBean {

	private static final String CHAR_SET = "UTF-8";
	private static final String NOMBRE_ADJUNTO = "adjuntoMovil";

	@EJB(lookup = "java:global/genMensajes/genMensajes/ServicioMensajesInternetBean!ec.gov.sri.mensajes.gestion.servicio.ServicioMensajesInternetLocal")
	private ServicioMensajesInternetLocal servicioMensajesInternet;
	
	/**
	 * enviar correo electronico
	 * @param identificadorConfiguracionMensaje
	 * @param cuerpoMail
	 * @param mails
	 * @param asunto
	 * @param mailsConCopia
	 * @param adjunto 
	 * @param extensionArchivoAdjunto 
	 * @throws CorreoNoEnviadoException
	 */
	public void enviarCorreo(String identificadorConfiguracionMensaje,  
			byte[] cuerpoMail, List<String> mails, String asunto, List<String> mailsConCopia, byte[] adjunto, String extensionArchivoAdjunto)
			throws CorreoNoEnviadoException {
		
		try {
			String nombreAdjunto = null;
			if(adjunto != null){
				nombreAdjunto = NOMBRE_ADJUNTO;
			}
			this.servicioMensajesInternet.enviarExternoBuzonMasivo(cuerpoMail, identificadorConfiguracionMensaje, mails, CHAR_SET, adjunto, nombreAdjunto, extensionArchivoAdjunto, null, mails);
		} catch (MailInicializarException | MailNoEnviadoException mailException) {
			
			throw new CorreoNoEnviadoException(String.format("Error al enviar el correo de acuse de recibo para la identificacion %s", 
					mails.get(0)), mailException);
		}
	}
}
