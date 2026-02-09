package ec.gob.sri.movil.core.exception;

import org.apache.log4j.Logger;


public class ErrorAplicacionException extends ControladaException{

	/**
	 * 
	 */
	private static final long serialVersionUID = 310706235244157747L;
	
	private static final Logger log = Logger.getLogger(ErrorAplicacionException.class);
	
	/**
	 * @param message
	 * @param cause
	 */
	public ErrorAplicacionException(String message, Throwable cause) {
		super(message, cause);
		log.info(message,cause);
	}
	
	public ErrorAplicacionException(String message, String mensajeSistema) {
		super(message);
		String strMensaje = message + " SISTEMA:" + mensajeSistema;
		log.info(strMensaje);
	}

	/**
	 * @param message
	 */
	public ErrorAplicacionException(String message) {
		super(message);
		log.info(message);
	}
	
	public ErrorAplicacionException(Throwable cause) {
		super(cause);
		log.info(cause);
	}

}
