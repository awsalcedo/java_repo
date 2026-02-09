package ec.gob.sri.movil.api.comun;

import java.util.Date;

import com.wordnik.swagger.annotations.ApiModel;
import com.wordnik.swagger.annotations.ApiModelProperty;

@ApiModel(value = "contribuyente")
public class Tributario {

    @ApiModelProperty(required = true, value = "Numero de identificacion del contribuyente")
    private String identificacion;

    @ApiModelProperty(required = true, value = "Razon social, o nombres y apellidos del contribuyente")
    private String denominacion;

    @ApiModelProperty(required = false, value = "Tipo del contribuyente, Persona Natural, Persona Juridica, No Registrado, etc. De interes en consulta de Impuesto a la Renta")
    private String tipo;

    @ApiModelProperty(required = false, value = "Clase de contribuyente por ejemplo especial, persona natural, otros")
    private String clase;

    @ApiModelProperty(required = true, value = "Tipo de identificacion cedula, pasaporte o ruc")
    private String tipoIdentificacion;

    @ApiModelProperty(required = false, value = "Número de resolucion por el cual se declara un contribuyente como especial")
    private String resolucion;

    @ApiModelProperty(required = false, value = "Nombre comercial del contribuyente")
    private String nombreComercial;

    @ApiModelProperty(required = false, value = "Direccion del local matriz del contribuyente")
    private String direccionMatriz;

    @ApiModelProperty(required = false, value = "Fecha a la cual se genera la informacion")
    private Date fechaInformacion;

    @ApiModelProperty(required = false, value = "Mensaje que se desee presentar")
    private String mensaje;

    @ApiModelProperty(required = false, value = "Estado actual del contribuyente")
    private String estado;

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getDenominacion() {
        return denominacion;
    }

    public void setDenominacion(String denominacion) {
        this.denominacion = denominacion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    /**
     * Clase del contribuyente Especial / Otros / Persona Natural
     *
     * @return
     */
    public String getClase() {
        return clase;
    }

    public void setClase(String clase) {
        this.clase = clase;
    }

    public String getResolucion() {
        return resolucion;
    }

    public void setResolucion(String resolucion) {
        this.resolucion = resolucion;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    public String getDireccionMatriz() {
        return direccionMatriz;
    }

    public void setDireccionMatriz(String direccionMatriz) {
        this.direccionMatriz = direccionMatriz;
    }

    public Date getFechaInformacion() {
        return fechaInformacion;
    }

    public void setFechaInformacion(Date fechaInformacion) {
        this.fechaInformacion = fechaInformacion;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getTipoIdentificacion() {
        return tipoIdentificacion;
    }

    public void setTipoIdentificacion(String tipoIdentificacion) {
        this.tipoIdentificacion = tipoIdentificacion;
    }

    /**
     * Tipo de Juridico ACTIVO / CANCELADO
     *
     * @return
     */
    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
