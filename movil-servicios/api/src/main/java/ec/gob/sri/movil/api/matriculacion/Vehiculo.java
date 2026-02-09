package ec.gob.sri.movil.api.matriculacion;

import com.wordnik.swagger.annotations.ApiModel;
import com.wordnik.swagger.annotations.ApiModelProperty;

import java.util.Date;
import java.util.List;

@ApiModel(value = "vehiculo")
public class Vehiculo extends Matricula {

    @ApiModelProperty(required = true, value = "Numero de placa del vehiculo")
    private String placa;

    @ApiModelProperty(required = true, value = "Registro de Matriculacion Vehicular o Certificado de Produccion Nacional")
    private String camvCpn;

    @ApiModelProperty(required = false, value = "Cilindraje del vehiculo")
    private Float cilindraje;

    @ApiModelProperty(required = false, value = "Fecha de compra del vehiculo; Milisegundos")
    private Date fechaCompra;

    @ApiModelProperty(required = false, value = "Anio en el que se efectuo el ultimo pago de impuestos")
    private Short anioUltimoPago;

    @ApiModelProperty(required = true, value = "Marca del vehiculo")
    private String marca;

    @ApiModelProperty(required = true, value = "Modelo del vehiculo")
    private String modelo;

    @ApiModelProperty(required = true, value = "Anio asociado al modelo del vehiculo")
    private Short anioModelo;

    @ApiModelProperty(required = true, value = "Pais de fabricacion")
    private String paisFabricacion;

    @ApiModelProperty(required = true, value = "Tipo de vehiculo; Ej.: Automovil, Jeep, etc")
    private String clase;

    @ApiModelProperty(required = false, value = "Tipo de servicio del vehiculo; Ej.: Particular, Alquiler, etc")
    private String servicio;

    @ApiModelProperty(required = true, value = "Tipo del uso registrado para el vehiculo")
    private String tipoUso;

	@ApiModelProperty(required = false, value = "Listado de duedas del vehiculo")
    private List<Deuda> deudas;

    @ApiModelProperty(required = false, value = "Tasas asignadas para la matriculacion; Nacional y Seccional")
    private List<Tasa> tasas;

    private Remision remision;

    public Remision getRemision() {
        return remision;
    }

    public void setRemision(Remision remision) {
        this.remision = remision;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getCamvCpn() {
        return camvCpn;
    }

    public void setCamvCpn(String camvCpn) {
        this.camvCpn = camvCpn;
    }

    public Float getCilindraje() {
        return cilindraje;
    }

    public void setCilindraje(Float cilindraje) {
        this.cilindraje = cilindraje;
    }

    public Date getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(Date fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    public Short getAnioUltimoPago() {
        return anioUltimoPago;
    }

    public void setAnioUltimoPago(Short anioUltimoPago) {
        this.anioUltimoPago = anioUltimoPago;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Short getAnioModelo() {
        return anioModelo;
    }

    public void setAnioModelo(Short anioModelo) {
        this.anioModelo = anioModelo;
    }

    public String getPaisFabricacion() {
        return paisFabricacion;
    }

    public void setPaisFabricacion(String paisFabricacion) {
        this.paisFabricacion = paisFabricacion;
    }

    public String getClase() {
        return clase;
    }

    public void setClase(String clase) {
        this.clase = clase;
    }

    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

    public String getTipoUso() {
        return tipoUso;
    }

    public void setTipoUso(String tipoUso) {
        this.tipoUso = tipoUso;
    }
    
    public List<Deuda> getDeudas() {
        return deudas;
    }

    public void setDeudas(List<Deuda> deudas) {
        this.deudas = deudas;
    }

    public List<Tasa> getTasas() {
        return tasas;
    }

    public void setTasas(List<Tasa> tasas) {
        this.tasas = tasas;
    }
}
