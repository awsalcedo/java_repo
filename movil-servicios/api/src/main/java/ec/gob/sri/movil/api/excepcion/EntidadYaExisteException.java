package ec.gob.sri.movil.api.excepcion;

public class EntidadYaExisteException extends Exception {

    public EntidadYaExisteException(String message) {
        super(message);
    }

    public EntidadYaExisteException(String message, Exception e) {
        super(message, e);
    }

}
