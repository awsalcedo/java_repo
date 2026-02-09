package ec.gob.sri.movil.api.enumeracion;

import java.io.Serializable;

/**
 * Enumerador para el Estado de una Respuesta
 *
 * @author gecl080213
 */
public enum Estado implements Serializable {

    /**
     * <p>
     * Campo con estado : ACT - activo
     * </p>
     */
    ACT("ACT", "ACTIVO"),

    /**
     * <p>
     * Campo con estado : INA - inactivo
     * </p>
     */
    INA("INA", "INACTIVO");

    public String CODIGO;

    /**
     *
     */
    public String DESCRIPCION;

    /**
     * EstadoRespuesta constructor
     */
    private Estado(String CODIGO, String DESCRIPCION) {
        setCODIGO(CODIGO);
        setDESCRIPCION(DESCRIPCION);
    }

    /**
     * Return the EstadoRespuesta from a string value
     *
     * @return EstadoRespuesta enum object
     */
    public static Estado fromString(String value) {
        return valueOf(value);
    }

    /**
     * @return the CODIGO
     */
    public String getCODIGO() {
        return CODIGO;
    }

    /**
     * @param CODIGO the CODIGO to set
     */
    public void setCODIGO(String value) {
        this.CODIGO = value;
    }

    /**
     * Get the DESCRIPCION property
     *
     * @return String
     */
    public String getDESCRIPCION() {
        return DESCRIPCION;
    }

    /**
     * Set the DESCRIPCION property.
     *
     * @param value the new value
     */
    public void setDESCRIPCION(String value) {
        this.DESCRIPCION = value;
    }
}
