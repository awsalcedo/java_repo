package ec.gob.sri.movil.core.service;


import ec.gob.sri.comprobantes.electronicos.api.enumeracion.Repositorio;
import ec.gob.sri.comprobantes.electronicos.impl.consulta.*;
import ec.gob.sri.comprobantes.electronicos.impl.util.ConfigSistemaBean;

import ec.gob.sri.movil.api.comprobantes.*;


import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Inject;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Created by vovm010815 on 17/02/2016.
 */
@Stateless
@TransactionAttribute(TransactionAttributeType.NEVER)
public class DetallesComprobantesRecibidosBean {


    @EJB(lookup = "java:global/comprobantes-electronicos/comprobantes-electronicos-impl/FacturaBean")
    private FacturaBean facturaBean;

    @EJB(lookup = "java:global/comprobantes-electronicos/comprobantes-electronicos-impl/GuiaRemisionBean")
    private GuiaRemisionBean guiaRemisionBean;

    @EJB(lookup = "java:global/comprobantes-electronicos/comprobantes-electronicos-impl/NotaDebitoBean")
    private NotaDebitoBean notaDebitoBean;

    @EJB(lookup = "java:global/comprobantes-electronicos/comprobantes-electronicos-impl/NotaCreditoBean")
    private NotaCreditoBean notaCreditoBean;

    @EJB(lookup = "java:global/comprobantes-electronicos/comprobantes-electronicos-impl/ComprobanteRetencionBean")
    private ComprobanteRetencionBean comprobanteRetencionBean;

    @EJB(lookup = "java:global/comprobantes-electronicos/comprobantes-electronicos-impl/LiquidacionCompraBean")
    private LiquidacionCompraBean liquidacionCompraBean;

    @EJB(lookup = "java:global/comprobantes-electronicos/comprobantes-electronicos-impl/ConfigSistemaBean")
    private ConfigSistemaBean configuracion;

    @Inject
    private ConversorComprobantesBean conversorComprobantesBean;



    public DetalleFactura obtenerFacturaComprobantePorComprobanteRecibido(Long codigoComprobanteRecibido, String fechaEmision) {
        Repositorio respositorio = determinarRepositorio(fechaEmision);
        if(respositorio==null) {
            return null;
        }else{
            return conversorComprobantesBean.convertir(facturaBean
                                                     .obtenerPorCodigoComprobante(codigoComprobanteRecibido, respositorio),fechaEmision);
        }
    }


    public DetalleNotaDeCredito obtenerNotaDeCreditoPorComprobanteRecibido(Long codigoComprobanteRecibido, String fechaEmision){
        Repositorio respositorio = determinarRepositorio(fechaEmision);
        if(respositorio==null) {
            return null;
        }else{
            return conversorComprobantesBean.convertir(notaCreditoBean
                                                      .obtenerPorComprobante(codigoComprobanteRecibido, respositorio),fechaEmision);
        }
    }


    public DetalleNotaDeDebito obtenerNotaDeDebitoPorComprobanteRecibido(Long codigoComprobanteRecibido, String fechaEmision){
        Repositorio respositorio = determinarRepositorio(fechaEmision);
        if(respositorio==null) {
            return null;
        }else{
            return conversorComprobantesBean.convertir(notaDebitoBean
                    .obtenerPorComprobante(codigoComprobanteRecibido, respositorio), fechaEmision);
        }
    }


    public DetalleComprobanteRetencion obtenerRetencionPorComprobanteRecibido(Long codigoComprobanteRecibido, String fechaEmision){
        Repositorio respositorio = determinarRepositorio(fechaEmision);
        if(respositorio==null) {
            return null;
        }else{
            return conversorComprobantesBean.convertir(comprobanteRetencionBean
                    .obtenerPorComprobante(codigoComprobanteRecibido, respositorio), fechaEmision);
        }

    }

    public DetalleGuiaRemision obtenerGuiaRemisionPorComprobanteRecibido(Long codigoComprobanteRecibido, String fechaEmision){
        Repositorio respositorio = determinarRepositorio(fechaEmision);
        if(respositorio==null) {
            return null;
        }else{
            return conversorComprobantesBean.convertir(guiaRemisionBean
                    .obtenerPorComprobante(codigoComprobanteRecibido, respositorio), fechaEmision);
        }

    }

    public DetalleLiquidacionCompra obtenerLiquidacionCompraPorComprobanteRecibido(Long codigoComprobanteRecibido, String fechaEmision){
        Repositorio respositorio = determinarRepositorio(fechaEmision);
        if(respositorio==null) {
            return null;
        }else{
            return conversorComprobantesBean.convertir(liquidacionCompraBean
                    .obtenerPorCodigoComprobante(codigoComprobanteRecibido, respositorio), fechaEmision);
        }

    }


    public Repositorio determinarRepositorio(String fechasStr) {
        Date fechaEmision;
        final Repositorio repositorio;

        try {
            fechaEmision = new SimpleDateFormat("dd/MM/yyyy").parse(fechasStr);
            if (fechaEmision.after(configuracion.getConfiguracion().getFechaParticion())) {

                repositorio = Repositorio.TRN;
            } else {

                repositorio = Repositorio.HST;
            }
            return repositorio;
        } catch (ParseException e) {
            return null;
        }



    }



}
