package ec.gob.sri.movil.core.service;

import ec.gob.sri.comprobantes.electronicos.api.modelo.ListaBaseImpuesto;
import ec.gob.sri.comprobantes.electronicos.api.modelo.BaseImpuesto;
import ec.gob.sri.comprobantes.electronicos.persistencia.entidades.comprobantes.factura.FacturaNormalizada;
import ec.gob.sri.comprobantes.electronicos.persistencia.entidades.comprobantes.guia.remision.GuiaRemisionNormalizada;
import ec.gob.sri.comprobantes.electronicos.persistencia.entidades.comprobantes.nota.credito.NotaCreditoNormalizada;
import ec.gob.sri.comprobantes.electronicos.persistencia.entidades.comprobantes.nota.debito.NotaDebitoNormalizada;
import ec.gob.sri.comprobantes.electronicos.persistencia.entidades.comprobantes.retencion.ComprobanteRetencionNormalizado;
import ec.gob.sri.comprobantes.electronicos.persistencia.entidades.comprobantes.retencion.ImpuestoRetenidoNormalizado;
import ec.gob.sri.movil.api.comprobantes.*;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;

import java.util.ArrayList;
import java.util.List;

import static java.util.logging.Level.INFO;

import java.util.logging.Logger;

/**
 * Created by vovm010815 on 17/02/2016.
 */

@Stateless
@TransactionAttribute(TransactionAttributeType.NEVER)
public class ConversorComprobantesBean {

    private static final Logger LOGGER = Logger.getLogger(ConversorComprobantesBean.class.getName());

    public DetalleFactura convertir(FacturaNormalizada facturaOriginal,String fechaEmision){

        DetalleFactura detalleFactura= new DetalleFactura(facturaOriginal.getInfoTributaria().getClaveAcceso(),
                                          facturaOriginal.getInfoTributaria().getRazonSocial(),
                                          facturaOriginal.getInfoTributaria().getNombreComercial(),
                                          facturaOriginal.getInfoFactura().getTotalSinImpuestos(),
                                          facturaOriginal.getInfoFactura().getPropina(),
                                          facturaOriginal.getInfoFactura().getTotalDescuento(),
                                          facturaOriginal.getInfoFactura().getImporteTotal());
        detalleFactura.setImpuestos(crearListaResumenImpuestos(facturaOriginal));
        return detalleFactura;

    }

    public DetalleNotaDeCredito convertir(NotaCreditoNormalizada notaCreditoOriginal, String fechaEmision){

        DetalleNotaDeCredito detalleNotaDeCredito = new DetalleNotaDeCredito(notaCreditoOriginal.getInfoTributaria().getClaveAcceso(),
                                                        notaCreditoOriginal.getInfoNotaCredito().getTotalSinImpuestos(),
                                                        notaCreditoOriginal.getInfoTributaria().getRazonSocial(),
                                                        notaCreditoOriginal.getInfoTributaria().getNombreComercial(),
                                                        notaCreditoOriginal.getInfoNotaCredito().getValorModificacion());

        detalleNotaDeCredito.setImpuestos(crearListaResumenImpuestos(notaCreditoOriginal));
        return detalleNotaDeCredito;
    }


    public DetalleNotaDeDebito convertir(NotaDebitoNormalizada notaDebitoOriginal, String fechaEmision){

        DetalleNotaDeDebito detalleNotaDeDebito = new DetalleNotaDeDebito(notaDebitoOriginal.getInfoTributaria().getClaveAcceso(),
                                                      notaDebitoOriginal.getInfoNotaDebito().getTotalSinImpuestos(),
                                                      notaDebitoOriginal.getInfoTributaria().getRazonSocial(),
                                                      notaDebitoOriginal.getInfoTributaria().getNombreComercial(),
                                                      notaDebitoOriginal.getInfoNotaDebito().getValorTotal());

        detalleNotaDeDebito.setImpuestos(crearListaResumenImpuestos(notaDebitoOriginal));
        return detalleNotaDeDebito;

    }

    public DetalleComprobanteRetencion convertir(ComprobanteRetencionNormalizado comprobanteRetencionOriginal, String fechaEmision){
        List<ResumenImpuesto> listaImpuestos = new ArrayList<>();
        DetalleComprobanteRetencion detalleComprobanteRetencion =
                new DetalleComprobanteRetencion(comprobanteRetencionOriginal.getInfoTributaria().getClaveAcceso(),
                        comprobanteRetencionOriginal.getInfoRetencion().getRazonSocialSujetoRetenido(),
                        comprobanteRetencionOriginal.getInfoRetencion().getIdentificacionSujetoRetenido());

        if(comprobanteRetencionOriginal.getImpuestos()!=null && !comprobanteRetencionOriginal.getImpuestos().isEmpty()){
            for(ImpuestoRetenidoNormalizado impuesto: comprobanteRetencionOriginal.getImpuestos()){
                ResumenImpuesto resumenImpuesto = crearResumenImpuesto(impuesto);
                listaImpuestos.add(resumenImpuesto);
            }
        }
        detalleComprobanteRetencion.setImpuestos(listaImpuestos);
        return detalleComprobanteRetencion;

    }

	private ResumenImpuesto crearResumenImpuesto(
			ImpuestoRetenidoNormalizado impuesto) {
		return new ResumenImpuesto(impuesto.getNombreImpuesto(), impuesto.getPorcentajeRetenido(),
		        impuesto.getBaseImponible(), impuesto.getValorRetenido());
	}

    public DetalleGuiaRemision convertir(GuiaRemisionNormalizada guiaResmisionOriginal, String fechaEmision){

        return  new DetalleGuiaRemision();

    }

    public <T extends ListaBaseImpuesto> List<ResumenImpuesto> crearListaResumenImpuestos(T comprobante){
        LOGGER.log(INFO," entro crearListaResumenImpuestos : " );

        if(comprobante.getListaBaseImpuestos() == null || comprobante.getListaBaseImpuestos().isEmpty()){
            LOGGER.log(INFO," Impuestos nulos o vacios" );
            return null;
        }else{
            LOGGER.log(INFO,"Impuestos : " +comprobante.getListaBaseImpuestos().size());
            List<ResumenImpuesto> listaImpuestos = new ArrayList<>();
            for(BaseImpuesto impuesto: comprobante.getListaBaseImpuestos()){
                LOGGER.log(INFO,"Entra for " +impuesto.getNombreImpuesto());
                LOGGER.log(INFO, "getValorPorcentaje"+ impuesto.getValorPorcentaje());
                LOGGER.log(INFO, "getBaseImponible"+ impuesto.getBaseImponible());
                LOGGER.log(INFO, "getValor"+ impuesto.getValor());
                ResumenImpuesto resumenImpuesto = crearResumenImpuesto(impuesto);
                listaImpuestos.add(resumenImpuesto);
            }
            return listaImpuestos;
        }

    }

	private ResumenImpuesto crearResumenImpuesto(BaseImpuesto impuesto) {
		return new ResumenImpuesto(impuesto.getNombreImpuesto(), impuesto.getValorPorcentaje(),
		                impuesto.getBaseImponible(), impuesto.getValor());
	}
}