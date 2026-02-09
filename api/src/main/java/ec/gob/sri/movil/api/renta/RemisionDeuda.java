package ec.gob.sri.movil.api.renta;

import java.math.BigDecimal;
import java.util.List;

public class RemisionDeuda {

    private BigDecimal total;
    private String mensaje;
    private List<Detalle> detalle;
    private List<Detalle> beneficios;

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setDetalle(List<Detalle> detalle) {
        this.detalle = detalle;
    }

    public List<Detalle> getDetalle() {
        return detalle;
    }

    public List<Detalle> getBeneficios() {
        return beneficios;
    }

    public void setBeneficios(List<Detalle> benficios) {
        this.beneficios = benficios;
    }
}
