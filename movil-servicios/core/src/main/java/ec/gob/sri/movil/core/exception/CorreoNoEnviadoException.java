package ec.gob.sri.movil.core.exception;

public class CorreoNoEnviadoException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2508531996234836898L;
	
	public CorreoNoEnviadoException() {
		
	}
	
	public CorreoNoEnviadoException(String message, Throwable cause){
		super(message, cause);
	}
	
	public CorreoNoEnviadoException(String message){
		super(message);
	}
	
	public CorreoNoEnviadoException(Throwable cause){
		super(cause);
	}

}
