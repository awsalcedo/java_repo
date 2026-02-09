package ec.gob.sri.movil.api.matriculacion;

import java.math.BigDecimal;

public class BeneficioRemision {

    private String titulo;
    private BigDecimal valor;
    private String detalle;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }


}
