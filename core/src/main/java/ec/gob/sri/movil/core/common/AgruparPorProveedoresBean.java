package ec.gob.sri.movil.core.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;

import ec.gob.sri.movil.api.comprobantes.AgrupacionProveedor;
import ec.gob.sri.movil.api.comprobantes.ComprobanteRecibidoCabecera;
import ec.gob.sri.movil.core.util.ComparadorAgrupacionProveedor;
import ec.gob.sri.movil.core.util.ComparadorCabceraFechaEmision;

/**
 * Created by vovm010815 on 11/02/2016.
 */

@Stateless
@LocalBean
public class AgruparPorProveedoresBean {

    public List<AgrupacionProveedor> agrupar(List<ComprobanteRecibidoCabecera> comprobantes){
        ConcurrentHashMap<String,AgrupacionProveedor> mapaAgrupacion = new ConcurrentHashMap<String,AgrupacionProveedor>();
        if(comprobantes!=null && !comprobantes.isEmpty()){
            for(ComprobanteRecibidoCabecera comprobante: comprobantes){

                AgrupacionProveedor agrupacion = mapaAgrupacion.get(comprobante.getRucEmisor());

                if(agrupacion==null){
                    agrupacion = crearAgrupacionProveedor(comprobante);
                    mapaAgrupacion.put(comprobante.getRucEmisor(), agrupacion);
                }
                    agrupacion.incluirComprobante(comprobante);
            }
        }
        List<AgrupacionProveedor> resultado = new ArrayList<>(mapaAgrupacion.values());
        ordenar(resultado);
        return resultado;
    }

	private AgrupacionProveedor crearAgrupacionProveedor(
			ComprobanteRecibidoCabecera comprobante) {
		return new AgrupacionProveedor(comprobante.getRazonSocialEmisor());
	}

    public void ordenar (List<AgrupacionProveedor> listaAgrupada){
        Collections.sort(listaAgrupada, new ComparadorAgrupacionProveedor());
        for(AgrupacionProveedor agrupacionProveedor: listaAgrupada){
            Collections.sort(agrupacionProveedor.getComprobantes(), crearComparadorCabceraFechaEmision());
        }
    }

	private ComparadorCabceraFechaEmision crearComparadorCabceraFechaEmision() {
		return new ComparadorCabceraFechaEmision(true);
	}

}
