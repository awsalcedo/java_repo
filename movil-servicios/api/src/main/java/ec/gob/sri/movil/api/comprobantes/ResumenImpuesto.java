package ec.gob.sri.movil.api.comprobantes;


/**
 * Created by vovm010815 on 17/02/2016.
 */
public class ResumenImpuesto {

    private String nombreImpuesto;
    private Double valorPorcentaje;
    private double baseImponible;
    private double valor;

    public ResumenImpuesto(String nombreImpuesto, Double valorPorcentaje, double baseImponible, double valor) {
        this.nombreImpuesto = nombreImpuesto;
        this.valorPorcentaje = valorPorcentaje;
        this.baseImponible = baseImponible;
        this.valor = valor;
    }


    public String getNombreImpuesto() {
        return nombreImpuesto;
    }

    public void setNombreImpuesto(String nombreImpuesto) {
        this.nombreImpuesto = nombreImpuesto;
    }

    public Double getValorPorcentaje() {
        return valorPorcentaje;
    }

    public void setValorPorcentaje(Double valorPorcentaje) {
        this.valorPorcentaje = valorPorcentaje;
    }

    public double getBaseImponible() {
        return baseImponible;
    }

    public void setBaseImponible(double baseImponible) {
        this.baseImponible = baseImponible;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
}
