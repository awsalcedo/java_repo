package ec.gob.sri.movil.core.util;


import ec.gob.sri.comprobantes.electronicos.api.enumeracion.CodigoTipoComprobante;


/**
 * Created by vovm010815 on 17/02/2016.
 */
public class UtilComprobantes {
    public static final Long FACTURA = CodigoTipoComprobante.FACTURA.getCodigoAdm();
    public static final Long COMPROBANTE_RETENCION = CodigoTipoComprobante.COMPROBANTE_RETENCION.getCodigoAdm();
    public static final Long NOTA_CREDITO = CodigoTipoComprobante.NOTA_CREDITO.getCodigoAdm();
    public static final Long NOTA_DEBITO = CodigoTipoComprobante.NOTA_DEBITO.getCodigoAdm();
    public static final Long GUIA_REMISION = CodigoTipoComprobante.GUIA_REMISION.getCodigoAdm();
    public static final Long LIQUIDACION_COMPRA = CodigoTipoComprobante.LIQUIDACION_COMPRA.getCodigoAdm();
}
