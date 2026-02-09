package ec.gob.sri.movil.api.comprobantes;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by vovm010815 on 11/02/2016.
 */
public class AgrupacionProveedor {

    private String razonSocial;
    private List<ComprobanteRecibidoCabecera> comprobantes;

    public AgrupacionProveedor(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public void incluirComprobante(ComprobanteRecibidoCabecera comprobante){

        if(comprobantes==null){
            comprobantes = new ArrayList<>();
        }
        comprobantes.add(comprobante);
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public List<ComprobanteRecibidoCabecera> getComprobantes() {
        return comprobantes;
    }

    public void setComprobantes(List<ComprobanteRecibidoCabecera> comprobantes) {
        this.comprobantes = comprobantes;
    }
}
