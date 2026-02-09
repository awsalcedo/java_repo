package ec.gob.sri.movil.core.exception;

public class ControladaException extends Exception{

	/**
	 * 
	 */
	private static final long serialVersionUID = -8579613191974672276L;

	public ControladaException (){
		
	}
	
	public ControladaException (String message, Throwable cause){
		super(message, cause);
	}
	
	public ControladaException (String message){
		super(message);
	}
	
	public ControladaException (Throwable cause){
		super(cause);
	}
}
