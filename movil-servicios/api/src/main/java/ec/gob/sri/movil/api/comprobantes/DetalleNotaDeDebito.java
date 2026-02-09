package ec.gob.sri.movil.api.comprobantes;

import java.util.List;

/**
 * Created by vovm010815 on 17/02/2016.
 */
public class DetalleNotaDeDebito {


    private String claveAcceso;
    private double totalSinImpuestos;
    private String razonSocial;
    private String nombreComercial;
    private double valorTotal;
    private List<ResumenImpuesto> impuestos;

    public DetalleNotaDeDebito(String claveAcceso, double totalSinImpuestos, String razonSocial,
                               String nombreComercial, double valorTotal) {
        this.claveAcceso = claveAcceso;
        this.totalSinImpuestos = totalSinImpuestos;
        this.razonSocial = razonSocial;
        this.nombreComercial = nombreComercial;
        this.valorTotal = valorTotal;
    }

    public String getClaveAcceso() {
        return claveAcceso;
    }

    public void setClaveAcceso(String claveAcceso) {
        this.claveAcceso = claveAcceso;
    }

    public double getTotalSinImpuestos() {
        return totalSinImpuestos;
    }

    public void setTotalSinImpuestos(double totalSinImpuestos) {
        this.totalSinImpuestos = totalSinImpuestos;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public List<ResumenImpuesto> getImpuestos() {
        return impuestos;
    }

    public void setImpuestos(List<ResumenImpuesto> impuestos) {
        this.impuestos = impuestos;
    }
}
