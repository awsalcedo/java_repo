package ec.gob.sri.movil.api.comprobantes;

import java.util.List;

/**
 * Created by vovm010815 on 17/02/2016.
 */
public class DetalleComprobanteRetencion{
    private String claveAcceso;
    private String razonSocialSujetoRetenido;
    private String identificacionSujetoRetenido;
    private List<ResumenImpuesto> impuestos;

        public DetalleComprobanteRetencion(String claveAcceso,String razonSocialSujetoRetenido,String identificacionSujetoRetenido) {
            this.claveAcceso = claveAcceso;
            this.razonSocialSujetoRetenido = razonSocialSujetoRetenido;
            this.identificacionSujetoRetenido = identificacionSujetoRetenido;
        }

    public List<ResumenImpuesto> getImpuestos() {
        return impuestos;
    }

    public void setImpuestos(List<ResumenImpuesto> impuestos) {
        this.impuestos = impuestos;
    }

    public String getClaveAcceso() {
            return claveAcceso;
        }

        public void setClaveAcceso(String claveAcceso) {
            this.claveAcceso = claveAcceso;
        }

    public String getRazonSocialSujetoRetenido() {
        return razonSocialSujetoRetenido;
    }

    public void setRazonSocialSujetoRetenido(String razonSocialSujetoRetenido) {
        this.razonSocialSujetoRetenido = razonSocialSujetoRetenido;
    }

    public String getIdentificacionSujetoRetenido() {
        return identificacionSujetoRetenido;
    }

    public void setIdentificacionSujetoRetenido(String identificacionSujetoRetenido) {
        this.identificacionSujetoRetenido = identificacionSujetoRetenido;
    }
}
