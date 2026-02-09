package ec.gob.sri.movil.persistencia;

public class TributariaDenuncia {
    private String tipoDenuncia;
    private String descripcionTipoDenuncia;
    private String bien;
    private String precio;
    private String fechaAdquisicion;
    private String formaPago;
    private String descripcion;
    private String adjuntos;
    private String documentacionAdicional;

    public String getTipoDenuncia() {
        return tipoDenuncia;
    }

    public void setTipoDenuncia(String tipoDenuncia) {
        this.tipoDenuncia = tipoDenuncia;
    }

    public String getDescripcionTipoDenuncia() {
        return descripcionTipoDenuncia;
    }

    public void setDescripcionTipoDenuncia(String descripcionTipoDenuncia) {
        this.descripcionTipoDenuncia = descripcionTipoDenuncia;
    }

    public String getBien() {
        return bien;
    }

    public void setBien(String bien) {
        this.bien = bien;
    }

    public String getPrecio() {
        return precio;
    }

    public void setPrecio(String precio) {
        this.precio = precio;
    }

    public String getFechaAdquisicion() {
        return fechaAdquisicion;
    }

    public void setFechaAdquisicion(String fechaAdquisicion) {
        this.fechaAdquisicion = fechaAdquisicion;
    }

    public String getFormaPago() {
        return formaPago;
    }

    public void setFormaPago(String formaPago) {
        this.formaPago = formaPago;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getAdjuntos() {
        return adjuntos;
    }

    public void setAdjuntos(String adjuntos) {
        this.adjuntos = adjuntos;
    }

    public String getDocumentacionAdicional() {
        return documentacionAdicional;
    }

    public void setDocumentacionAdicional(String documentacionAdicional) {
        this.documentacionAdicional = documentacionAdicional;
    }
}
