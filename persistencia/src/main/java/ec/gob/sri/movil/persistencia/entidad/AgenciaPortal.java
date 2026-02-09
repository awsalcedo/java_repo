package ec.gob.sri.movil.persistencia.entidad;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

/**
 * Entidad mapeada a la tabla pit_agencia
 *
 * @author gecl080213
 */
@Entity
@Table(name = "PIT_AGENCIA")
public class AgenciaPortal implements Serializable {

    /**
     * Codigo de Serializacion
     */
    private static final long serialVersionUID = 9143115130900477706L;

    @Id
    @Column(name = "CODIGO_AGENCIA")
    private Long identificador;

    @Column(name = "DIRECCION")
    private String direccion;

    @Column(name = "NOMBRE")
    private String nombre;

    @Column(name = "TELEFONO")
    private String telefono;

    @Column(name = "ESTADO_AGENCIA")
    private String estadoAgencia;

    @Column(name = "MOSTRAR_MAPA")
    private boolean mostrarMapa;

    @Column(name = "RESPONSABLE")
    private String responsable;

    @Column(name = "LATITUD")
    private BigDecimal latitud;

    @Column(name = "LONGITUD")
    private BigDecimal longitud;
    
    @Column(name = "CODIGO_POSTAL")
    private String codigoPostal;
    
    @Column(name = "ISLA_WEB")
    private String islaWeb;
    
    @Column(name = "HORARIO")
    private String horarioAtencion;
    
    @Column(name ="HORA_INICIO")
    private String horaInicio;
    
    @Column(name = "HORA_FIN")
    private String horaFin;

    @ManyToOne
    @JoinColumn(name = "CODIGO_CANTON")
    private CantonPortal cantonPortal;

    @OneToOne
    @JoinColumn(name = "CODIGO_AGENCIA",referencedColumnName = "CODIGO_AGENCIA")
    private AgenciaTurnosBase agenciaTurnosBase;
    
	public Long getIdentificador() {
        return identificador;
    }

    protected void setIdentificador(Long identificador) {
        this.identificador = identificador;
    }

    public String getDireccion() {
        return direccion;
    }

    protected void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }

    protected void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    protected void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEstadoAgencia() {
        return estadoAgencia;
    }

    protected void setEstadoAgencia(String estadoAgencia) {
        this.estadoAgencia = estadoAgencia;
    }

    public boolean isMostrarMapa() {
        return mostrarMapa;
    }

    protected void setMostrarMapa(boolean mostrarMapa) {
        this.mostrarMapa = mostrarMapa;
    }

    public String getResponsable() {
        return responsable;
    }

    protected void setResponsable(String responsable) {
        this.responsable = responsable;
    }

    public BigDecimal getLatitud() {
        return latitud;
    }

    protected void setLatitud(BigDecimal latitud) {
        this.latitud = latitud;
    }

    public BigDecimal getLongitud() {
        return longitud;
    }

    protected void setLongitud(BigDecimal longitud) {
        this.longitud = longitud;
    }

    public CantonPortal getCantonPortal() {
        return cantonPortal;
    }

    protected void setCantonPortal(CantonPortal cantonPortal) {
        this.cantonPortal = cantonPortal;
    }

    public AgenciaTurnosBase getAgenciaTurnosBase() {
        return agenciaTurnosBase;
    }

    public void setAgenciaTurnosBase(AgenciaTurnosBase agenciaTurnosBase) {
        this.agenciaTurnosBase = agenciaTurnosBase;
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
    
	public String getHoraInicio() {
		return horaInicio;
	}

	public void setHoraInicio(String horaInicio) {
		this.horaInicio = horaInicio;
	}

	public String getHoraFin() {
		return horaFin;
	}

	public void setHoraFin(String horaFin) {
		this.horaFin = horaFin;
	}
    
}
