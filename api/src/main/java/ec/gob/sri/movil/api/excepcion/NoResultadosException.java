package ec.gob.sri.movil.api.excepcion;

public class NoResultadosException extends Exception {

    public NoResultadosException(String message) {
        super(message);
    }

    public NoResultadosException(String message, Exception e) {
        super(message, e);
    }

}
