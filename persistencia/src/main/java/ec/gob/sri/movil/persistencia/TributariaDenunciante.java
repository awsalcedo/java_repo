package ec.gob.sri.movil.persistencia;

public class TributariaDenunciante {
    private String tipoIdentificacion;
    private String identificacion;
    private String razonRegistrada;
    private String nombre;
    private String correo;
    private String telefono;
    private String revelarDatosPersonales;

    public String getTipoIdentificacion() {
        return tipoIdentificacion;
    }

    public void setTipoIdentificacion(String tipoIdentificacion) {
        this.tipoIdentificacion = tipoIdentificacion;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getRazonRegistrada() {
        return razonRegistrada;
    }

    public void setRazonRegistrada(String razonRegistrada) {
        this.razonRegistrada = razonRegistrada;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getRevelarDatosPersonales() {
        return revelarDatosPersonales;
    }

    public void setRevelarDatosPersonales(String revelarDatosPersonales) {
        this.revelarDatosPersonales = revelarDatosPersonales;
    }
}
