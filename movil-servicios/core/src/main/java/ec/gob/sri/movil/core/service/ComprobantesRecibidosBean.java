package ec.gob.sri.movil.core.service;

import ec.gob.sri.comprobantes.electronicos.impl.consulta.RecuperacionComprobantesRecibidosBean;
import ec.gob.sri.comprobantes.electronicos.persistencia.dao.consultas.ParametroConsulta;
import ec.gob.sri.comprobantes.electronicos.persistencia.dto.ListaComprobantesRecibidosDTO;
import ec.gob.sri.comprobantes.electronicos.persistencia.dto.RecibidoDTO;
import ec.gob.sri.movil.api.comprobantes.AgrupacionProveedor;
import ec.gob.sri.movil.api.comprobantes.ComprobanteRecibidoCabecera;
import ec.gob.sri.movil.core.common.AgruparPorProveedoresBean;
import ec.gob.sri.movil.core.util.UtilComprobantes;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;
import java.text.ParseException;
import static java.util.logging.Level.*;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/**
 * Created by Victor Valencia on 27/01/2016.
 */

@Stateless
@TransactionAttribute(TransactionAttributeType.NEVER)
public class ComprobantesRecibidosBean {
    private static final Logger LOGGER = Logger.getLogger(ComprobantesRecibidosBean.class.getName());

    @Inject
    private AgruparPorProveedoresBean agruparPorProveedoresBean;

    @EJB(lookup = "java:global/comprobantes-electronicos/comprobantes-electronicos-impl/RecuperacionComprobantesRecibidosBean")
    private RecuperacionComprobantesRecibidosBean recuperacionComprobantesRecibidosBean;

    public List<AgrupacionProveedor> obtenerComprobantesRecibidos(String rucCedula, int anio, int mes,int tipoComprobante){

        ListaComprobantesRecibidosDTO listaRecibidos;
        List<RecibidoDTO> listaComprobantesRecbidos;
        ParametroConsulta parametrosBusqueda = new ParametroConsulta();
        parametrosBusqueda.setRuc(rucCedula);
        parametrosBusqueda.setAnio(anio);
        parametrosBusqueda.setMes(mes);
        parametrosBusqueda.setTipoComprobante(tipoComprobante);
        LOGGER.log(FINE,"Cedula/RUC =====:" + rucCedula);

        try {
            listaRecibidos = recuperacionComprobantesRecibidosBean.obtenerComprobantesRecibidos(parametrosBusqueda);
            listaComprobantesRecbidos = listaRecibidos.getListaComprobantes();
            return agruparPorProveedoresBean.agrupar(convertirRecibidoEnCabecera(listaComprobantesRecbidos));
        } catch (ParseException e) {
            LOGGER.log(SEVERE,e.getMessage(),e);
            return null;
        }
    }

    private List<ComprobanteRecibidoCabecera> convertirRecibidoEnCabecera(List<RecibidoDTO> listaComprobantesRecbidos) {
        List<ComprobanteRecibidoCabecera> listaResultado = new ArrayList<>();
        if(listaComprobantesRecbidos !=null && !listaComprobantesRecbidos.isEmpty()){
            for(RecibidoDTO recibido:listaComprobantesRecbidos){
                ComprobanteRecibidoCabecera cabecera = crearComprobanteRecibidoCabecera(recibido);
                cabecera.setEstablecimiento(recibido.getEstablecimiento());
                cabecera.setPuntoEmision(recibido.getPuntoEmision());

                if(UtilComprobantes.FACTURA.intValue()==recibido.getCodigoTipoDocumento()){
                    cabecera.setMontoTotal(recibido.getImporteTotal());
                }
                listaResultado.add(cabecera);
            }
        }
        return listaResultado;
    }

	private ComprobanteRecibidoCabecera crearComprobanteRecibidoCabecera(
			RecibidoDTO recibido) {
		return new ComprobanteRecibidoCabecera(recibido.getRucEmisor(), recibido.getRazonSocialEmisor(),
		        recibido.getFechaEmision(),recibido.getSecuencial(),recibido.getTipoDocumento(), recibido.getCodigoTipoDocumento(),recibido.getCodigoComprobanteRecibido());
	}
}
