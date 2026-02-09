package ec.gob.sri.movil.api.renta;

public class Remision {

    private Deudas deudas;
    private Deudas impugnaciones;
    private String mensajeFechaFactor;

    public Deudas getDeudas() {
        return deudas;
    }

    public void setDeudas(Deudas deudas) {
        this.deudas = deudas;
    }

    public void setImpugnaciones(Deudas impugnaciones) {
        this.impugnaciones = impugnaciones;
    }

    public Deudas getImpugnaciones() {
        return impugnaciones;
    }

    public String getMensajeFechaFactor() {
        return mensajeFechaFactor;
    }

    public void setMensajeFechaFactor(String mensajeFechaFactor) {
        this.mensajeFechaFactor = mensajeFechaFactor;
    }


}
