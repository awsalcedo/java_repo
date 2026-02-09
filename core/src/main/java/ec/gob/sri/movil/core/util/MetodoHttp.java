package ec.gob.sri.movil.core.util;

/**
 * Created by Victor Valencia on 06/10/2015.
 */
public enum MetodoHttp {


    GET("GET"),
    POST ("POST"),
    PUT ("PUT"),
    DELETE ("DELETE"),
    HEAD ("HEAD"),
    OPTIONS ("OPTIONS");

    String descripcion;

    MetodoHttp(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
