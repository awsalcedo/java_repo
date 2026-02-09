package ec.gob.sri.movil.api.comprobantes;

import java.util.List;

public class DetalleLiquidacionCompra {

    private String clavesAcceso;
    private String razonSocialEmisor;
    private String nombreComercial;

    private Double totalSinImpuestos;
    private Double totalDescuentos;
    private Double importeTotal;

    private List<ResumenImpuesto> impuestos;

    public DetalleLiquidacionCompra(String clavesAcceso, String razonSocialEmisor, String nombreComercial,
                                    Double totalSinImpuestos, Double totalDescuentos, Double importeTotal) {
        this.clavesAcceso = clavesAcceso;
        this.razonSocialEmisor = razonSocialEmisor;
        this.nombreComercial = nombreComercial;
        this.totalSinImpuestos = totalSinImpuestos;
        this.totalDescuentos = totalDescuentos;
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

    public Double getTotalDescuentos() {
        return totalDescuentos;
    }

    public void setTotalDescuentos(Double totalDescuentos) {
        this.totalDescuentos = totalDescuentos;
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

    public String getClavesAcceso() {
        return clavesAcceso;
    }

    public void setClavesAcceso(String clavesAcceso) {
        this.clavesAcceso = clavesAcceso;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }
}
