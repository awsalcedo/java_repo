package ec.gob.sri.movil.persistencia.entidad;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "PIT_ESTADO_CONSULTA_MOVIL")
public class EstadoConsultaMovil implements Serializable {

    /**
     * Codigo de Serialización
     */
    private static final long serialVersionUID = 9169482580418259828L;

    @Id
    @Column(name = "CODIGO_ESTADO_CONSULTA_MOVIL")
    private Long identificador;

    @Column(name = "MENSAJE_SECUNDARIO")
    private String mensajeSecundario;

    @Column(name = "HABILITADA")
    private boolean habilitada;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "FECHA_DESDE")
    private Date fechaDesde;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "FECHA_HASTA")
    private Date fechaHasta;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "FECHA_REGISTRO")
    private Date fechaRegistro;

    @ManyToOne
    @JoinColumn(name = "PCL_CODIGO_CONSULTA_MOVIL", referencedColumnName = "CODIGO_CONSULTA_MOVIL")
    private ConsultaMovil consultaMovil;

    @ManyToOne
    @JoinColumn(name = "PEA_CODIGO_ESTADO_SISTEMA", referencedColumnName = "CODIGO_ESTADO_SISTEMA")
    private EstadoSistemaMovil estadoSistemaMovil;

    public Long getIdentificador() {
        return identificador;
    }

    protected void setIdentificador(Long identificador) {
        this.identificador = identificador;
    }

    public String getMensajeSecundario() {
        return mensajeSecundario;
    }

    protected void setMensajeSecundario(String mensajeSecundario) {
        this.mensajeSecundario = mensajeSecundario;
    }

    public boolean isHabilitada() {
        return habilitada;
    }

    protected void setHabilitada(boolean habilitada) {
        this.habilitada = habilitada;
    }

    public ConsultaMovil getConsultaMovil() {
        return consultaMovil;
    }

    protected void setConsultaMovil(ConsultaMovil consultaMovil) {
        this.consultaMovil = consultaMovil;
    }

    public EstadoSistemaMovil getEstadoSistemaMovil() {
        return estadoSistemaMovil;
    }

    protected void setEstadoSistemaMovil(EstadoSistemaMovil estadoSistemaMovil) {
        this.estadoSistemaMovil = estadoSistemaMovil;
    }

    public Date getFechaDesde() {
        return fechaDesde;
    }

    protected void setFechaDesde(Date fechaDesde) {
        this.fechaDesde = fechaDesde;
    }

    public Date getFechaHasta() {
        return fechaHasta;
    }

    protected void setFechaHasta(Date fechaHasta) {
        this.fechaHasta = fechaHasta;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    protected void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
}
