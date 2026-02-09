package ec.gob.sri.movil.api.comprobantes;

import java.util.List;

/**
 * Created by vovm010815 on 17/02/2016.
 */
public class DetalleFactura {

    private String claveAcceso;
    private String razonSocialEmisor;
    private String nombreComercial;

    private Double totalSinImpuestos;
    private Double propina;
    private Double totalDescuento;
    private Double importeTotal;

    private List<ResumenImpuesto> impuestos;


    public DetalleFactura(String claveAcceso, String razonSocialEmisor, String nombreComercial,
                          Double totalSinImpuestos,Double propina, Double totalDescuento, Double importeTotal) {
        this.claveAcceso= claveAcceso;
        this.razonSocialEmisor = razonSocialEmisor;
        this.nombreComercial = nombreComercial;
        this.totalSinImpuestos = totalSinImpuestos;
        this.propina = propina;
        this.totalDescuento = totalDescuento;
        this.importeTotal = importeTotal;
    }

    public String getRazonSocialEmisor() {
        return razonSocialEmisor;
    }

    public void setRazonSocialEmisor(String razonSocialEmisor) {
        this.razonSocialEmisor = razonSocialEmisor;
    }

    public Double getTotalSinImpuestos() {
        return totalSinImpuestos;
    }

    public void setTotalSinImpuestos(Double totalSinImpuestos) {
        this.totalSinImpuestos = totalSinImpuestos;
    }

    public Double getTotalDescuento() {
        return totalDescuento;
    }

    public void setTotalDescuento(Double totalDescuento) {
        this.totalDescuento = totalDescuento;
    }

    public Double getImporteTotal() {
        return importeTotal;
    }

    public void setImporteTotal(Double importeTotal) {
        this.importeTotal = importeTotal;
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

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    public Double getPropina() {
        return propina;
    }

    public void setPropina(Double propina) {
        this.propina = propina;
    }
}
