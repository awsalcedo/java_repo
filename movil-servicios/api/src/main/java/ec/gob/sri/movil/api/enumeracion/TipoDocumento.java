package ec.gob.sri.movil.api.enumeracion;

import java.io.Serializable;

public enum TipoDocumento implements Serializable {

    FAC(1, "FACTURA"),
    NDV(2, "NOTA DE VENTA"),
    LCB(3, "LIQUIDACION DE COMPRA DE BIENES O PRESTACION DE SERVICIOS"),
    NDC(4, "NOTAS DE CREDITO"),
    NDD(5, "NOTAS DE DEBITO"),
    GDR(6, "GUIAS DE REMISION"),
    CDR(7, "COMPROBANTE DE RETENCION"),
    BEP(8, "BOLETOS O ENTRADAS A ESPECTACULOS PUBLICOS"),
    LCM(294, "LIQUIDACION DE COMPRA DE BIENES MUEBLES USADOS"),
    LCV(344, "LIQUIDACION DE COMPRA DE VEHICULOS USADOS"),
    AEV(345, "ACTA DE ENTREGA - RECEPCION DE VEHICULOS USADOS"),
    ABP(364, "ACTA DE ENTREGA - RECEPCION DE BOTELLAS PLASTICAS NO RETORNABLES DE PET");

    public Integer CODIGO;

    /**
     *
     */
    public String DESCRIPCION;

    /**
     * TipoDocumento constructor
     */
    private TipoDocumento(Integer CODIGO, String DESCRIPCION) {
        setCODIGO(CODIGO);
        setDESCRIPCION(DESCRIPCION);
    }

    /**
     * Return the TipoDocumento from a string value
     *
     * @return TipoDocumento enum object
     */
    public static TipoDocumento fromString(String value) {
        return valueOf(value);
    }

    /**
     * @return the CODIGO
     */
    public Integer getCODIGO() {
        return CODIGO;
    }

    /**
     * @param CODIGO the CODIGO to set
     */
    public void setCODIGO(Integer value) {
        this.CODIGO = value;
    }

    /**
     * Get the DESCRIPCION property
     *
     * @return String
     */
    public String getDESCRIPCION() {
        return DESCRIPCION;
    }

    /**
     * Set the DESCRIPCION property.
     *
     * @param value the new value
     */
    public void setDESCRIPCION(String value) {
        this.DESCRIPCION = value;
    }
}
