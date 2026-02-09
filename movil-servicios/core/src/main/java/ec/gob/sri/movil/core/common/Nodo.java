package ec.gob.sri.movil.core.common;

public class Nodo {

    private static final int FACTOR_HASH = 31;
    private final String direccionIp;
    private final int puerto;

    public Nodo(final String direccionIp, final int puerto) {
        this.direccionIp = direccionIp;
        this.puerto = puerto;
    }

    @Override
    public boolean equals(final Object otroObjeto) {
        if (this == otroObjeto) {
            return true;
        }
        if (otroObjeto == null || getClass() != otroObjeto.getClass()) {
            return false;
        }
        final Nodo nodo = (Nodo) otroObjeto;
        if (puerto != nodo.puerto) {
            return false;
        }
        return direccionIp.equals(nodo.direccionIp);

    }

    @Override
    public int hashCode() {
        int result = direccionIp.hashCode();
        result = FACTOR_HASH * result + puerto;
        return result;
    }

    @Override
    public String toString() {
        return direccionIp + ":" + puerto;
    }

    public String getDireccionIp() {
        return direccionIp;
    }

    public int getPuerto() {
        return puerto;
    }
}
