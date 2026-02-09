package ec.gob.sri.movil.api.comprobantes;

import com.wordnik.swagger.annotations.ApiModel;
import com.wordnik.swagger.annotations.ApiModelProperty;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Created by vovm010815 on 02/02/2016.
 */
@ApiModel(value = "comprobanteRecibidoCabecera")
public class ComprobanteRecibidoCabecera{

    @ApiModelProperty(required = true, value = "Ruc del emisor del comprobante")
    private String rucEmisor;
    @ApiModelProperty(required = true, value = "Nombre o razon social del emisor del comprobante")
    private String razonSocialEmisor;
    @ApiModelProperty(required = true, value = "Ruc del emisor del comprobante")
    private Double montoTotal;
    @ApiModelProperty(required = true, value = "Fecha de la emision del comprobante")
    private Date fechaEmision;
    @ApiModelProperty(required = true, value = "Numero del establecimiento donde se emitio el comprobante")
    private String establecimiento;
    @ApiModelProperty(required = true, value = "Punto de emision del comprobante")
    private String puntoEmision;
    @ApiModelProperty(required = true, value = "Secuencial del comprobante")
    private String secuencial;
    @ApiModelProperty(required = true, value = "tipo del comprobante")
    private String tipoComprobante;
    @ApiModelProperty(required = true, value = "codigo del tipo del comprobante")
    private Integer codigoTipoDocumento;
    @ApiModelProperty(required = true, value = "Codigo de comprobante recibido")
    private Long codigoComprobanteRecibido;


    private static final SimpleDateFormat formatoFecha= new SimpleDateFormat("dd/MM/yyyy");

    public ComprobanteRecibidoCabecera(String rucEmisor, String razonSocialEmisor, Date fechaEmision,String secuencial,
                                       String tipoComprobante,Integer codigoTipoDocumento ,Long codigoComprobanteRecibido) {
        this.rucEmisor = rucEmisor;
        this.razonSocialEmisor = razonSocialEmisor;
        this.fechaEmision = fechaEmision;
        this.secuencial = secuencial;
        this.tipoComprobante = tipoComprobante;
        this.codigoTipoDocumento=codigoTipoDocumento;
        this.codigoComprobanteRecibido = codigoComprobanteRecibido;
    }

    public String getRucEmisor() {
        return rucEmisor;
    }

    public void setRucEmisor(String rucEmisor) {
        this.rucEmisor = rucEmisor;
    }

    public String getRazonSocialEmisor() {
        return razonSocialEmisor;
    }

    public Double getMontoTotal() {
        return montoTotal;
    }

    public void setMontoTotal(Double montoTotal) {
        this.montoTotal = montoTotal;
    }

    public Date getFechaEmision() {
        return fechaEmision;
    }

    public String getFechaEmisionFormato(){
        return formatoFecha.format(fechaEmision);
    }

    public void setFechaEmision(Date fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public String getTipoComprobante() {
        return tipoComprobante;
    }

    public void setTipoComprobante(String tipoComprobante) {
        this.tipoComprobante = tipoComprobante;
    }

    public Long getCodigoComprobanteRecibido() {
        return codigoComprobanteRecibido;
    }

    public void setCodigoComprobanteRecibido(Long codigoComprobanteRecibido) {
        this.codigoComprobanteRecibido = codigoComprobanteRecibido;
    }

    public void setRazonSocialEmisor(String razonSocialEmisor) {
        this.razonSocialEmisor = razonSocialEmisor;
    }

    public String getEstablecimiento() {
        return establecimiento;
    }

    public void setEstablecimiento(String establecimiento) {
        this.establecimiento = establecimiento;
    }

    public String getPuntoEmision() {
        return puntoEmision;
    }

    public void setPuntoEmision(String puntoEmision) {
        this.puntoEmision = puntoEmision;
    }

    public String getSecuencial() {
        return secuencial;
    }

    public void setSecuencial(String secuencial) {
        this.secuencial = secuencial;
    }

    public Integer getCodigoTipoDocumento() {
        return codigoTipoDocumento;
    }

    public void setCodigoTipoDocumento(Integer codigoTipoDocumento) {
        this.codigoTipoDocumento = codigoTipoDocumento;
    }
}
