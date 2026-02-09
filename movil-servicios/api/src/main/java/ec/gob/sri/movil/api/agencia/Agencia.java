package ec.gob.sri.movil.api.agencia;

import java.math.BigDecimal;

import com.wordnik.swagger.annotations.ApiModel;
import com.wordnik.swagger.annotations.ApiModelProperty;

/**
 * Objeto de transporte de agencia
 *
 * @author gecl080213
 */
@ApiModel(value = "agencia")

public class Agencia extends AgenciaAtributos{

	@ApiModelProperty(required = true, value = "Identificador de la agencia es un secuencial numerico")
    private String identificador;

    @ApiModelProperty(required = true, value = "Nombre de la agencia")
    private String nombre;

    @ApiModelProperty(required = true, value = "Nombre de la provincia a la que pertenece la agencia")
    private String provincia;

    @ApiModelProperty(required = true, value = "Nombre del canton al que pertenece la agencia")
    private String canton;

    @ApiModelProperty(required = true, value = "Direccion de la agencia")
    private String direccion;

    @ApiModelProperty(required = true, value = "Telefonos de la agencia")
    private String telefonos;

    @ApiModelProperty(required = true, value = "Coordenada latitud de google maps para la agencia")
    private BigDecimal latitudMapa;

    @ApiModelProperty(required = true, value = "Coordenada longitud de google maps para la agencia")
    private BigDecimal longitudMapa;

    @ApiModelProperty(required = true, value = "Nombre de la provincia registrado en google maps")
    private String provinciaMapa;

    @ApiModelProperty(required = true, value = "Codigo de la Agencia dento del servidor de colas")
    private Integer codigoAgenciaTurnos;

    @ApiModelProperty(required = true, value = "Booleano que inidca si la agencia ha sido habilitada para tomar turnos en linea o no")
    private boolean turnosHabilitados;

    @ApiModelProperty(required = true, value = "Cupo de turnos moviles para la agencia")
    private Integer cuotaDiaria;
    
    
    @ApiModelProperty(required = true, value = "Codigo postal de la agencia")
    private String codigoPostal;
    
    @ApiModelProperty(required = true, value = "Si la agencia tiene isla web")
    private String islaWeb;
    
    @ApiModelProperty(required = true, value = "Horario de atencion de la gencia")
    private String horarioAtencion;

	public Agencia() {
        //Constructor predeterminado
    }

	public String getIdentificador() {
		return identificador;
	}

	public void setIdentificador(String identificador) {
		this.identificador = identificador;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getProvincia() {
		return provincia;
	}

	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}

	public String getCanton() {
		return canton;
	}

	public void setCanton(String canton) {
		this.canton = canton;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getTelefonos() {
		return telefonos;
	}

	public void setTelefonos(String telefonos) {
		this.telefonos = telefonos;
	}

	public BigDecimal getLatitudMapa() {
		return latitudMapa;
	}

	public void setLatitudMapa(BigDecimal latitudMapa) {
		this.latitudMapa = latitudMapa;
	}

	public BigDecimal getLongitudMapa() {
		return longitudMapa;
	}

	public void setLongitudMapa(BigDecimal longitudMapa) {
		this.longitudMapa = longitudMapa;
	}

	public String getProvinciaMapa() {
		return provinciaMapa;
	}

	public void setProvinciaMapa(String provinciaMapa) {
		this.provinciaMapa = provinciaMapa;
	}

	public Integer getCodigoAgenciaTurnos() {
		return codigoAgenciaTurnos;
	}

	public void setCodigoAgenciaTurnos(Integer codigoAgenciaTurnos) {
		this.codigoAgenciaTurnos = codigoAgenciaTurnos;
	}

	public boolean isTurnosHabilitados() {
		return turnosHabilitados;
	}

	public void setTurnosHabilitados(boolean turnosHabilitados) {
		this.turnosHabilitados = turnosHabilitados;
	}

	public Integer getCuotaDiaria() {
		return cuotaDiaria;
	}

	public void setCuotaDiaria(Integer cuotaDiaria) {
		this.cuotaDiaria = cuotaDiaria;
	}

	
	public String getCodigoPostal() {
		return codigoPostal;
	}

	public void setCodigoPostal(String codigoPostal) {
		this.codigoPostal = codigoPostal;
	}

	public String getIslaWeb() {
		return islaWeb;
	}

	public void setIslaWeb(String islaWeb) {
		this.islaWeb = islaWeb;
	}

	public String getHorarioAtencion() {
		return horarioAtencion;
	}

	public void setHorarioAtencion(String horarioAtencion) {
		this.horarioAtencion = horarioAtencion;
	}

}
